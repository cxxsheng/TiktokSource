package com.bytedance.android.live.broadcast.service;

import X.AbstractC1459490nyS;
import X.C0PDT;
import X.C1424600n4B;
import X.C1424780n4T;
import X.C1424890n4e;
import X.C1424910n4g;
import X.C1425110n50;
import X.C1425120n51;
import X.C1430550nDm;
import X.C1430570nDo;
import X.C1459510nyU;
import X.C1459520nyV;
import X.C1459530nyW;
import X.C1459560nyZ;
import X.C1459580nyb;
import X.C1459630nyg;
import X.C1459830nz0;
import X.C1469690oEu;
import X.C1479240oUJ;
import X.C1479390oUY;
import X.C1606010rmm;
import X.C1642770sk4;
import X.C639230OvW;
import X.InterfaceC1424590n4A;
import X.InterfaceC1424930n4i;
import X.InterfaceC1459550nyY;
import X.InterfaceC1459570nya;
import X.InterfaceC1459600nyd;
import X.InterfaceC1485280oe3;
import X.InterfaceC2350331Gse;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.interacttools.InteractToolStatus;
import com.bytedance.android.live.broadcast.business.InteractionPluginType;
import com.bytedance.android.live.broadcast.business.PluginState;
import com.bytedance.android.live.broadcast.context.MiniAppPluginContext;
import com.bytedance.android.live.broadcast.widget.InteractPluginWidget;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.openplatform.interacttools.DraggableComponentDataStore;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.componentsmarket.api.draggable.DraggableComponentState;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS43S2200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes25.dex */
public final class InteractPluginService implements IInteractPluginService {
    public static final C1459580nyb Companion = new Object() { // from class: X.0nyb
    };
    public InteractPluginWidget interactToolsPluginWidget;
    public long interactiveMiniAppLaunchTime = -1;
    public final C1459530nyW liveCardManager = new C1459530nyW();
    public final Map<String, C1425110n50> interactToolsMobInfo = new LinkedHashMap();

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public void releaseInteractPluginWidget() {
        this.interactToolsPluginWidget = null;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public Set<String> getRunningInteractPlugins() {
        C1459520nyV c1459520nyV;
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null && (c1459520nyV = interactPluginWidget.e) != null) {
            Set<String> setKeySet = c1459520nyV.LIZ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            return setKeySet;
        }
        return SetsKt__SetsKt.emptySet();
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public List<String> getRunningPluginIds() {
        Map<String, C1459510nyU> map;
        Set setKeySet;
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null && (map = interactPluginWidget.c) != null && (setKeySet = ((LinkedHashMap) map).keySet()) != null) {
            return CollectionsKt___CollectionsKt.toList(setKeySet);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public Rect getCardViewMaxRect() {
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null) {
            Rect rectJg = interactPluginWidget.Jg();
            int iWidth = (int) (rectJg.width() * 0.1d);
            return new Rect(rectJg.left + iWidth, rectJg.top, rectJg.right - iWidth, rectJg.bottom);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public C1425110n50 getInteractToolsMobInfo(String pluginId) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        return this.interactToolsMobInfo.get(pluginId);
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public void removeInteractToolsMobInfo(String pluginId) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        this.interactToolsMobInfo.remove(pluginId);
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public boolean isPluginRunning(String pluginId) {
        C1479240oUJ c1479240oUJ;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null && (c1479240oUJ = interactPluginWidget.b) != null) {
            return c1479240oUJ.LJI.containsKey(pluginId);
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public void registPluginStateListener(InterfaceC1424590n4A pluginStateListener) {
        Intrinsics.checkNotNullParameter(pluginStateListener, "pluginStateListener");
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null) {
            C1424600n4B c1424600n4B = interactPluginWidget.d;
            c1424600n4B.getClass();
            ((ArrayList) c1424600n4B.LIZIZ).add(pluginStateListener);
        }
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public void removePluginStateListener(InterfaceC1424590n4A pluginStateListener) {
        Intrinsics.checkNotNullParameter(pluginStateListener, "pluginStateListener");
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null) {
            C1424600n4B c1424600n4B = interactPluginWidget.d;
            c1424600n4B.getClass();
            ((ArrayList) c1424600n4B.LIZIZ).remove(pluginStateListener);
        }
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public boolean updatePlugin(C0PDT pluginParam) {
        boolean zWh;
        Intrinsics.checkNotNullParameter(pluginParam, "pluginParam");
        String strLIZ = pluginParam.LIZ();
        String strLIZIZ = pluginParam.LIZIZ();
        if (strLIZ == null || strLIZIZ == null) {
            return false;
        }
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null) {
            zWh = interactPluginWidget.wh(strLIZ, strLIZIZ);
        } else {
            zWh = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zWh);
        if (boolValueOf == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }

    private final void openMiniAppWithLogin(Function0<Unit> function0) {
        MiniAppPluginContext miniAppPluginContextLg;
        Context context;
        MiniAppPluginContext miniAppPluginContextLg2;
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
            if (interactPluginWidget != null && (miniAppPluginContextLg = interactPluginWidget.Lg()) != null) {
                InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                InteractPluginWidget interactPluginWidget2 = this.interactToolsPluginWidget;
                if (interactPluginWidget2 != null && (miniAppPluginContextLg2 = interactPluginWidget2.Lg()) != null) {
                    context = miniAppPluginContextLg2.a;
                } else {
                    context = null;
                }
                MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                builder.setMsg("该功能需要登录才可使用");
                builder.setSource("InteractPluginService");
                builder.setFromType(-1);
                Disposable disposableSubscribe = interfaceC1485280oe3User.login(context, builder.build()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(function0, (Function0<Unit>) 248), 148), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(65), 148));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                miniAppPluginContextLg.LIZ(disposableSubscribe);
                return;
            }
            return;
        }
        function0.invoke();
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public boolean closeAllPlugin(boolean z) {
        MiniAppPluginContext miniAppPluginContextLg;
        C1459830nz0 c1459830nz0;
        C1459530nyW c1459530nyW = this.liveCardManager;
        for (Map.Entry entry : ((LinkedHashMap) c1459530nyW.LIZ).entrySet()) {
            entry.getKey();
            InterfaceC1459550nyY interfaceC1459550nyY = ((C1459560nyZ) entry.getValue()).LIZIZ;
            if (interfaceC1459550nyY != null) {
                interfaceC1459550nyY.close();
            }
        }
        ((LinkedHashMap) c1459530nyW.LIZ).clear();
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null) {
            interactPluginWidget.Ig();
        }
        if (z) {
            InteractPluginWidget interactPluginWidget2 = this.interactToolsPluginWidget;
            if (interactPluginWidget2 != null && (miniAppPluginContextLg = interactPluginWidget2.Lg()) != null && (c1459830nz0 = miniAppPluginContextLg.d) != null) {
                c1459830nz0.LIZIZ(null, "kill_miniapp");
            }
            List<String> runningPluginIds = getRunningPluginIds();
            if (runningPluginIds != null) {
                Iterator<T> it = runningPluginIds.iterator();
                while (it.hasNext()) {
                    RxBus.LIZJ().LIZ(new C1430550nDm(new C1430570nDo((String) it.next(), null), InteractToolStatus.END));
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public boolean hidePlugin(String pluginId) {
        C1459510nyU c1459510nyU;
        DraggableComponentDataStore draggableComponentDataStore;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        C1459530nyW c1459530nyW = this.liveCardManager;
        c1459530nyW.getClass();
        C1459560nyZ c1459560nyZ = (C1459560nyZ) ((LinkedHashMap) c1459530nyW.LIZ).get(pluginId);
        if (c1459560nyZ != null) {
            InterfaceC1459550nyY interfaceC1459550nyY = c1459560nyZ.LIZIZ;
            if (interfaceC1459550nyY != null) {
                interfaceC1459550nyY.hide();
            }
            InterfaceC1459550nyY interfaceC1459550nyY2 = c1459560nyZ.LIZIZ;
            if (interfaceC1459550nyY2 != null) {
                interfaceC1459550nyY2.pauseCast();
            }
        }
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null && (c1459510nyU = (C1459510nyU) ((LinkedHashMap) interactPluginWidget.c).get(pluginId)) != null && (draggableComponentDataStore = c1459510nyU.LIZIZ) != null) {
            draggableComponentDataStore.LJIIIZ(DraggableComponentState.Mode.CLOSE);
            C1424600n4B.LIZ(interactPluginWidget.d, PluginState.HIDE, pluginId, InteractionPluginType.INTERACTION_PLUGIN_TYPE_OPENPLATFORMDEV.ordinal(), 8);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public boolean showPlugin(String pluginId) {
        C1459510nyU c1459510nyU;
        DraggableComponentDataStore draggableComponentDataStore;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        C1459530nyW c1459530nyW = this.liveCardManager;
        c1459530nyW.getClass();
        C1459560nyZ c1459560nyZ = (C1459560nyZ) ((LinkedHashMap) c1459530nyW.LIZ).get(pluginId);
        if (c1459560nyZ != null) {
            InterfaceC1459550nyY interfaceC1459550nyY = c1459560nyZ.LIZIZ;
            if (interfaceC1459550nyY != null) {
                interfaceC1459550nyY.show();
            }
            InterfaceC1459550nyY interfaceC1459550nyY2 = c1459560nyZ.LIZIZ;
            if (interfaceC1459550nyY2 != null) {
                interfaceC1459550nyY2.resumeCast();
            }
        }
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null && (c1459510nyU = (C1459510nyU) ((LinkedHashMap) interactPluginWidget.c).get(pluginId)) != null && (draggableComponentDataStore = c1459510nyU.LIZIZ) != null) {
            draggableComponentDataStore.LJIIIZ(DraggableComponentState.Mode.EXPAND);
            C1424600n4B.LIZ(interactPluginWidget.d, PluginState.SHOW, pluginId, InteractionPluginType.INTERACTION_PLUGIN_TYPE_OPENPLATFORMDEV.ordinal(), 8);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037 A[Catch: JSONException -> 0x0078, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0078, blocks: (B:6:0x0017, B:9:0x0021, B:16:0x0037, B:12:0x002d), top: B:25:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getLaunchSchema(java.lang.String r12) throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.String r4 = "launch_config"
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            org.json.JSONObject r0 = com.bytedance.android.live.openplatform.api.utils.SchemaInfo.LJIILL
            com.bytedance.android.live.openplatform.api.utils.SchemaInfo r0 = X.C1469740oEz.LIZ(r12)
            java.lang.String r10 = ""
            if (r0 != 0) goto L12
            return r10
        L12:
            X.0oEu r5 = new X.0oEu
            r5.<init>(r0)
            java.lang.String r0 = r0.LIZJ(r4)     // Catch: org.json.JSONException -> L78
            java.lang.String r7 = "xscreen_config"
            r6 = 1
            r8 = 0
            if (r0 == 0) goto L2d
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L78
            r3.<init>(r0)     // Catch: org.json.JSONException -> L78
            org.json.JSONObject r0 = r3.optJSONObject(r7)     // Catch: org.json.JSONException -> L78
            if (r0 == 0) goto L32
            goto L34
        L2d:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L78
            r3.<init>()     // Catch: org.json.JSONException -> L78
        L32:
            r0 = 1
            goto L35
        L34:
            r0 = 0
        L35:
            if (r0 == 0) goto L8f
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L78
            r2.<init>()     // Catch: org.json.JSONException -> L78
            r0 = 484(0x1e4, float:6.78E-43)
            int r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)     // Catch: org.json.JSONException -> L78
            float r9 = (float) r0     // Catch: org.json.JSONException -> L78
            int r0 = com.bytedance.android.live.core.utils.ScreenUtils.getScreenHeight()     // Catch: org.json.JSONException -> L78
            float r0 = (float) r0     // Catch: org.json.JSONException -> L78
            float r9 = r9 / r0
            java.lang.String r1 = "rate"
            java.lang.Float r0 = java.lang.Float.valueOf(r9)     // Catch: org.json.JSONException -> L78
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L78
            java.lang.String r0 = "dimming"
            r2.put(r0, r8)     // Catch: org.json.JSONException -> L78
            java.lang.String r0 = "drag_down"
            r2.put(r0, r8)     // Catch: org.json.JSONException -> L78
            java.lang.String r0 = "drag_up"
            r2.put(r0, r8)     // Catch: org.json.JSONException -> L78
            java.lang.String r0 = "second_full_screen"
            r2.put(r0, r8)     // Catch: org.json.JSONException -> L78
            java.lang.String r0 = "capsule_button_type"
            r2.put(r0, r6)     // Catch: org.json.JSONException -> L78
            r3.put(r7, r2)     // Catch: org.json.JSONException -> L78
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r1 = r5.LIZ     // Catch: org.json.JSONException -> L78
            java.lang.String r0 = X.C1469740oEz.LIZJ(r3)     // Catch: org.json.JSONException -> L78
            r1.put(r4, r0)     // Catch: org.json.JSONException -> L78
            goto L8f
        L78:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.bro.se.int122"
            java.lang.String r2 = "glausc"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "insert launchConfig error, schema="
            java.lang.String r1 = O.O.C(r0, r12)
            java.lang.String r0 = "InteractPluginService"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
        L8f:
            com.bytedance.android.live.openplatform.api.utils.SchemaInfo$LaunchMode r0 = com.bytedance.android.live.openplatform.api.utils.SchemaInfo.LaunchMode.HOST_STACK
            r5.LJFF(r0)
            com.bytedance.android.live.openplatform.api.utils.SchemaInfo r0 = r5.LIZJ()
            if (r0 == 0) goto La1
            java.lang.String r0 = r0.LJII()
            if (r0 == 0) goto La1
            return r0
        La1:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.service.InteractPluginService.getLaunchSchema(java.lang.String):java.lang.String");
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public boolean closePlugin(C0PDT pluginParam) {
        String strLIZ;
        C1479390oUY c1479390oUYRemove;
        Intrinsics.checkNotNullParameter(pluginParam, "pluginParam");
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null && (strLIZ = pluginParam.LIZ()) != null) {
            C1424600n4B.LIZ(interactPluginWidget.d, PluginState.CLOSE, strLIZ, InteractionPluginType.INTERACTION_PLUGIN_TYPE_GAMEPLUS.ordinal(), 8);
            IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iMiddlewareBroadcastService != null) {
                iMiddlewareBroadcastService.stopCast(3, strLIZ);
            }
            C1459520nyV c1459520nyV = interactPluginWidget.e;
            c1459520nyV.getClass();
            c1459520nyV.LIZ(strLIZ);
            HybridCard hybridCardRemove = c1459520nyV.LIZ.remove(strLIZ);
            if (hybridCardRemove != null) {
                c1459520nyV.LIZIZ.remove(strLIZ);
                c1459520nyV.LIZJ.remove(strLIZ);
                hybridCardRemove.close();
            }
            C1479240oUJ c1479240oUJ = interactPluginWidget.b;
            if (c1479240oUJ != null && (c1479390oUYRemove = c1479240oUJ.LJI.remove(strLIZ)) != null) {
                c1479240oUJ.LJII.remove(strLIZ);
                c1479240oUJ.LJIIIIZZ.remove(strLIZ);
                c1479240oUJ.LJIIIZ.remove(strLIZ);
                c1479240oUJ.LJIIJ.remove(c1479390oUYRemove.getId());
                c1479240oUJ.LJIIJJI.remove(strLIZ);
                Disposable disposableRemove = c1479240oUJ.LJIIL.remove(c1479390oUYRemove);
                if (disposableRemove != null && (!disposableRemove.isDisposed())) {
                    disposableRemove.dispose();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1479240oUJ.LIZLLL, c1479390oUYRemove);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1479390oUYRemove);
                c1479240oUJ.LJIILIIL.add(c1479390oUYRemove);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public boolean startPlugin(C0PDT pluginParam) {
        Uri uriCreateLynxSchemeByUrl;
        HybridCard hybridCard;
        boolean zLIZJ;
        DraggableComponentState.Style style;
        Intrinsics.checkNotNullParameter(pluginParam, "pluginParam");
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null) {
            String strLIZ = pluginParam.LIZ();
            Gson gson = GsonHelper.get();
            String strLIZJ = pluginParam.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "{}";
            }
            Object objFromJson = GsonProtectorUtils.fromJson(gson, strLIZJ, (Class<Object>) C1459630nyg.class);
            String strLIZLLL = pluginParam.LIZLLL();
            String strLIZIZ = pluginParam.LIZIZ();
            if (strLIZ != null && objFromJson != null && strLIZLLL != null && strLIZIZ != null) {
                C1459630nyg c1459630nyg = (C1459630nyg) objFromJson;
                C1479240oUJ c1479240oUJ = interactPluginWidget.b;
                if (c1479240oUJ == null || !c1479240oUJ.LJI.containsKey(strLIZ)) {
                    C1459520nyV c1459520nyV = interactPluginWidget.e;
                    Context context = interactPluginWidget.context;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    c1459520nyV.getClass();
                    if (!StringsKt__StringsJVMKt.startsWith$default(strLIZLLL, "https://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(strLIZLLL, "http://", false, 2, null)) {
                        uriCreateLynxSchemeByUrl = Uri.parse(strLIZLLL);
                    } else {
                        uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(strLIZLLL);
                    }
                    IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
                    if (iBaseBrowserService != null) {
                        Intrinsics.checkNotNull(uriCreateLynxSchemeByUrl);
                        hybridCard = iBaseBrowserService.getHybridCard(context, uriCreateLynxSchemeByUrl, null);
                    } else {
                        hybridCard = null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("container_payload", strLIZIZ);
                    if (hybridCard != null) {
                        IHybridComponent mCurrentHybridComponent = hybridCard.getMCurrentHybridComponent();
                        if (mCurrentHybridComponent != null) {
                            mCurrentHybridComponent.load(null, linkedHashMap);
                        }
                        c1459520nyV.LIZ.put(strLIZ, hybridCard);
                        hybridCard.show();
                        Rect rectJg = interactPluginWidget.Jg();
                        int iWidth = (int) (rectJg.width() * 0.1d);
                        int iWidth2 = rectJg.width() - (iWidth * 2);
                        if (iWidth2 >= hybridCard.getWidth() && rectJg.height() >= hybridCard.getHeight()) {
                            C1479240oUJ c1479240oUJ2 = interactPluginWidget.b;
                            if (c1479240oUJ2 == null) {
                                Context context2 = interactPluginWidget.context;
                                Intrinsics.checkNotNullExpressionValue(context2, "context");
                                c1479240oUJ2 = new C1479240oUJ(context2, interactPluginWidget.Kg(), interactPluginWidget.e);
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iWidth2, rectJg.height());
                                layoutParams.topMargin = rectJg.top;
                                layoutParams.leftMargin = iWidth;
                                layoutParams.rightMargin = iWidth;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1479240oUJ2.LIZLLL, layoutParams);
                                interactPluginWidget.b = c1479240oUJ2;
                                interactPluginWidget.Kg().addView(c1479240oUJ2.LIZLLL);
                            }
                            Lazy lazy = LiveByteCastUIHelper.LIZ;
                            if (!LiveByteCastUIHelper.LJIIJJI(interactPluginWidget.dataCenter)) {
                                style = DraggableComponentState.Style.DEFAULT;
                            } else {
                                DraggableComponentState.Style[] styleArrValues = DraggableComponentState.Style.values();
                                int length = styleArrValues.length;
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        style = styleArrValues[i];
                                        if (Intrinsics.areEqual(style.getValue(), c1459630nyg.LIZIZ())) {
                                            break;
                                        }
                                        i++;
                                    } else {
                                        style = DraggableComponentState.Style.DEFAULT;
                                        break;
                                    }
                                }
                            }
                            C1424600n4B.LIZ(interactPluginWidget.d, PluginState.START, strLIZ, InteractionPluginType.INTERACTION_PLUGIN_TYPE_GAMEPLUS.ordinal(), 8);
                            zLIZJ = c1479240oUJ2.LIZJ(strLIZ, hybridCard, style, c1459630nyg);
                        } else {
                            zLIZJ = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(zLIZJ);
                        if (boolValueOf != null) {
                            return boolValueOf.booleanValue();
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public void putInteractToolsMobInfo(String pluginId, C1425110n50 info) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        Intrinsics.checkNotNullParameter(info, "info");
        this.interactToolsMobInfo.put(pluginId, info);
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public AbstractC1459490nyS getInteractToolsWidget(Fragment fragment, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (this.interactToolsPluginWidget == null) {
            this.interactToolsPluginWidget = new InteractPluginWidget();
        }
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        Intrinsics.checkNotNull(interactPluginWidget);
        return interactPluginWidget;
    }

    public final void doOpenInteractiveMicroApp(String str, final Function0<Unit> function0) {
        String strLJII;
        C1469690oEu c1469690oEu = new C1469690oEu(str);
        C639230OvW c639230OvW = C639230OvW.LIZ;
        if (!c639230OvW.getValue().LIZIZ() && !c639230OvW.getValue().LIZ()) {
            return;
        }
        ILiveMiniAppService iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
        if (iLiveMiniAppService != null) {
            iLiveMiniAppService.setMiniAppActivityStatue(true);
        }
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
        if (schemaInfoLIZJ != null && (strLJII = schemaInfoLIZJ.LJII()) != null) {
            str = strLJII;
        }
        iHostLiveOpenPlatformLJIJJ.openMiniApp(str, new InterfaceC2350331Gse() { // from class: X.0nyT
            @Override // X.InterfaceC2350331Gse
            public final void onScreenStateChange(int i) {
            }

            @Override // X.InterfaceC2350331Gse
            public final void onAppExit() {
                ILiveMiniAppService iLiveMiniAppService2 = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
                if (iLiveMiniAppService2 != null) {
                    iLiveMiniAppService2.setMiniAppActivityStatue(false);
                }
            }

            @Override // X.InterfaceC2350331Gse
            public final void LIZIZ(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                ILiveMiniAppService iLiveMiniAppService2 = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
                if (iLiveMiniAppService2 != null) {
                    iLiveMiniAppService2.setMiniAppActivityStatue(false);
                }
            }

            @Override // X.InterfaceC2350331Gse
            public final void LIZ(InterfaceC1459970nzE miniAppInstance) {
                MiniAppPluginContext miniAppPluginContextLg;
                Intrinsics.checkNotNullParameter(miniAppInstance, "miniAppInstance");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLaunchSuccess:");
                sb.append(miniAppInstance.getAppId());
                ALogger.e("InteractPluginService", StringBuilderCache.release(sb));
                this.LIZ.interactiveMiniAppLaunchTime = System.currentTimeMillis();
                InteractPluginWidget interactPluginWidget = this.LIZ.interactToolsPluginWidget;
                if (interactPluginWidget != null && (miniAppPluginContextLg = interactPluginWidget.Lg()) != null) {
                    miniAppPluginContextLg.LJI(miniAppInstance);
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public boolean closePlugin(String pluginId, boolean z) {
        MiniAppPluginContext miniAppPluginContextLg;
        C1459830nz0 c1459830nz0;
        InterfaceC1459550nyY interfaceC1459550nyY;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        C1459530nyW c1459530nyW = this.liveCardManager;
        c1459530nyW.getClass();
        C1459560nyZ c1459560nyZ = (C1459560nyZ) ((LinkedHashMap) c1459530nyW.LIZ).get(pluginId);
        if (c1459560nyZ != null && (interfaceC1459550nyY = c1459560nyZ.LIZIZ) != null) {
            interfaceC1459550nyY.close();
        }
        c1459530nyW.LIZ.remove(pluginId);
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null && interactPluginWidget.c.containsKey(pluginId)) {
            C1459510nyU c1459510nyU = (C1459510nyU) ((LinkedHashMap) interactPluginWidget.c).get(pluginId);
            if (c1459510nyU != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(interactPluginWidget.Kg(), c1459510nyU.LIZ.LJIILL());
                c1459510nyU.LIZ.LJIIIIZZ();
                C1642770sk4 c1642770sk4 = c1459510nyU.LIZJ;
                ((ArrayList) c1642770sk4.c).clear();
                ((ArrayList) c1642770sk4.d).clear();
                c1642770sk4.b.clear();
                InterfaceC1459600nyd interfaceC1459600nyd = c1459510nyU.LIZLLL;
                if (interfaceC1459600nyd != null) {
                    interfaceC1459600nyd.unbind();
                }
                interactPluginWidget.uh(pluginId, c1459510nyU.LJ, false);
                RxBus.LIZJ().LIZ(new C1425120n51(false, pluginId));
            }
            interactPluginWidget.c.remove(pluginId);
            C1424600n4B.LIZ(interactPluginWidget.d, PluginState.CLOSE, pluginId, InteractionPluginType.INTERACTION_PLUGIN_TYPE_OPENPLATFORMDEV.ordinal(), 8);
        }
        if (z) {
            InteractPluginWidget interactPluginWidget2 = this.interactToolsPluginWidget;
            if (interactPluginWidget2 != null && (miniAppPluginContextLg = interactPluginWidget2.Lg()) != null && (c1459830nz0 = miniAppPluginContextLg.d) != null) {
                c1459830nz0.LIZIZ(null, "kill_miniapp");
            }
            RxBus.LIZJ().LIZ(new C1430550nDm(new C1430570nDo(pluginId, null), InteractToolStatus.END));
            return true;
        }
        return true;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public boolean updateCardView(String pluginId, int i, int i2) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        this.liveCardManager.LIZ(pluginId, i, i2);
        return true;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public boolean startPlugin(String pluginId, View cardView, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
        if (interactPluginWidget != null) {
            return interactPluginWidget.vh(pluginId, cardView, map);
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public boolean openInteractivePluginMiniApp(final String schema, final String str, final Map<String, String> map, final String str2) {
        final Context context;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (C1424780n4T.LIZ.getValue().booleanValue()) {
            InteractPluginWidget interactPluginWidget = this.interactToolsPluginWidget;
            if (interactPluginWidget != null) {
                context = interactPluginWidget.context;
            } else {
                context = null;
            }
            C1424890n4e c1424890n4e = new C1424890n4e(CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1424930n4i(context) { // from class: X.0n4d
                public final Context LIZ;

                {
                    this.LIZ = context;
                }

                @Override // X.InterfaceC1424930n4i
                public final C1424900n4f LIZ(C1424890n4e chain) {
                    boolean z;
                    InterfaceC1424960n4l interfaceC1424960n4l;
                    boolean z2;
                    C1424950n4k c1424950n4kJ;
                    Integer num;
                    boolean z3;
                    boolean z4;
                    String str3;
                    List<String> runningInteractPluginIds;
                    Set<String> runningInteractPlugins;
                    List<String> runningInteractPluginIds2;
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    boolean z5 = true;
                    boolean z6 = false;
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(InteractID.InteractMiniApp, new C1424940n4j(this.LIZ)));
                    C1424910n4g c1424910n4g = chain.LIZJ;
                    C1424940n4j c1424940n4j = (C1424940n4j) mapMutableMapOf.get(c1424910n4g.LIZIZ);
                    if (c1424940n4j != null) {
                        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                        if (iBroadcastService != null && (runningInteractPluginIds2 = iBroadcastService.getRunningInteractPluginIds()) != null && runningInteractPluginIds2.contains(c1424910n4g.LIZ)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            c1424910n4g.LJ = "open";
                            c1424910n4g.LIZLLL = false;
                            Log log = Log.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("MiniAppPluginStrategy result");
                            sb.append(c1424910n4g.LIZLLL);
                            log.d("MiniAppPluginStrategy", StringBuilderCache.release(sb));
                            z6 = c1424910n4g.LIZLLL;
                        } else {
                            IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                            if ((C1424720n4N.LIZ.getValue().booleanValue() && iBroadcastService2 != null && (runningInteractPlugins = iBroadcastService2.getRunningInteractPlugins()) != null && (!runningInteractPlugins.isEmpty())) || ((interfaceC1424960n4l = (InterfaceC1424960n4l) C1486650ogG.LIZLLL(InterfaceC1424960n4l.class)) != null && (c1424950n4kJ = interfaceC1424960n4l.j()) != null && c1424950n4kJ.LIZ && (num = c1424950n4kJ.LIZIZ) != null && num.intValue() == 7)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (iBroadcastService2 != null && (runningInteractPluginIds = iBroadcastService2.getRunningInteractPluginIds()) != null && (!runningInteractPluginIds.isEmpty()) && !runningInteractPluginIds.contains(c1424910n4g.LIZ)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z2 && !z3) {
                                Map<String, String> map2 = c1424910n4g.LIZJ;
                                if (map2 != null && (str3 = map2.get("relate_effect_id")) != null && str3.length() != 0) {
                                    List<String> list = LiveEffectContext.LJII;
                                    Iterator<Sticker> it = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ).iterator();
                                    while (it.hasNext()) {
                                        long id = it.next().getId();
                                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3);
                                        if (longOrNull == null || id != longOrNull.longValue()) {
                                            List<String> list2 = LiveEffectContext.LJII;
                                            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL().fetchEffect(str3, new IFetchEffectListener() { // from class: X.0n4m
                                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                                public final void onFail(Effect effect, ExceptionResult e) {
                                                    Intrinsics.checkNotNullParameter(e, "e");
                                                }

                                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                                public final void onStart(Effect effect) {
                                                }

                                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                                public final void onSuccess(Effect effect) {
                                                    Effect effect2 = effect;
                                                    if (effect2 != null) {
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("本挑战推荐使用{");
                                                        sb2.append(effect2.getName());
                                                        sb2.append("}特效");
                                                        PadOrientationHelperKt.centerToast(StringBuilderCache.release(sb2));
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    z4 = c1424910n4g.LIZLLL;
                                } else {
                                    z4 = c1424910n4g.LIZLLL;
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            } else {
                                Context context2 = c1424940n4j.LIZ;
                                if (context2 != null) {
                                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_interactive_extension_conflict_popup", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", "show")), IRoom.class);
                                    String string = context2.getString(R.string.__res_0x7f119b2c);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    String string2 = context2.getString(R.string.__res_0x7f119b2b);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    C1064103zA c1064103zA = new C1064103zA(context2, string, string2);
                                    C0BVD.LIZ().getClass();
                                    LiveDialog.Builder builder = new LiveDialog.Builder(context2, 4);
                                    C297850BfA c297850BfA = builder.LIZ;
                                    c297850BfA.LJIIJJI = false;
                                    c297850BfA.LJFF = c1064103zA;
                                    builder.LIZJ(0, "我知道了", new DialogInterface.OnClickListener() { // from class: X.0n4h
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            dialogInterface.dismiss();
                                        }
                                    });
                                    builder.LIZLLL(0, true);
                                    builder.LJII();
                                }
                            }
                            c1424910n4g.LIZLLL = z5;
                            Log log2 = Log.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MiniAppPluginStrategy result");
                            sb2.append(c1424910n4g.LIZLLL);
                            log2.d("MiniAppPluginStrategy", StringBuilderCache.release(sb2));
                            z6 = c1424910n4g.LIZLLL;
                        }
                    }
                    C1424910n4g c1424910n4g2 = chain.LIZJ;
                    c1424910n4g2.LIZLLL = z6;
                    if (z6) {
                        return new C1424900n4f(c1424910n4g2);
                    }
                    return chain.LIZ(c1424910n4g2);
                }
            }), 0, new C1424910n4g(str, InteractID.InteractMiniApp, map));
            C1424910n4g c1424910n4g = c1424890n4e.LIZ(c1424890n4e.LIZJ).LIZ;
            if (c1424910n4g == null || c1424910n4g.LIZLLL) {
                return false;
            }
        }
        openMiniAppWithLogin(new Function0<Unit>() { // from class: com.bytedance.android.live.broadcast.service.InteractPluginService.openInteractivePluginMiniApp.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InteractPluginService interactPluginService = InteractPluginService.this;
                interactPluginService.doOpenInteractiveMicroApp(interactPluginService.getLaunchSchema(schema), new ALambdaS43S2200000_30(InteractPluginService.this, (InteractPluginService) map, (Map<String, String>) str, str2, (String) 0));
                return Unit.INSTANCE;
            }
        });
        return true;
    }

    @Override // com.bytedance.android.live.broadcast.service.IInteractPluginService
    public void getLiveCardView(Context context, final String appId, int i, int i2, final InterfaceC1459570nya callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1606010rmm.LIZIZ.LJII().getLiveCard(context, appId, i, i2, new InterfaceC1459570nya() { // from class: X.0nyX
            @Override // X.InterfaceC1459570nya
            public final void onFail(String str) {
                callback.onFail(str);
            }

            @Override // X.InterfaceC1459570nya
            public final void LIZ(long j, C1459560nyZ card) {
                Intrinsics.checkNotNullParameter(card, "card");
                callback.LIZ(j, card);
                C1459530nyW c1459530nyW = this.liveCardManager;
                String pluginId = appId;
                c1459530nyW.getClass();
                Intrinsics.checkNotNullParameter(pluginId, "pluginId");
                c1459530nyW.LIZ.put(pluginId, card);
            }
        });
    }
}
