package X;

import O.O;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.JSEventConsumer;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkHybridCardReuseManager;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkRenderWidgetReuseManager;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gecko.ILiveGeckoClient;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistributionImpl;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Q3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668330Q3g {
    public static final /* synthetic */ int LJIIL = 0;
    public final Context LIZ;
    public DataCenter LIZIZ;
    public ViewGroup LIZJ;
    public InterfaceC668390Q3m LIZLLL;
    public InterfaceC668390Q3m LJ;
    public boolean LJFF;
    public final ArrayList<JsonObject> LJI;
    public final ArrayList<JsonObject> LJII;
    public final ArrayList<JsonObject> LJIIIIZZ;
    public JsonObject LJIIIZ;
    public final boolean LJIIJ;
    public JSEventConsumer LJIIJJI;

    public final void LJFF() {
        if (C0C6S.LIZ()) {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0Q3l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    sb.append(":load micseat card start");
                    ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
                    InterfaceC668390Q3m interfaceC668390Q3m = this.a.LJ;
                    if (interfaceC668390Q3m != null) {
                        interfaceC668390Q3m.yp0(null, null);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(ThreadMethodProxy.currentThread().getName());
                    sb2.append(":load micseat card end");
                    ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb2));
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(":load micseat card 2 start");
        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
        InterfaceC668390Q3m interfaceC668390Q3m = this.LJ;
        if (interfaceC668390Q3m == null) {
            return;
        }
        interfaceC668390Q3m.yp0(null, null);
    }

    public static boolean LIZLLL() {
        Long lLIZ;
        long jLongValue;
        LiveResourcesDistribution liveResourcesDistribution = LiveResourcesDistribution.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("social_linkmic_dynamic_lynx_");
        sb.append("douyin");
        String channel = StringBuilderCache.release(sb);
        liveResourcesDistribution.getClass();
        Intrinsics.checkNotNullParameter(channel, "channel");
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = liveResourcesDistribution.LIZ;
        liveResourcesDistributionImpl.getClass();
        ILiveGeckoClient iLiveGeckoClient = liveResourcesDistributionImpl.LIZ;
        if (iLiveGeckoClient != null) {
            lLIZ = iLiveGeckoClient.LIZ(channel);
        } else {
            lLIZ = null;
        }
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isRenderWidgetStartEventOptGeckoSupportVersion: version=");
        sb2.append(jLongValue);
        ALogger.d("MultiLinkMainHybridCardManager", StringBuilderCache.release(sb2));
        if (jLongValue != 0) {
            if (jLongValue > 0 && jLongValue < C668290Q3c.LIZ.getValue().getStartEventOptVersion()) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final void LJIILL() {
        if (C0C6S.LIZLLL()) {
            JSEventConsumer jSEventConsumer = this.LJIIJJI;
            if (jSEventConsumer != JSEventConsumer.Dual && jSEventConsumer != JSEventConsumer.RootWidget && jSEventConsumer != JSEventConsumer.LogicWidget && jSEventConsumer != JSEventConsumer.FeedRootWidget) {
                Iterator<JsonObject> it = this.LJI.iterator();
                while (it.hasNext()) {
                    JsonObject next = it.next();
                    InterfaceC668390Q3m interfaceC668390Q3m = this.LIZLLL;
                    if (interfaceC668390Q3m != null) {
                        interfaceC668390Q3m.sendJsEvent("onLinkmicStatusChange", next);
                    }
                    LJIIJ(next);
                }
            } else {
                Iterator<JsonObject> it2 = this.LJII.iterator();
                while (it2.hasNext()) {
                    JsonObject next2 = it2.next();
                    InterfaceC668390Q3m interfaceC668390Q3m2 = this.LIZLLL;
                    if (interfaceC668390Q3m2 != null) {
                        interfaceC668390Q3m2.sendJsEvent("onLinkmicStatusChange", next2);
                    }
                    LJIIJ(next2);
                }
            }
            this.LJII.clear();
            this.LJI.clear();
            return;
        }
        Iterator<JsonObject> it3 = this.LJII.iterator();
        while (it3.hasNext()) {
            JsonObject next3 = it3.next();
            InterfaceC668390Q3m interfaceC668390Q3m3 = this.LIZLLL;
            if (interfaceC668390Q3m3 != null) {
                interfaceC668390Q3m3.sendJsEvent("onLinkmicStatusChange", next3);
            }
        }
        this.LJII.clear();
    }

    public final void LJIILLIIL() {
        if (C0C6S.LIZLLL()) {
            JSEventConsumer jSEventConsumer = this.LJIIJJI;
            if (jSEventConsumer == JSEventConsumer.Dual || jSEventConsumer == JSEventConsumer.RenderWidget) {
                Iterator<JsonObject> it = this.LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    JsonObject next = it.next();
                    InterfaceC668390Q3m interfaceC668390Q3m = this.LJ;
                    if (interfaceC668390Q3m != null) {
                        interfaceC668390Q3m.sendJsEvent("onLinkmicStatusChange", next);
                    }
                    LJIIJ(next);
                }
            }
            this.LJIIIIZZ.clear();
            return;
        }
        Iterator<JsonObject> it2 = this.LJIIIIZZ.iterator();
        while (it2.hasNext()) {
            JsonObject next2 = it2.next();
            InterfaceC668390Q3m interfaceC668390Q3m2 = this.LJ;
            if (interfaceC668390Q3m2 != null) {
                interfaceC668390Q3m2.sendJsEvent("onLinkmicStatusChange", next2);
            }
            LJIIJ(next2);
        }
        this.LJIIIIZZ.clear();
    }

    public final void LJII() throws JSONException {
        View viewGQ;
        MutableContextWrapper mutableContextWrapper;
        View hybridView;
        View hybridView2;
        ALogger.i("MultiLinkDynamicWidget", "MultiLinkMainHybridCardManager onDestroy");
        InterfaceC668390Q3m interfaceC668390Q3m = this.LIZLLL;
        if (interfaceC668390Q3m != null) {
            interfaceC668390Q3m.FN();
        }
        InterfaceC668390Q3m interfaceC668390Q3m2 = this.LJ;
        if (interfaceC668390Q3m2 != null) {
            interfaceC668390Q3m2.FN();
        }
        if (C668970Q5s.LJJIL().LJIILJJIL()) {
            if (C668970Q5s.LJI().enableMemoryLeakOpt()) {
                InterfaceC668390Q3m interfaceC668390Q3m3 = this.LIZLLL;
                if (interfaceC668390Q3m3 != null) {
                    hybridView2 = interfaceC668390Q3m3.getHybridView();
                } else {
                    hybridView2 = null;
                }
                Context contextLJI = C1621630sBy.LJI();
                Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                LJIIIIZZ(contextLJI, hybridView2);
            }
            MultiLinkHybridCardReuseManager multiLinkHybridCardReuseManager = MultiLinkHybridCardReuseManager.LIZ;
            MultiLinkHybridCardReuseManager.LIZLLL(this.LIZLLL, this.LIZIZ, null);
        } else {
            InterfaceC668390Q3m interfaceC668390Q3m4 = this.LIZLLL;
            if (interfaceC668390Q3m4 != null) {
                interfaceC668390Q3m4.release();
                ViewGroup viewGroup = this.LIZJ;
                if (viewGroup != null) {
                    InterfaceC668390Q3m interfaceC668390Q3m5 = this.LIZLLL;
                    if (interfaceC668390Q3m5 != null) {
                        viewGQ = interfaceC668390Q3m5.GQ();
                    } else {
                        viewGQ = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewGQ);
                }
            }
        }
        boolean z = C668340Q3h.LIZ;
        String lynxUrl = C668340Q3h.LJI();
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unloadRootWidget, lynxUrl: ");
        sb.append(lynxUrl);
        ALogger.i("MultiLinkDynamicFullLinkMonitor", StringBuilderCache.release(sb));
        if (C0Q37.LIZ()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lynx_url", lynxUrl);
            String str = String.format("unloadRootWidget, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ALogger.d("MultiLinkDynamicFullLinkMonitor", str);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiRevenue, MultiTraceData$TraceEvent.MultiLinkDynamic, "multilink_dynamic_native_root_widget_unload", 0, null, jSONObject, 88);
        }
        if (C668970Q5s.LJJIL().LJIIJJI()) {
            if (C668970Q5s.LJI().enableMemoryLeakOpt()) {
                InterfaceC668390Q3m interfaceC668390Q3m6 = this.LJ;
                if (interfaceC668390Q3m6 != null) {
                    hybridView = interfaceC668390Q3m6.getHybridView();
                } else {
                    hybridView = null;
                }
                Context contextLJI2 = C1621630sBy.LJI();
                Intrinsics.checkNotNullExpressionValue(contextLJI2, "getContext(...)");
                LJIIIIZZ(contextLJI2, hybridView);
            }
            MultiLinkRenderWidgetReuseManager multiLinkRenderWidgetReuseManager = MultiLinkRenderWidgetReuseManager.LIZ;
            MultiLinkRenderWidgetReuseManager.LJI(this.LJ, this.LIZIZ, null);
        } else {
            InterfaceC668390Q3m interfaceC668390Q3m7 = this.LJ;
            if (interfaceC668390Q3m7 != null) {
                interfaceC668390Q3m7.FN();
            }
            InterfaceC668390Q3m interfaceC668390Q3m8 = this.LJ;
            if (interfaceC668390Q3m8 != null) {
                interfaceC668390Q3m8.release();
            }
        }
        this.LIZLLL = null;
        this.LJ = null;
        this.LJII.clear();
        this.LJIIIIZZ.clear();
        if (C668970Q5s.LJI().enableMemoryLeakOpt()) {
            Context context = this.LIZ;
            if ((context instanceof MutableContextWrapper) && (mutableContextWrapper = (MutableContextWrapper) context) != null) {
                mutableContextWrapper.setBaseContext(C1621630sBy.LJI());
            }
            this.LIZJ = null;
            this.LIZIZ = new DataCenter();
        }
    }

    public static Context LIZIZ(MutableContextWrapper mutableContextWrapper) {
        Context baseContext = mutableContextWrapper.getBaseContext();
        if (baseContext instanceof MutableContextWrapper) {
            return LIZIZ((MutableContextWrapper) baseContext);
        }
        Intrinsics.checkNotNull(baseContext);
        return baseContext;
    }

    public static void LJ(final InterfaceC668390Q3m interfaceC668390Q3m) {
        if (C0C6S.LIZ()) {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0Q3o
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    sb.append(":load card start");
                    ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
                    InterfaceC668390Q3m interfaceC668390Q3m2 = interfaceC668390Q3m;
                    if (interfaceC668390Q3m2 != null) {
                        interfaceC668390Q3m2.yp0(null, null);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(ThreadMethodProxy.currentThread().getName());
                    sb2.append(":load card end");
                    ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb2));
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(":load card 2 start");
        ALogger.i("MultiLinkDynamicWidget-Time", StringBuilderCache.release(sb));
        if (interfaceC668390Q3m == null) {
            return;
        }
        interfaceC668390Q3m.yp0(null, null);
    }

    public static JsonObject LIZ(IRoom iRoom) {
        Integer numLJI;
        ILinkerDetail linkerDetail;
        JsonObject jsonObject = new JsonObject();
        if (iRoom != null && (linkerDetail = iRoom.getLinkerDetail()) != null) {
            numLJI = Integer.valueOf(linkerDetail.getUiLayout());
        } else {
            numLJI = C309430Bxq.LJI();
        }
        jsonObject.addProperty("ui_layout", numLJI);
        jsonObject.addProperty(Scene.SCENE_SERVICE, Integer.valueOf(C309430Bxq.LJ()));
        JsonArray jsonArray = new JsonArray();
        Iterator<T> it = C297540Bef.LIZLLL().iterator();
        while (it.hasNext()) {
            jsonArray.add(Integer.valueOf(((Number) it.next()).intValue()));
        }
        jsonObject.add("play_mode", jsonArray);
        return jsonObject;
    }

    public static void LJIIJ(JsonObject jsonObject) {
        String asString;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ2;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ3;
        JsonElement jsonElement = jsonObject.get("type");
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            asString = "";
        }
        int iHashCode = asString.hashCode();
        if (iHashCode != -1753865563) {
            if (iHashCode != 177093645) {
                if (iHashCode == 2011270307 && asString.equals("layout_info") && (multiSceneEnterRoomStatisticsUtilsLIZ3 = C307960BvT.LIZ()) != null) {
                    IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ3, "native_send_layout_info", 0L, 2, null);
                    return;
                }
                return;
            }
            if (!asString.equals("linkmic") || (multiSceneEnterRoomStatisticsUtilsLIZ2 = C307960BvT.LIZ()) == null) {
                return;
            }
            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ2, "native_send_ui_layout", 0L, 2, null);
            return;
        }
        if (!asString.equals("guest_list") || (multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ()) == null) {
            return;
        }
        IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ, "native_send_guest_list", 0L, 2, null);
    }

    public final void LJIIIZ(JsonObject jsonObject) {
        Object tag;
        Boolean bool;
        boolean zBooleanValue;
        Boolean bool2;
        View viewGQ;
        View viewGQ2;
        InterfaceC668390Q3m interfaceC668390Q3m = this.LIZLLL;
        Object tag2 = null;
        if (interfaceC668390Q3m != null && (viewGQ2 = interfaceC668390Q3m.GQ()) != null) {
            tag = viewGQ2.getTag(R.id._1au_res_0x7f0ab1e2);
        } else {
            tag = null;
        }
        if (tag instanceof Boolean) {
            bool = (Boolean) tag;
        } else {
            bool = null;
        }
        boolean zBooleanValue2 = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        InterfaceC668390Q3m interfaceC668390Q3m2 = this.LJ;
        if (interfaceC668390Q3m2 != null && (viewGQ = interfaceC668390Q3m2.GQ()) != null) {
            tag2 = viewGQ.getTag(R.id._1au_res_0x7f0ab1e2);
        }
        if ((tag2 instanceof Boolean) && (bool2 = (Boolean) tag2) != null) {
            zBooleanValue2 = bool2.booleanValue();
        }
        jsonObject.addProperty("root_widget_reuse", Boolean.valueOf(zBooleanValue));
        jsonObject.addProperty("render_widget_reuse", Boolean.valueOf(zBooleanValue2));
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ.LJIIIIZZ = zBooleanValue;
        }
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ2 = C307960BvT.LIZ();
        if (multiSceneEnterRoomStatisticsUtilsLIZ2 != null) {
            multiSceneEnterRoomStatisticsUtilsLIZ2.LJIIIZ = zBooleanValue2;
        }
    }

    public final void LJIIJJI(InterfaceC668390Q3m interfaceC668390Q3m) {
        if (interfaceC668390Q3m != null) {
            interfaceC668390Q3m.Z90();
            interfaceC668390Q3m.registerMethod("registerMessage", new BaseStatefulMethod.Provider() { // from class: X.0Q3v
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0Q4N(this.a.LIZIZ);
                }
            });
            interfaceC668390Q3m.registerMethod("registerMessageLatch", new BaseStatefulMethod.Provider() { // from class: X.0Q3p
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).provideRegisterMessageLatchMethod(this.a.LIZIZ);
                }
            });
            interfaceC668390Q3m.registerMethod("registerWrds", new BaseStatefulMethod.Provider() { // from class: X.0Q3q
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).provideRegisterWRDSMethod(this.a.LIZIZ);
                }
            });
            interfaceC668390Q3m.registerMethod("updateLinkmicStatus", new BaseStatefulMethod.Provider() { // from class: X.0Pf5
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0Q34(false, (C654240Ped) null, 7);
                }
            });
            interfaceC668390Q3m.registerMethod("reportAggregateALog", new BaseStatefulMethod.Provider() { // from class: X.0Bsk
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C306300Bsn();
                }
            });
            interfaceC668390Q3m.registerMethod("getLinkmicStatus", new BaseStatefulMethod.Provider() { // from class: X.0BsY
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0C3J(null);
                }
            });
            interfaceC668390Q3m.registerMethod("reportLinkmicStatus", new BaseStatefulMethod.Provider() { // from class: X.0Bm8
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0B7C();
                }
            });
            interfaceC668390Q3m.registerMethod("getLiveNtpTime", new BaseStatefulMethod.Provider() { // from class: X.0Q3s
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).provideGetLiveNtpTimeMethod(this.a.LIZIZ);
                }
            });
        }
    }

    public final void LJIIL(boolean z) throws JSONException {
        String message;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", z);
            InterfaceC668390Q3m interfaceC668390Q3m = this.LIZLLL;
            if (interfaceC668390Q3m != null) {
                interfaceC668390Q3m.sendJsEvent("H5_keyboardStatusChange", jSONObject);
            }
            InterfaceC668390Q3m interfaceC668390Q3m2 = this.LJ;
            if (interfaceC668390Q3m2 != null) {
                interfaceC668390Q3m2.sendJsEvent("H5_keyboardStatusChange", jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.mul53", "senkeyjse", "org/json/JSONException", ProfileManager.VERSION);
            if (!TextUtils.isEmpty(e.getMessage())) {
                message = e.getMessage();
            } else {
                message = "";
            }
            ALogger.d("MultiLinkMainHybridCardManager", O.C("sendKeyboardJsEvent error: ", message));
        }
    }

    public final void LIZJ(JsonObject jsonObject) {
        IRoom value;
        boolean z = C668340Q3h.LIZ;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        IRoom iRoomSafeRoom = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        List listLIZJ = C668340Q3h.LIZJ(0, value);
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        JsonArray jsonArray = new JsonArray();
        Iterator it = listLIZJ.iterator();
        while (it.hasNext()) {
            jsonArray.add(new JsonPrimitive((String) it.next()));
        }
        jsonObject.add("dynamic_seat_support_list", jsonArray);
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter != null) {
            iRoomSafeRoom = DataCenterMiddlewareExKt.safeRoom(dataCenter);
        }
        if (this.LJIIJ) {
            if (this.LJIIIZ == null && iRoomSafeRoom != null) {
                JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, iRoomSafeRoom).getAsJsonObject();
                this.LJIIIZ = asJsonObject;
                this.LIZIZ.lambda$put$1("data_room_cache_json", asJsonObject);
            }
            JsonElement jsonElement = this.LJIIIZ;
            if (jsonElement != null) {
                jsonObject.add("room", jsonElement);
            }
            if (this.LJIIIZ == null) {
                boolean z2 = C668340Q3h.LIZ;
                return;
            }
            return;
        }
        if (iRoomSafeRoom != null) {
            jsonObject.add("room", GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, iRoomSafeRoom).getAsJsonObject());
        } else {
            boolean z3 = C668340Q3h.LIZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd A[Catch: JSONException -> 0x01c9, TryCatch #0 {JSONException -> 0x01c9, blocks: (B:12:0x001a, B:15:0x002c, B:17:0x0031, B:19:0x0037, B:21:0x003d, B:23:0x0043, B:24:0x004a, B:43:0x00b1, B:25:0x0053, B:27:0x0059, B:29:0x0073, B:31:0x0079, B:33:0x0083, B:35:0x0089, B:36:0x008d, B:46:0x00c1, B:48:0x00c7, B:50:0x00cd, B:52:0x00d7, B:54:0x00dd, B:61:0x00f8, B:55:0x00e2, B:57:0x00ec, B:59:0x00f2, B:37:0x009a, B:39:0x00a4, B:41:0x00aa, B:62:0x00fd, B:63:0x011c, B:65:0x0122, B:66:0x0130, B:70:0x015e, B:72:0x0164, B:73:0x0173, B:75:0x0177, B:77:0x017f, B:78:0x018e, B:81:0x01ad, B:83:0x01b9, B:84:0x01c2, B:69:0x0150), top: B:90:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2 A[Catch: JSONException -> 0x01c9, TryCatch #0 {JSONException -> 0x01c9, blocks: (B:12:0x001a, B:15:0x002c, B:17:0x0031, B:19:0x0037, B:21:0x003d, B:23:0x0043, B:24:0x004a, B:43:0x00b1, B:25:0x0053, B:27:0x0059, B:29:0x0073, B:31:0x0079, B:33:0x0083, B:35:0x0089, B:36:0x008d, B:46:0x00c1, B:48:0x00c7, B:50:0x00cd, B:52:0x00d7, B:54:0x00dd, B:61:0x00f8, B:55:0x00e2, B:57:0x00ec, B:59:0x00f2, B:37:0x009a, B:39:0x00a4, B:41:0x00aa, B:62:0x00fd, B:63:0x011c, B:65:0x0122, B:66:0x0130, B:70:0x015e, B:72:0x0164, B:73:0x0173, B:75:0x0177, B:77:0x017f, B:78:0x018e, B:81:0x01ad, B:83:0x01b9, B:84:0x01c2, B:69:0x0150), top: B:90:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f8 A[Catch: JSONException -> 0x01c9, TryCatch #0 {JSONException -> 0x01c9, blocks: (B:12:0x001a, B:15:0x002c, B:17:0x0031, B:19:0x0037, B:21:0x003d, B:23:0x0043, B:24:0x004a, B:43:0x00b1, B:25:0x0053, B:27:0x0059, B:29:0x0073, B:31:0x0079, B:33:0x0083, B:35:0x0089, B:36:0x008d, B:46:0x00c1, B:48:0x00c7, B:50:0x00cd, B:52:0x00d7, B:54:0x00dd, B:61:0x00f8, B:55:0x00e2, B:57:0x00ec, B:59:0x00f2, B:37:0x009a, B:39:0x00a4, B:41:0x00aa, B:62:0x00fd, B:63:0x011c, B:65:0x0122, B:66:0x0130, B:70:0x015e, B:72:0x0164, B:73:0x0173, B:75:0x0177, B:77:0x017f, B:78:0x018e, B:81:0x01ad, B:83:0x01b9, B:84:0x01c2, B:69:0x0150), top: B:90:0x001a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(boolean r15) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C668330Q3g.LJIILJJIL(boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e0  */
    /* JADX WARN: Type inference failed for: r0v128 */
    /* JADX WARN: Type inference failed for: r0v129, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v179 */
    /* JADX WARN: Type inference failed for: r0v180 */
    /* JADX WARN: Type inference failed for: r0v181 */
    /* JADX WARN: Type inference failed for: r0v27, types: [T] */
    /* JADX WARN: Type inference failed for: r1v59, types: [X.0Q3d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.lang.Long r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C668330Q3g.LJI(java.lang.Long):void");
    }

    public static void LJIIIIZZ(Context context, View view) {
        Context context2;
        if (view != null) {
            context2 = view.getContext();
        } else {
            context2 = null;
        }
        if (C668970Q5s.LJJIL().LIZ() && (context2 instanceof MutableContextWrapper)) {
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) context2;
            if (!Intrinsics.areEqual(mutableContextWrapper.getBaseContext(), context)) {
                if (C668970Q5s.LJI().enableMemoryLeakFix() && (context instanceof MutableContextWrapper)) {
                    context = LIZIZ((MutableContextWrapper) context);
                }
                mutableContextWrapper.setBaseContext(context);
            }
        }
    }

    public final void LJIILIIL(JsonObject jsonData, boolean z) {
        InterfaceC668390Q3m interfaceC668390Q3m;
        Intrinsics.checkNotNullParameter(jsonData, "jsonData");
        if (C0C6S.LIZLLL()) {
            if (z) {
                InterfaceC668390Q3m interfaceC668390Q3m2 = this.LIZLLL;
                if (interfaceC668390Q3m2 != null) {
                    interfaceC668390Q3m2.sendJsEvent("onLinkmicStatusChange", jsonData);
                }
            } else {
                int i = C0Q31.LIZ[this.LJIIJJI.ordinal()];
                if (i != 1 && i != 2 && i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            InterfaceC668390Q3m interfaceC668390Q3m3 = this.LIZLLL;
                            if (interfaceC668390Q3m3 != null) {
                                interfaceC668390Q3m3.sendJsEvent("onLinkmicStatusChange", jsonData);
                            }
                            InterfaceC668390Q3m interfaceC668390Q3m4 = this.LJ;
                            if (interfaceC668390Q3m4 != null) {
                                interfaceC668390Q3m4.sendJsEvent("onLinkmicStatusChange", jsonData);
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        InterfaceC668390Q3m interfaceC668390Q3m5 = this.LJ;
                        if (interfaceC668390Q3m5 != null) {
                            interfaceC668390Q3m5.sendJsEvent("onLinkmicStatusChange", jsonData);
                        }
                    }
                } else {
                    InterfaceC668390Q3m interfaceC668390Q3m6 = this.LIZLLL;
                    if (interfaceC668390Q3m6 != null) {
                        interfaceC668390Q3m6.sendJsEvent("onLinkmicStatusChange", jsonData);
                    }
                }
            }
        } else {
            InterfaceC668390Q3m interfaceC668390Q3m7 = this.LIZLLL;
            if (interfaceC668390Q3m7 != null) {
                interfaceC668390Q3m7.sendJsEvent("onLinkmicStatusChange", jsonData);
            }
            InterfaceC668390Q3m interfaceC668390Q3m8 = this.LJ;
            if (interfaceC668390Q3m8 != null) {
                interfaceC668390Q3m8.sendJsEvent("onLinkmicStatusChange", jsonData);
            }
        }
        InterfaceC668390Q3m interfaceC668390Q3m9 = this.LIZLLL;
        if (interfaceC668390Q3m9 == null || !Intrinsics.areEqual(interfaceC668390Q3m9.vM0(), Boolean.TRUE)) {
            this.LJII.add(jsonData);
            if (z) {
                this.LJI.add(jsonData);
            }
        }
        InterfaceC668390Q3m interfaceC668390Q3m10 = this.LJ;
        if (interfaceC668390Q3m10 == null || !Intrinsics.areEqual(interfaceC668390Q3m10.vM0(), Boolean.TRUE)) {
            this.LJIIIIZZ.add(jsonData);
        }
        InterfaceC668390Q3m interfaceC668390Q3m11 = this.LIZLLL;
        if ((interfaceC668390Q3m11 != null && Intrinsics.areEqual(interfaceC668390Q3m11.vM0(), Boolean.TRUE)) || ((interfaceC668390Q3m = this.LJ) != null && Intrinsics.areEqual(interfaceC668390Q3m.vM0(), Boolean.TRUE))) {
            LJIIJ(jsonData);
        }
    }

    public final void LJIIZILJ(InterfaceC668390Q3m interfaceC668390Q3m, Long l) {
        Object idStr;
        IRoom value;
        IRoom value2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String ownerUserIdString = null;
        if (l == null) {
            InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
            if (room != null && (value2 = room.getValue()) != null) {
                idStr = value2.getIdStr();
            } else {
                idStr = null;
            }
        } else {
            idStr = l;
        }
        InterfaceC1162204Zt<IRoom> room2 = C313670CBe.LJ().getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        }
        String strLIZJ = C307660Buz.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("更新GlobalProps, mHybridCard=");
        sb.append(this.LIZLLL);
        sb.append(", roomId=");
        sb.append(l);
        sb.append(", anchorId=");
        sb.append(ownerUserIdString);
        sb.append(", userId=");
        sb.append(strLIZJ);
        sb.append(", is_feed=0");
        ALogger.i("MultiLinkMainHybridCardManager", StringBuilderCache.release(sb));
        if (idStr != null) {
            linkedHashMap.put("room_id", idStr.toString());
        }
        if (ownerUserIdString != null) {
            linkedHashMap.put("anchor_id", ownerUserIdString);
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strLIZJ) && strLIZJ != null) {
            linkedHashMap.put("user_id", strLIZJ);
        }
        linkedHashMap.put("is_feed", "0");
        if (interfaceC668390Q3m != null) {
            interfaceC668390Q3m.updateGlobalProps(linkedHashMap);
        }
    }

    public C668330Q3g(Context mContext, ViewGroup mLinkRootView, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        this.LJI = new ArrayList<>();
        this.LJII = new ArrayList<>();
        this.LJIIIIZZ = new ArrayList<>();
        this.LJIIJ = C668970Q5s.LJI().enableJsbTransferOpt();
        this.LJIIJJI = JSEventConsumer.Dual;
        this.LIZ = C668970Q5s.LJI().enableMemoryLeakOpt() ? C668470Q3u.LIZ(mContext) : mContext;
        this.LIZIZ = dataCenter;
        this.LIZJ = mLinkRootView;
    }
}
