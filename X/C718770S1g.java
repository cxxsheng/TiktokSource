package X;

import com.ss.android.ugc.gamora.editor.EditPageNextStepWatchman;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718770S1g {
    public static final boolean LIZ(C0S1H c0s1h) {
        Intrinsics.checkNotNullParameter(c0s1h, "<this>");
        VEEditor.VEState state = c0s1h.getState();
        if (state == null) {
            state = VEEditor.VEState.ERROR;
        }
        int value = state.getValue();
        if (value > VEEditor.VEState.INITIALIZED.getValue() && value < VEEditor.VEState.STOPPED.getValue()) {
            return true;
        }
        C1G59.LJI(C1145460fnx.LIZIZ, "veeditor is not correct prepared");
        EditPageNextStepWatchman.LIZ("200010", "");
        return false;
    }
}
