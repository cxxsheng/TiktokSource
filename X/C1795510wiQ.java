package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0wiQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1795510wiQ {
    public static final C1795380wiD LIZ = new InterfaceC1795550wiU() { // from class: X.0wiD
        @Override // X.InterfaceC1795550wiU, com.ss.ttvideoengine.log.VideoEventListener
        public void onEventV2(String str) {
        }

        @Override // com.ss.ttvideoengine.log.VideoEventListener
        public void onEvent() {
            AppBrandLogger.d("VideoEventListenerImpl", "onEvent");
            final JSONArray jSONArrayPopAllEvents = VideoEventManager.instance.popAllEvents();
            if (jSONArrayPopAllEvents != null && jSONArrayPopAllEvents.length() > 0) {
                C0J9U.LJFF(new Runnable() { // from class: X.0wKB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        for (int i = 0; i < jSONArrayPopAllEvents.length(); i++) {
                            try {
                                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayPopAllEvents, i);
                                if (jSONObject != null) {
                                    final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0wfK
                                        public CallbackRunnable _d_p;
                                        public final /* synthetic */ String a = "video_playq";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C485620IuL.LIZLLL().logMisc(this.a, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                        }
                                    });
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.mi.me.m.vi.pl.VideoEventListenerImpl$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                AppBrandLogger.e("VideoEventListenerImpl", th);
                            }
                        }
                    }
                }, ThreadPools.longIO(), true);
            }
        }
    };
}
