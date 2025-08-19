package X;

import com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel;

/* renamed from: X.0nbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445180nbN implements InterfaceC1438010nPo {
    public final /* synthetic */ C2352281Gvn LIZ;

    public C1445180nbN(C2352281Gvn c2352281Gvn) {
        this.LIZ = c2352281Gvn;
    }

    public final void LIZ(boolean z) {
        IRecordingOperationPanel iRecordingOperationPanel = this.LIZ.b;
        if (iRecordingOperationPanel != null) {
            if (z) {
                iRecordingOperationPanel.onHidePanel("livestreaming");
            } else {
                iRecordingOperationPanel.onShowPanel("livestreaming");
            }
        }
    }
}
