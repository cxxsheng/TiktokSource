package X;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.widget.HorizontallyState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SUA, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SUA {
    public final /* synthetic */ TrackGroup LIZ;

    public C0SUA(TrackGroup trackGroup) {
        this.LIZ = trackGroup;
    }

    public final void LIZ(NLETrackSlot slot, long j, long j2, long j3, boolean z, HorizontallyState side) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(side, "side");
        InterfaceC725990STa interfaceC725990STa = this.LIZ.I;
        if (interfaceC725990STa != null) {
            interfaceC725990STa.LIZIZ(slot, j, j2, j3, z, side);
        }
    }
}
