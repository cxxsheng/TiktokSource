package X;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.onecard.app.OneCardStartUpParam;
import com.bytedance.bdp.app.onecard.card.BdpCard;
import com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback;
import com.bytedance.bdp.app.onecard.card.OneCard;
import com.bytedance.bdp.app.onecard.meta.basic.flow.MetaFlow;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpApp;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpMonitor;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C8W, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C8W implements BdpApp {
    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public final int[] getBdpAppTechTypes() {
        return new int[]{11};
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public final void open(final String str, BdpStartUpParam bdpStartUpParam, final BdpAppStatusListener bdpAppStatusListener) {
        Context activity;
        BdpStartUpParam bdpStartUpParam2;
        C1570850qs4 compFactory;
        String[] coreJsArray;
        Map<String, String> extraParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open: ");
        sb.append(str);
        BdpLogger.i("OneCardApp", StringBuilderCache.release(sb));
        BdpAppContainer appContainer = bdpStartUpParam.getAppContainer();
        final ViewGroup appRootView = null;
        if (appContainer != null) {
            activity = appContainer.getActivity();
        } else {
            activity = null;
        }
        IBdpService service = BdpManager.getInst().getService(BdpContextService.class);
        Intrinsics.checkExpressionValueIsNotNull(service, "bdpManager.getService(Bd…ntextService::class.java)");
        Application application = ((BdpContextService) service).getHostApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "application");
        final Context context = application.getApplicationContext();
        OneCard oneCard = OneCard.INSTANCE;
        if (activity == null) {
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            activity = context;
        }
        BdpCard bdpCardCreateCard = oneCard.createCard(activity);
        boolean z = bdpStartUpParam instanceof OneCardStartUpParam;
        if (!z) {
            bdpStartUpParam2 = null;
        } else {
            bdpStartUpParam2 = bdpStartUpParam;
        }
        OneCardStartUpParam oneCardStartUpParam = (OneCardStartUpParam) bdpStartUpParam2;
        if (oneCardStartUpParam == null) {
            compFactory = new C1570850qs4();
            coreJsArray = new String[]{"assets://bdlynx_core.js"};
            extraParams = new LinkedHashMap<>();
        } else {
            compFactory = oneCardStartUpParam.getCompFactory();
            coreJsArray = oneCardStartUpParam.getCoreJsArray();
            extraParams = oneCardStartUpParam.getExtraParams();
        }
        bdpCardCreateCard.config("config_comp_factory", compFactory);
        bdpCardCreateCard.config("config_js_array", coreJsArray);
        bdpCardCreateCard.config("config_req_extras_params", extraParams);
        bdpCardCreateCard.config("config_view_listener", bdpAppStatusListener);
        if (!z) {
            bdpStartUpParam = null;
        }
        final C2229581C8b c2229581C8b = new C2229581C8b(str, (OneCardStartUpParam) bdpStartUpParam);
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppCreate(c2229581C8b);
        }
        if (appContainer != null && (appRootView = appContainer.getAppRootView()) != null) {
            c2229581C8b.LIZIZ = appRootView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(appRootView);
        }
        bdpCardCreateCard.load(str, new BdpCardLoadCallback() { // from class: X.1C8Y
            @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
            public final void onSuccess(BdpCard bdpCard, String str2) {
                C2229581C8b c2229581C8b2 = c2229581C8b;
                View childAt = bdpCard.getChildAt(0);
                if (childAt != null) {
                    c2229581C8b2.LIZ = (C19836412cZ) childAt;
                    ViewGroup viewGroup = appRootView;
                    if (viewGroup != null) {
                        viewGroup.addView(bdpCard);
                    }
                    BdpAppStatusListener bdpAppStatusListener2 = bdpAppStatusListener;
                    if (bdpAppStatusListener2 != null) {
                        bdpAppStatusListener2.onLaunchFinish(0, "success", null);
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.bdp.app.onecard.view.OneCardView");
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[PHI: r2 r4
              0x0024: PHI (r2v7 java.lang.String) = (r2v5 java.lang.String), (r2v8 java.lang.String) binds: [B:19:0x004e, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]
              0x0024: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:19:0x004e, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[PHI: r4
              0x004d: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:16:0x004a, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0061 A[PHI: r2
              0x0061: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:32:0x0081, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0094 A[PHI: r11
              0x0094: PHI (r11v3 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:55:0x00e8, B:38:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00e4 A[PHI: r8
              0x00e4: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String), (r8v3 java.lang.String) binds: [B:42:0x009c, B:47:0x00ad, B:49:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00eb A[PHI: r11
              0x00eb: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:55:0x00e8, B:40:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001e A[PHI: r4
              0x001e: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:16:0x004a, B:7:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onStageInfo(java.lang.String r15, java.util.Map<java.lang.String, java.lang.String> r16) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 237
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1C8Y.onStageInfo(java.lang.String, java.util.Map):void");
            }

            @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
            public final void onFail(int i, String str2, Exception exc) throws JSONException {
                String string;
                String string2 = "";
                if (i == 2) {
                    BdpLogger.d("OneCardApp", "onNotFound");
                    String str3 = str;
                    if (str2 != null) {
                        string2 = str2;
                    }
                    C19HS.LIZJ("oc_schema_open_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", str3), TuplesKt.to(MiPushCommandMessage.KEY_REASON, string2)));
                    C492450JCu c492450JCu = C492450JCu.LIZ;
                    Context context2 = context;
                    Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                    BdpMonitor bdpMonitorLIZIZ = c492450JCu.LIZIZ(context2);
                    if (bdpMonitorLIZIZ != null) {
                        bdpMonitorLIZIZ.monitorStatusRate("oc_open_error", i, null);
                    }
                    BdpAppStatusListener bdpAppStatusListener2 = bdpAppStatusListener;
                    if (bdpAppStatusListener2 != null) {
                        if (str2 == null) {
                            str2 = "launch fail";
                        }
                        bdpAppStatusListener2.onLaunchFinish(i, str2, null);
                        return;
                    }
                    return;
                }
                if (i != 3) {
                    return;
                }
                if (str2 == null) {
                    string = "";
                } else {
                    JSONObject jSONObject = new JSONObject(str2);
                    string2 = JSONObjectProtectorUtils.getString(jSONObject, "group_id");
                    Intrinsics.checkExpressionValueIsNotNull(string2, "json.getString(BdpOneCard.PARAMS_GROUP_ID)");
                    string = JSONObjectProtectorUtils.getString(jSONObject, "card_id");
                    Intrinsics.checkExpressionValueIsNotNull(string, "json.getString(BdpOneCard.PARAMS_CARD_ID)");
                }
                C19HS.LIZJ("oc_template_obtain_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", string2), TuplesKt.to("card_id", string), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "fetch fail")));
            }
        });
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpApp
    public final void preload(BdpAppPreloadEntity bdpAppPreloadEntity, Map<String, String> map, BdpAppPreloadListener bdpAppPreloadListener) {
        IBdpService service = BdpManager.getInst().getService(BdpContextService.class);
        Intrinsics.checkExpressionValueIsNotNull(service, "bdpManager.getService(Bd…ntextService::class.java)");
        Application application = ((BdpContextService) service).getHostApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "application");
        Context context = application.getApplicationContext();
        if (bdpAppPreloadEntity == null) {
            if (bdpAppPreloadListener != null) {
                bdpAppPreloadListener.onPreloadFinish(-100, "appList is empty or null", null);
            }
            C492450JCu c492450JCu = C492450JCu.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            BdpMonitor bdpMonitorLIZIZ = c492450JCu.LIZIZ(context);
            if (bdpMonitorLIZIZ != null) {
                bdpMonitorLIZIZ.monitorStatusRate("oc_preload_error", 1, null);
                return;
            }
            return;
        }
        C1C8P c1c8p = new C1C8P();
        SchemaInfo schemaInfo = bdpAppPreloadEntity.getSchemaInfo();
        Intrinsics.checkExpressionValueIsNotNull(schemaInfo, "appPreloadEntity.schemaInfo");
        C1C8R c1c8rLIZ = c1c8p.LIZ(schemaInfo);
        IBdpService service2 = BdpManager.getInst().getService(BdpInfoService.class);
        Intrinsics.checkExpressionValueIsNotNull(service2, "BdpManager.getInst().get…pInfoService::class.java)");
        BdpHostInfo hostInfo = ((BdpInfoService) service2).getHostInfo();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        Intrinsics.checkExpressionValueIsNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "context.cacheDir");
        String templateBasePath = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getPath(), "onecard-meta").getPath();
        MetaFlow metaFlow = new MetaFlow();
        if (c1c8rLIZ != null) {
            C2229571C8a c2229571C8a = new C2229571C8a();
            c2229571C8a.LIZ = context;
            c2229571C8a.LIZIZ = c1c8rLIZ.LIZLLL;
            c2229571C8a.LIZJ = c1c8rLIZ.LJ;
            c2229571C8a.LIZLLL = "https://developer.toutiao.com";
            c2229571C8a.LJ = false;
            C19900012mp c19900012mp = c1c8rLIZ.LIZIZ;
            if (c19900012mp == null) {
                Intrinsics.throwUninitializedPropertyAccessException("metaSchemaResult");
            }
            c2229571C8a.LJFF = c19900012mp.LIZIZ;
            C19900012mp c19900012mp2 = c1c8rLIZ.LIZIZ;
            if (c19900012mp2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("metaSchemaResult");
            }
            c2229571C8a.LJI = c19900012mp2.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(hostInfo, "hostInfo");
            c2229571C8a.LJII = hostInfo.getAppId();
            c2229571C8a.LJIIIIZZ = hostInfo.getVersionName();
            Intrinsics.checkExpressionValueIsNotNull(templateBasePath, "templateBasePath");
            c2229571C8a.LJIIJ = templateBasePath;
            metaFlow.LJII(c2229571C8a);
        }
    }
}
