package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.event.BdpEventService;
import com.bytedance.bdp.serviceapi.defaults.event.IBdpTrackerObserver;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.manager.HostActivityManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ivd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486420Ivd implements IBdpTrackerObserver {
    public final List<String> LIZ = new ArrayList();
    public final List<String> LIZIZ = new ArrayList();
    public final List<String> LIZJ = new ArrayList();
    public final List<String> LIZLLL = new ArrayList();
    public boolean LJ = true;
    public final int LJFF = 50;

    @Override // com.bytedance.bdp.serviceapi.defaults.event.IBdpTrackerObserver
    public final void registerObserver() {
        ((BdpEventService) BdpManager.getInst().getService(BdpEventService.class)).registerGlobalEventCallback(new BdpEventService.AppLogEventCallback() { // from class: X.0Ivc
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
             */
            @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpEventService.AppLogEventCallback
            public final void onEvent(String str, String str2) {
                if (str2 != null) {
                    final C486420Ivd c486420Ivd = this.LIZ;
                    c486420Ivd.getClass();
                    try {
                        if (Intrinsics.areEqual(new JSONObject(str2).optString("_param_for_special", ""), "micro_app")) {
                            try {
                                JSONObject jSONObject = new JSONObject(str2);
                                if (Intrinsics.areEqual(jSONObject.optString("launch_from", ""), "live")) {
                                    if (Intrinsics.areEqual(jSONObject.optString("entrance_form", ""), "live")) {
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.co.bdp36", "isinliv", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            if (!DebugUtil.LIZIZ(BdpBaseApp.getApplication())) {
                                if (str.equals("mp_launch")) {
                                    final Map mapLIZ = C486420Ivd.LIZ(str2);
                                    BdpAppEvent.LazyParamsBuilder lazyParamsBuilder = new BdpAppEvent.LazyParamsBuilder() { // from class: X.0IYY
                                        @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                                        public final void lazyParams() {
                                            kv("mp_id", mapLIZ.get("mp_id"));
                                            kv("entrance_form", mapLIZ.get("entrance_form"));
                                            kv("enter_position", mapLIZ.get("enter_position"));
                                            kv("enter_from_merge", mapLIZ.get("enter_from_merge"));
                                            kv(Scene.SCENE_SERVICE, mapLIZ.get(Scene.SCENE_SERVICE));
                                            kv("launch_from", mapLIZ.get("launch_from"));
                                            kv("location", mapLIZ.get("location"));
                                        }
                                    };
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapLIZ));
                                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(paramsMap).toString()");
                                    ArrayList arrayList = new ArrayList();
                                    if (!((ArrayList) c486420Ivd.LIZ).contains(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                                        arrayList.add("mp_show");
                                    }
                                    if (!((ArrayList) c486420Ivd.LIZIZ).contains(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                                        arrayList.add("mp_click");
                                    }
                                    if ((!arrayList.isEmpty()) && c486420Ivd.LJ) {
                                        final String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "、", null, null, 0, null, null, 62, null);
                                        BdpPool.runOnMain(new Runnable() { // from class: X.0Ive
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("没有上报");
                                                sb.append(strJoinToString$default);
                                                sb.append("埋点或埋点入口参数缺失，请及时补充。有疑问请联系lijiangtao.cherish@bytedance.com");
                                                builder.setContent(StringBuilderCache.release(sb));
                                                builder.cancelable(true);
                                                builder.showCancel(true);
                                                builder.setCancelText("不再提示");
                                                builder.setConfirmText("确认");
                                                BdpModalConfig bdpModalConfigBuild = builder.build();
                                                Activity hostTopActivity = HostActivityManager.getHostTopActivity();
                                                if (hostTopActivity != null) {
                                                    final C486420Ivd c486420Ivd2 = c486420Ivd;
                                                    ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(hostTopActivity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: X.0Ivf
                                                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                                        public final void onConfirmClick() {
                                                        }

                                                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                                        public final /* synthetic */ void onConfirmClickWithContent(String str3) {
                                                            BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str3);
                                                        }

                                                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                                        public final /* synthetic */ void onShow() {
                                                            BdpShowModalCallback.CC.$default$onShow(this);
                                                        }

                                                        @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                                                        public final void onCancelClick() {
                                                            c486420Ivd2.LJ = false;
                                                        }
                                                    });
                                                }
                                            }
                                        });
                                    }
                                    if (!((ArrayList) c486420Ivd.LIZJ).contains(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                                        arrayList.add("mp_preload_miniapp_start");
                                    }
                                    if (!((ArrayList) c486420Ivd.LIZLLL).contains(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                                        arrayList.add("mp_preload_record");
                                    }
                                    if (!arrayList.isEmpty()) {
                                        Event.Builder builder = Event.builder("mp_entrance_not_report", null, null, null);
                                        lazyParamsBuilder.kv("event", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                                        Intrinsics.checkNotNull(lazyParamsBuilder, "null cannot be cast to non-null type com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder");
                                        builder.lazyParamsBuilder(lazyParamsBuilder);
                                        builder.flush();
                                        return;
                                    }
                                    return;
                                }
                                switch (str.hashCode()) {
                                    case 123482092:
                                        if (str.equals("mp_click")) {
                                            c486420Ivd.LIZIZ(str2, c486420Ivd.LIZIZ);
                                            break;
                                        }
                                        break;
                                    case 361443579:
                                        if (str.equals("mp_preload_miniapp_start")) {
                                            c486420Ivd.LIZIZ(str2, c486420Ivd.LIZJ);
                                            break;
                                        }
                                        break;
                                    case 1251382297:
                                        if (str.equals("mp_show")) {
                                            c486420Ivd.LIZIZ(str2, c486420Ivd.LIZ);
                                            break;
                                        }
                                        break;
                                    case 1492505955:
                                        if (str.equals("mp_preload_record")) {
                                            c486420Ivd.LIZIZ(str2, c486420Ivd.LIZLLL);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.co.bdp36", "isfmiapp", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    public static Map LIZ(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap();
            map.put("mp_id", jSONObject.optString("mp_id", ""));
            map.put("entrance_form", jSONObject.optString("entrance_form", ""));
            map.put("enter_position", jSONObject.optString("enter_position", ""));
            map.put("enter_from_merge", jSONObject.optString("enter_from_merge", ""));
            map.put(Scene.SCENE_SERVICE, jSONObject.optString(Scene.SCENE_SERVICE, ""));
            map.put("launch_from", jSONObject.optString("launch_from", ""));
            map.put("location", jSONObject.optString("location", ""));
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.co.bdp36", "gentpma", "java/lang/Exception", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    public final void LIZIZ(String str, List list) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(LIZ(str)));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(paramsMap).toString()");
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.contains(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            arrayList.remove(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (arrayList.size() >= this.LJFF) {
            arrayList.remove(0);
        }
    }
}
