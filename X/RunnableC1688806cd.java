package X;

import com.bytedance.android.livesdk.microom.enhance.NormalRoomMicListWidget;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.06cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class RunnableC1688806cd implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NormalRoomMicListWidget a;
    public final /* synthetic */ long b;

    public RunnableC1688806cd(long j, NormalRoomMicListWidget normalRoomMicListWidget) {
        this.a = normalRoomMicListWidget;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NormalRoomMicListWidget normalRoomMicListWidget = this.a;
        long j = this.b;
        normalRoomMicListWidget.th((int) j, (int) j, false);
    }
}
