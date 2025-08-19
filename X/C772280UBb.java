package X;

import com.bytedance.ies.nle.editor_jni.NLEImageResourceHandler;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0UBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772280UBb extends NLEImageResourceHandler {
    public static final C772280UBb LIZLLL = new C772280UBb();
    public String LIZ;
    public Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ = new LinkedHashMap();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (r0 == null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (r0 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b5, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b4 A[PHI: r0
      0x00b4: PHI (r0v21 java.lang.String) = (r0v17 java.lang.String), (r0v25 java.lang.String) binds: [B:24:0x0055, B:15:0x0032] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.bytedance.ies.nle.editor_jni.NLEImageResourceHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String GetResource(com.bytedance.ies.nle.editor_jni.NLEResourceNode r4) {
        /*
            r3 = this;
            java.lang.String r0 = "resource"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.ies.nle.editor_jni.NLEImageResourceType r0 = r4.LIZLLL()
            if (r0 != 0) goto L58
            r0 = -1
        Lc:
            java.lang.String r2 = ""
            switch(r0) {
                case 1: goto L90;
                case 2: goto L61;
                case 3: goto L61;
                case 4: goto La2;
                case 5: goto L98;
                case 6: goto L35;
                case 7: goto L35;
                case 8: goto L12;
                default: goto L11;
            }
        L11:
            return r2
        L12:
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.LIZJ
            if (r1 == 0) goto L24
            java.lang.String r0 = r4.LIZIZ()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Lb5
        L24:
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.LIZIZ
            if (r1 == 0) goto L11
            java.lang.String r0 = r4.LIZIZ()
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Lb4
            return r2
        L35:
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.LIZJ
            if (r1 == 0) goto L47
            java.lang.String r0 = r4.LIZIZ()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Lb5
        L47:
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.LIZIZ
            if (r1 == 0) goto L11
            java.lang.String r0 = r4.LIZIZ()
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Lb4
            return r2
        L58:
            int[] r1 = X.C772310UBe.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            goto Lc
        L61:
            java.lang.String r0 = r3.LIZ
            if (r0 == 0) goto L85
            int r0 = r0.length()
            if (r0 <= 0) goto L85
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r3.LIZ
            r1.append(r0)
            r0 = 47
            r1.append(r0)
            java.lang.String r0 = r4.LJFF()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r2
        L85:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            r0.toString()
            r1.<init>(r0)
            throw r1
        L90:
            java.lang.String r2 = r4.LJFF()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
        L98:
            java.lang.String r1 = r4.LJFF()
            java.lang.String r0 = "getResourceId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        La2:
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.LIZIZ
            if (r1 == 0) goto Lb3
            java.lang.String r0 = r4.LJFF()
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lb3
            return r0
        Lb3:
            return r2
        Lb4:
            return r0
        Lb5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C772280UBb.GetResource(com.bytedance.ies.nle.editor_jni.NLEResourceNode):java.lang.String");
    }
}
