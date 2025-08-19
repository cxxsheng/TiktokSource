package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SR6, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SR6 {
    public static PackEditor LIZ(String nleString) {
        Intrinsics.checkNotNullParameter(nleString, "nleString");
        NLEEditor nLEEditor = new NLEEditor();
        nLEEditor.LJIILIIL(nleString);
        PackEditor packEditor = new PackEditor(nLEEditor);
        packEditor.LJIJI();
        return packEditor;
    }
}
