package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("photo_search_independent_entrance")
/* renamed from: X.0gGI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163030gGI {

    @Group(isDefault = true, value = "默认")
    public static final C782002ul LIZ = new C782002ul(1, 1);

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        if (r0.contains(r2) == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.search.model.SearchEnterParam r9) {
        /*
            r3 = 0
            if (r9 == 0) goto L51
            java.lang.String r2 = r9.getEnterSearchFrom()
            if (r2 == 0) goto L51
            java.util.Set<java.lang.String> r0 = X.C1164040gHv.LIZ
            boolean r0 = r0.contains(r2)
            r5 = 1
            if (r0 != 0) goto L33
            X.0CYk r1 = X.C1164060gHx.LIZJ
            java.util.Set r0 = r1.LIZIZ()
            if (r0 != 0) goto L1e
            java.util.Set<java.lang.String> r0 = X.C1164060gHx.LIZ
            if (r0 == 0) goto L32
        L1e:
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L32
            java.util.Set r0 = r1.LIZIZ()
            if (r0 != 0) goto L2c
            java.util.Set<java.lang.String> r0 = X.C1164060gHx.LIZ
        L2c:
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto L33
        L32:
            return r3
        L33:
            com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r6 = "photo_search_independent_entrance"
            r7 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.02ul> r8 = X.C782002ul.class
            X.02ul r9 = X.C1163030gGI.LIZ
            java.lang.Object r0 = r4.getValueSafely(r5, r6, r7, r8, r9)
            X.02ul r0 = (X.C782002ul) r0
            if (r0 == 0) goto L4e
            int r0 = r0.LIZIZ()
            if (r0 != 0) goto L4e
            r3 = 1
        L4e:
            r0 = r3 ^ 1
            return r0
        L51:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1163030gGI.LIZ(com.ss.android.ugc.aweme.search.model.SearchEnterParam):boolean");
    }
}
