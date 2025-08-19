package X;

import com.bytedance.android.livesdk.record.ILiveRecordController;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;

/* renamed from: X.0oXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481410oXo implements IRecorderManager.IRecorderListener {
    public final /* synthetic */ C1481360oXj LIZ;

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager.IRecorderListener
    public final void onRecorderStarted() {
        ILiveRecordController.IRecorderListener iRecorderListener = this.LIZ.LJ;
        if (iRecorderListener != null) {
            iRecorderListener.onRecorderStarted();
        }
    }

    public C1481410oXo(C1481360oXj c1481360oXj) {
        this.LIZ = c1481360oXj;
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager.IRecorderListener
    public final void onRecorderStoped(String str) {
        ILiveRecordController.IRecorderListener iRecorderListener = this.LIZ.LJ;
        if (iRecorderListener != null) {
            iRecorderListener.onRecorderStoped(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager.IRecorderListener
    public final void onRecorderError(int i, Exception exc) {
        this.LIZ.LIZ(i, exc);
    }
}
