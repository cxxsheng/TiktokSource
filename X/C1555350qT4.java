package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0qT4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555350qT4 extends AbstractC1531560pqh {
    public final String LIZIZ;
    public final String LIZJ;
    public final C1555360qT5 LIZLLL;

    @Override // X.AbstractC1531560pqh
    public final void LIZ() {
    }

    @Override // X.AbstractC1531560pqh
    public final void LIZJ() {
    }

    @Override // X.AbstractC1531560pqh
    public final String LIZIZ(String str) {
        if (str != null && (StringsKt__StringsJVMKt.endsWith$default(str, ".shtml", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(str, ".do", false, 2, null))) {
            return "text/html";
        }
        String strLIZIZ = super.LIZIZ(str);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getMimeType(...)");
        return strLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x01e0 A[EDGE_INSN: B:231:0x01e0->B:95:0x01e0 BREAK  A[LOOP:0: B:81:0x01bb->B:234:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[LOOP:0: B:81:0x01bb->B:234:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:239:? A[LOOP:1: B:109:0x0211->B:239:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e9  */
    @Override // X.AbstractC1531560pqh, X.InterfaceC1530200poV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.webkit.WebResourceResponse intercept(final java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 1187
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1555350qT4.intercept(java.lang.String):android.webkit.WebResourceResponse");
    }

    public C1555350qT4(String geckoDir, String str, String scene) {
        C1555360qT5 c1555360qT5;
        Intrinsics.checkNotNullParameter(geckoDir, "geckoDir");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZIZ = str;
        this.LIZJ = scene;
        if (str != null) {
            c1555360qT5 = new C1555360qT5(str);
        } else {
            c1555360qT5 = null;
        }
        this.LIZLLL = c1555360qT5;
    }
}
