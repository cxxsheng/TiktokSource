package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;

/* renamed from: X.0SLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723940SLd {
    public static void LIZ(NLEEditor nLEEditor, boolean z, String str, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if (nLEEditor != null) {
            nLEEditor.LIZJ();
        }
        if (z) {
            if (str == null) {
                if (nLEEditor != null) {
                    nLEEditor.LJFF();
                    nLEEditor.LJIJ(500L, 500L);
                }
            } else if (nLEEditor != null) {
                nLEEditor.LJ(str);
                nLEEditor.LJIJ(500L, 500L);
            }
            InterfaceC724120SLv interfaceC724120SLv = C724080SLr.LIZ;
            if (interfaceC724120SLv != null) {
                interfaceC724120SLv.onDone();
            }
        }
    }
}
