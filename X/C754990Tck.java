package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754990Tck {
    public static final long LIZJ(NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        return nLETrackSlot.LIZIZ() / 1000;
    }

    public static final long LIZLLL(NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        return nLETrackSlot.LJIIJJI() / 1000;
    }

    public static final String LIZ(NLENode nLENode) {
        Intrinsics.checkNotNullParameter(nLENode, "<this>");
        String extra = nLENode.getExtra("douyin");
        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
        return extra;
    }

    public static final String LIZIZ(NLEEditor nLEEditor) {
        Intrinsics.checkNotNullParameter(nLEEditor, "<this>");
        String strLJIIIIZZ = nLEEditor.LJIIIIZZ("douyin");
        Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ, "getGlobalExtra(...)");
        return strLJIIIIZZ;
    }

    public static final void LJ(NLENode nLENode, String value) {
        Intrinsics.checkNotNullParameter(nLENode, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        nLENode.setExtra("douyin", value);
    }

    public static final void LJFF(long j, NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        nLETrackSlot.LJJIII(j * 1000);
    }

    public static final void LJI(long j, NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        nLETrackSlot.LJJIJLIJ(j * 1000);
    }
}
