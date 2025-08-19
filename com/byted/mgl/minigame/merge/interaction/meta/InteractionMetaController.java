package com.byted.mgl.minigame.merge.interaction.meta;

import X.C484670Iso;
import X.C485420Iu1;
import android.net.Uri;
import com.byted.mgl.minigame.merge.interaction.context.InteractionAppContext;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener;
import com.bytedance.interaction.game.api.meta.IInteractionMetaController;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.interaction.BdpInteractionSdkService;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractionMetaController implements IInteractionMetaController<MiniAppMetaInfo, ErrorCodeEvent, MetaInvalidEvent> {
    public static final InteractionMetaController INSTANCE = new InteractionMetaController();
    public static volatile MiniAppMetaInfo interactionGameMeta;
    public static volatile MetaInvalidEvent metaInvalidEvent;
    public static volatile SchemaInfo openSchemaInfo;

    public final MiniAppMetaInfo getInteractionGameMeta() {
        return interactionGameMeta;
    }

    public final MetaInvalidEvent getMetaInvalidEvent() {
        return metaInvalidEvent;
    }

    public final SchemaInfo getOpenSchemaInfo() {
        return openSchemaInfo;
    }

    @Override // com.bytedance.interaction.game.api.meta.IInteractionMetaController
    public void onDestroy() {
        interactionGameMeta = null;
        openSchemaInfo = null;
        metaInvalidEvent = null;
    }

    public final void setInteractionGameMeta(MiniAppMetaInfo miniAppMetaInfo) {
        interactionGameMeta = miniAppMetaInfo;
    }

    public final void setMetaInvalidEvent(MetaInvalidEvent metaInvalidEvent2) {
        metaInvalidEvent = metaInvalidEvent2;
    }

    public final void setOpenSchemaInfo(SchemaInfo schemaInfo) {
        openSchemaInfo = schemaInfo;
    }

    @Override // com.bytedance.interaction.game.api.meta.IInteractionMetaController
    public void preloadMeta(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        requestMeta(schema, new IInteractionGameAppInfoRequestListener<MiniAppMetaInfo, ErrorCodeEvent, MetaInvalidEvent>() { // from class: com.byted.mgl.minigame.merge.interaction.meta.InteractionMetaController.preloadMeta.1
            @Override // com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener
            public void onAppInfoInvalid(MiniAppMetaInfo metaInfo, MetaInvalidEvent event) {
                Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener
            public void requestAppInfoFail(ErrorCodeEvent code) {
                Intrinsics.checkNotNullParameter(code, "code");
            }

            @Override // com.bytedance.interaction.game.api.meta.IInteractionGameAppInfoRequestListener
            public void requestAppInfoSuccess(MiniAppMetaInfo metaInfo) {
                Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            }
        });
    }

    private final String replacesUrl(String str, String str2) {
        String queryParameter;
        Uri uri = Uri.parse(str);
        String queryParameter2 = Uri.parse(str2).getQueryParameter("surl");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str3 : queryParameterNames) {
            if (str3.equals("surl")) {
                queryParameter = queryParameter2;
            } else {
                queryParameter = uri.getQueryParameter(str3);
            }
            builderClearQuery.appendQueryParameter(str3, queryParameter);
        }
        String string = builderClearQuery.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "replaceUriParameter(sche…rameter(SURL)).toString()");
        return string;
    }

    public final void preMakeInteractiveUrl(SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo) {
        String strOptString;
        boolean z;
        JSONObject query = schemaInfo.getQuery();
        if (query != null) {
            strOptString = query.optString("interactive_url");
        } else {
            strOptString = null;
        }
        String interactionSchema = miniAppMetaInfo.getInteractionSchema();
        String debugInteractiveUrl = ((BdpInteractionSdkService) BdpManager.getInst().getService(BdpInteractionSdkService.class)).getDebugInteractiveUrl();
        if (strOptString != null && strOptString.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            HostAppInfoUtil.getHostApplication();
            if (C485420Iu1.LIZIZ(0, GameSettings.MGL_BUGFIX_CONFIG, GameSettings.MglBugfixConfig.LYNX_SCHEMA_DISABLE) == 0) {
                if (HostAppInfoUtil.getHostInfo().isDebugMode()) {
                    miniAppMetaInfo.replaceInteractionSchema(strOptString);
                } else if (interactionSchema != null && interactionSchema.length() != 0) {
                    BdpLogger.i("InteractionMetaController", "online use metaSURL");
                    miniAppMetaInfo.replaceInteractionSchema(replacesUrl(strOptString, interactionSchema));
                } else {
                    BdpLogger.e("InteractionMetaController", "meta interactive url is null");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("use schema interactive url: ");
                sb.append(miniAppMetaInfo.getInteractionSchema());
                BdpLogger.i("InteractionMetaController", StringBuilderCache.release(sb));
                return;
            }
        }
        if (debugInteractiveUrl != null && debugInteractiveUrl.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("use debug interactive url: ");
            sb2.append(debugInteractiveUrl);
            BdpLogger.i("InteractionMetaController", StringBuilderCache.release(sb2));
            miniAppMetaInfo.replaceInteractionSchema(debugInteractiveUrl);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("use meta interactive url: ");
        sb3.append(interactionSchema);
        BdpLogger.i("InteractionMetaController", StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.interaction.game.api.meta.IInteractionMetaController
    public void requestMeta(String str, IInteractionGameAppInfoRequestListener<MiniAppMetaInfo, ErrorCodeEvent, MetaInvalidEvent> listener) {
        String appId;
        String launchFrom;
        String location;
        Intrinsics.checkNotNullParameter(listener, "listener");
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str);
        if (schemaInfo == null) {
            listener.requestAppInfoFail(new ErrorCodeEvent(ErrorCode.META.INTERACTION_GAME_SCHEMA_NULL, "schema null", null, null));
            return;
        }
        String appId2 = schemaInfo.getAppId();
        SchemaInfo schemaInfo2 = openSchemaInfo;
        String scene = null;
        if (schemaInfo2 != null) {
            appId = schemaInfo2.getAppId();
        } else {
            appId = null;
        }
        if (Intrinsics.areEqual(appId2, appId)) {
            String launchFrom2 = schemaInfo.getLaunchFrom();
            SchemaInfo schemaInfo3 = openSchemaInfo;
            if (schemaInfo3 != null) {
                launchFrom = schemaInfo3.getLaunchFrom();
            } else {
                launchFrom = null;
            }
            if (Intrinsics.areEqual(launchFrom2, launchFrom)) {
                String location2 = schemaInfo.getLocation();
                SchemaInfo schemaInfo4 = openSchemaInfo;
                if (schemaInfo4 != null) {
                    location = schemaInfo4.getLocation();
                } else {
                    location = null;
                }
                if (Intrinsics.areEqual(location2, location)) {
                    String scene2 = schemaInfo.getScene();
                    SchemaInfo schemaInfo5 = openSchemaInfo;
                    if (schemaInfo5 != null) {
                        scene = schemaInfo5.getScene();
                    }
                    if (Intrinsics.areEqual(scene2, scene)) {
                        if (metaInvalidEvent == null) {
                            if (interactionGameMeta == null) {
                                listener.requestAppInfoFail(new ErrorCodeEvent(ErrorCode.META.NULL, "meta is null, errorCodeEvent is null", null, null));
                                return;
                            }
                            MiniAppMetaInfo miniAppMetaInfo = interactionGameMeta;
                            Intrinsics.checkNotNull(miniAppMetaInfo);
                            listener.requestAppInfoSuccess(miniAppMetaInfo);
                            return;
                        }
                        if (interactionGameMeta == null) {
                            ErrorCode.META meta = ErrorCode.META.NULL;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("meta is null, errorCodeEvent = ");
                            sb.append(metaInvalidEvent);
                            listener.requestAppInfoFail(new ErrorCodeEvent(meta, StringBuilderCache.release(sb), null, null));
                            return;
                        }
                        MiniAppMetaInfo miniAppMetaInfo2 = interactionGameMeta;
                        Intrinsics.checkNotNull(miniAppMetaInfo2);
                        MetaInvalidEvent metaInvalidEvent2 = metaInvalidEvent;
                        Intrinsics.checkNotNull(metaInvalidEvent2);
                        listener.onAppInfoInvalid(miniAppMetaInfo2, metaInvalidEvent2);
                        return;
                    }
                }
            }
        }
        C484670Iso orCreateAppContext = InteractionAppContext.INSTANCE.getOrCreateAppContext(schemaInfo, schemaInfo.getAppId());
        BdpLogger.i("InteractionMetaController", "#requestGameMeta (1. start)");
        Chain<MiniAppFileDao> chainLoadMiniGameFileDao = ((PkgSources) orCreateAppContext.getService(PkgSources.class)).loadMiniGameFileDao();
        chainLoadMiniGameFileDao.trace("get interaction game file dao");
        Chain<N> map = chainLoadMiniGameFileDao.map(new ALambdaS948S0100000_11(orCreateAppContext, 3));
        map.postOnOWN();
        Chain map2 = map.map(new ALambdaS587S0200000_11(schemaInfo, (SchemaInfo) listener, (IInteractionGameAppInfoRequestListener<MiniAppMetaInfo, ErrorCodeEvent, MetaInvalidEvent>) 2));
        final ALambdaS587S0200000_11 aLambdaS587S0200000_11 = new ALambdaS587S0200000_11(schemaInfo, (SchemaInfo) listener, (IInteractionGameAppInfoRequestListener<MiniAppMetaInfo, ErrorCodeEvent, MetaInvalidEvent>) 3);
        map2.catchJava(Throwable.class, new ICnCall() { // from class: com.byted.mgl.minigame.merge.interaction.meta.InteractionMetaController$requestMeta$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS587S0200000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }
}
