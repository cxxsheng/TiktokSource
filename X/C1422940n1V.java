package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n1V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422940n1V implements InterfaceC278990Apq<C0AOG> {
    public final /* synthetic */ Uri LIZ;
    public final /* synthetic */ WeakReference<Context> LIZIZ;

    @Override // X.InterfaceC278990Apq
    public final void LIZ(C0AOG data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LiveTraceSchemaMonitor.LJIIZILJ(BaseMonitor.MonitorEventModule.ENTER_ROOM, LiveTraceSchemaMonitor.Status.SUCCESS, "金币任务进房成功", this.LIZ.toString(), "RoomDrawActionHandler", null);
    }

    @Override // X.InterfaceC278990Apq
    public final void onFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        LiveTraceSchemaMonitor.LJIIZILJ(BaseMonitor.MonitorEventModule.ENTER_ROOM, LiveTraceSchemaMonitor.Status.ENTER_ROOM_COIN_TASK_FAIL, "金币任务进房获取房间信息失败", this.LIZ.toString(), "RoomDrawActionHandler", null);
        Context context = this.LIZIZ.get();
        if (context != null) {
            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, context, "进入直播间失败，请稍后重试", 0, true, false, 16, (Object) null);
        }
    }

    public C1422940n1V(Uri uri, WeakReference<Context> weakReference) {
        this.LIZ = uri;
        this.LIZIZ = weakReference;
    }
}
