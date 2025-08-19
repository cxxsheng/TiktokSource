package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.CommonDynamicIslandLayoutManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Q5T, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q5T implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CommonDynamicIslandLayoutManager a;

    public C0Q5T(CommonDynamicIslandLayoutManager commonDynamicIslandLayoutManager) {
        this.a = commonDynamicIslandLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ALogger.i(this.a.c, "3d兼容-第一次布局Natvie更新完毕，打断3d礼物播放");
        C664430Pv4 c664430Pv4 = new C664430Pv4("dynamicIslandLayoutCompleted", null, null, null, null, null, 96);
        DataCenter dataCenter = this.a.a;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_multi_lick_dynamic_event_change", c664430Pv4);
        }
    }
}
