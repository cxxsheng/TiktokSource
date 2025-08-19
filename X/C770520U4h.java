package X;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770520U4h extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C770530U4i b;
    public final C406260Fpd c;
    public final String d;

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00dd, code lost:
    
        if (java.lang.Math.abs(r2 - r10) <= 10) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0193  */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0T42 r16, X.C0R93 r17) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C770520U4h.LIZJ(X.0T42, X.0R93):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C770520U4h(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C770530U4i input, C406260Fpd output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "InpaintingCompressResourceTask";
    }
}
