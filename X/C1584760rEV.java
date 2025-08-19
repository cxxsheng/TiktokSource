package X;

/* renamed from: X.0rEV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584760rEV {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1584790rEY LIZ(int r14, android.text.Editable r15, boolean r16) {
        /*
            r13 = 0
            if (r15 == 0) goto L99
            java.lang.String r12 = r15.toString()
            r7 = 0
            if (r16 == 0) goto L81
            int r1 = r12.length()
            java.lang.Class<com.bytedance.android.live.core.widget.text.ILiveSpan> r0 = com.bytedance.android.live.core.widget.text.ILiveSpan.class
            java.lang.Object[] r8 = r15.getSpans(r7, r1, r0)
            com.bytedance.android.live.core.widget.text.ILiveSpan[] r8 = (com.bytedance.android.live.core.widget.text.ILiveSpan[]) r8
            if (r8 == 0) goto L82
            int r0 = r8.length
            if (r0 <= 0) goto L82
            r10 = r8[r7]
            int r6 = r15.getSpanStart(r10)
        L21:
            char[] r11 = r12.toCharArray()
            r5 = 0
            r4 = 0
            r1 = 0
            r3 = 0
            r2 = 0
        L2a:
            int r0 = r12.length()
            if (r7 >= r0) goto L85
            char r0 = r11[r7]
            boolean r0 = X.C07SH.LIZIZ(r0)
            if (r0 == 0) goto L54
            int r9 = r7 + 1
            int r0 = r12.length()
            if (r9 >= r0) goto L52
            char r0 = r11[r9]
            boolean r0 = X.C07SH.LIZIZ(r0)
            if (r0 == 0) goto L52
            int r5 = r5 + 1
            int r3 = r3 + 1
            int r7 = r7 + 2
        L4e:
            if (r5 > r14) goto L2a
            r4 = r7
            goto L2a
        L52:
            r7 = r9
            goto L4e
        L54:
            if (r10 == 0) goto L7c
            if (r7 != r6) goto L7c
            int r5 = r5 + 1
            int r2 = r2 + 1
            java.lang.String r0 = r10.getDesc()
            if (r0 == 0) goto L77
            java.lang.String r0 = r10.getDesc()
            int r0 = r0.length()
            int r7 = r7 + r0
        L6b:
            int r1 = r1 + 1
            int r0 = r8.length
            if (r1 >= r0) goto L7a
            r10 = r8[r1]
            int r6 = r15.getSpanStart(r10)
            goto L4e
        L77:
            int r7 = r7 + 4
            goto L6b
        L7a:
            r10 = r13
            goto L4e
        L7c:
            int r5 = r5 + 1
            int r7 = r7 + 1
            goto L4e
        L81:
            r8 = r13
        L82:
            r10 = r13
            r6 = 0
            goto L21
        L85:
            X.0rEY r1 = new X.0rEY
            r1.<init>()
            r1.LIZJ = r3
            r1.LIZLLL = r2
            int r0 = r12.length()
            r1.LJ = r0
            r1.LIZIZ = r5
            r1.LIZ = r4
            return r1
        L99:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1584760rEV.LIZ(int, android.text.Editable, boolean):X.0rEY");
    }
}
