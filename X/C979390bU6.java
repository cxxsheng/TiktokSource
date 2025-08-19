package X;

import bytekn.foundation.logger.Log;
import com.bytedance.locallife.aweme.groupon.ai.NearbyClientAiBusiness;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper.GrouponClientAiTaskHelper;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.GrouponTabFeedsSettings;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.0bU6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979390bU6 {
    public static final /* synthetic */ int LIZLLL = 0;
    public NearbyPageType LIZ;
    public InterfaceC980900bWX LIZIZ;
    public C980760bWJ LIZJ;

    public static void LIZIZ() {
        GrouponTabFeedsSettings.LIZ.getClass();
        if (!Intrinsics.areEqual(GrouponTabFeedsSettings.LIZ().LIZ(), Boolean.TRUE)) {
            Log.INSTANCE.d("ClientAiRefreshMsgMgr", "onEnter...abort while canPreInitClientAiSdk != true");
        } else {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bU7
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v2, types: [X.0bU8] */
                @Override // java.lang.Runnable
                public final void run() {
                    Log.INSTANCE.d("ClientAiRefreshMsgMgr", "onEnter...initSdk");
                    C2401111IsM.LIZIZ.LJIIL().LIZLLL(new C13DY() { // from class: X.0bU8
                        @Override // X.C13DY
                        public final void onResult(JSONObject jSONObject) {
                            boolean z;
                            if (jSONObject != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            Log log = Log.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onEnter...initSdkSuccess = ");
                            sb.append(z);
                            log.d("ClientAiRefreshMsgMgr", StringBuilderCache.release(sb));
                            if (z) {
                                C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                                c2401111IsM.LJIIL().LJI(NearbyClientAiBusiness.GROUPON_FEED_REFRESH);
                                c2401111IsM.LJIIL().LJI(NearbyClientAiBusiness.FEATURE_CENTER);
                            }
                        }
                    });
                }
            });
        }
    }

    public final void LIZJ() {
        Log.INSTANCE.d("ClientAiRefreshMsgMgr", "onPageCreate...");
        NearbyPageType nearbyPageType = this.LIZ;
        if (nearbyPageType == null) {
            return;
        }
        C979430bUA.LIZ.put(C997300bwz.LIZIZ(nearbyPageType), new InterfaceC979460bUD() { // from class: X.0bU5
            @Override // X.InterfaceC979460bUD
            public final void onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                C979390bU6 c979390bU6 = this.LIZ;
                c979390bU6.getClass();
                Log log = Log.INSTANCE;
                log.d("ClientAiRefreshMsgMgr", "handleMsg...");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleMsg...msg = ");
                sb.append(message);
                log.d("ClientAiRefreshMsgMgr", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(message.optString(Scene.SCENE_SERVICE), "task")) {
                    NearbyPageType nearbyPageType2 = c979390bU6.LIZ;
                    if (nearbyPageType2 != null) {
                        C972830bJW<GrouponClientAiTaskHelper> c972830bJW = GrouponClientAiTaskHelper.LIZIZ;
                        GrouponClientAiTaskHelper grouponClientAiTaskHelperLIZ = GrouponClientAiTaskHelper.LIZIZ.LIZ(nearbyPageType2, true);
                        if (grouponClientAiTaskHelperLIZ != null) {
                            grouponClientAiTaskHelperLIZ.LIZIZ(message);
                            return;
                        }
                        return;
                    }
                    return;
                }
                InterfaceC980900bWX interfaceC980900bWX = c979390bU6.LIZIZ;
                if (interfaceC980900bWX == null || interfaceC980900bWX.SC() != FeedTab.RECOMMEND.getTabId()) {
                    return;
                }
                c979390bU6.LIZ(message);
            }
        });
        if (!C979430bUA.LIZIZ) {
            C2401111IsM.LIZIZ.LJIIL().LJ(NearbyClientAiBusiness.GROUPON_FEED_REFRESH, C979430bUA.LIZJ);
            C979430bUA.LIZIZ = true;
        }
        C1009660cGv.LIZIZ(this);
    }

    public final void LIZLLL() {
        Log.INSTANCE.d("ClientAiRefreshMsgMgr", "onPageDestroyed...");
        NearbyPageType nearbyPageType = this.LIZ;
        if (nearbyPageType == null) {
            return;
        }
        Map<String, InterfaceC979460bUD> map = C979430bUA.LIZ;
        map.put(C997300bwz.LIZIZ(nearbyPageType), null);
        if (map.isEmpty() && C979430bUA.LIZIZ) {
            C2401111IsM.LIZIZ.LJIIL().LIZIZ(NearbyClientAiBusiness.GROUPON_FEED_REFRESH);
            C979430bUA.LIZIZ = false;
        }
        C1009660cGv.LIZJ(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveTest(C979480bUF msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log log = Log.INSTANCE;
        log.d("ClientAiRefreshMsgMgr", "onReceiveTest...");
        log.d("ClientAiRefreshMsgMgr", "doTestRefresh...");
        LIZ(new JSONObject());
    }

    public final void LIZ(JSONObject jSONObject) {
        int scrollOffset;
        RefreshType refreshType;
        Log log = Log.INSTANCE;
        log.d("ClientAiRefreshMsgMgr", "doRefresh...");
        NearbyPageType nearbyPageType = this.LIZ;
        if (nearbyPageType == null) {
            return;
        }
        String strOptString = jSONObject.optString("return_from");
        String strOptString2 = jSONObject.optString("refresh_scene");
        RefreshScene refreshScene = RefreshScene.NOW;
        log.d("ClientAiRefreshMsgMgr", "getRefreshType...");
        InterfaceC980900bWX interfaceC980900bWX = this.LIZIZ;
        if (interfaceC980900bWX != null) {
            scrollOffset = interfaceC980900bWX.getScrollOffset();
        } else {
            scrollOffset = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRefreshType...scrollOffset = ");
        sb.append(scrollOffset);
        sb.append("px, ");
        sb.append(C987640bhP.LIZIZ(Integer.valueOf(scrollOffset)));
        sb.append("dp");
        log.d("ClientAiRefreshMsgMgr", StringBuilderCache.release(sb));
        if (2 == C973580bKj.LIZ() && C987640bhP.LIZIZ(Integer.valueOf(scrollOffset)) < 65) {
            refreshType = RefreshType.CROSS_ENTRANCE_REFRESH_FULLY;
        } else {
            refreshType = RefreshType.CROSS_ENTRANCE_REFRESH_PARTLY;
        }
        String str = null;
        C979490bUG.LIZ(new C973600bKl(refreshScene, refreshType, null, strOptString, null, strOptString2, false, null, 0, 468), nearbyPageType);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("refresh_type", "passive");
        eventMapBuilderNewBuilder.appendParam("refresh_scene", jSONObject.optString("refresh_scene"));
        C980760bWJ c980760bWJ = this.LIZJ;
        String str2 = null;
        if (c980760bWJ != null) {
            str = c980760bWJ.c;
        }
        eventMapBuilderNewBuilder.appendParam("groupon_session_id", str);
        C980760bWJ c980760bWJ2 = this.LIZJ;
        if (c980760bWJ2 != null) {
            str2 = c980760bWJ2.b;
        }
        eventMapBuilderNewBuilder.appendParam("fresh_session_id", str2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("groupon_passive_refresh", mapBuilder);
    }
}
