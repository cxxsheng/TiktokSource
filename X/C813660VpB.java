package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0VpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813660VpB<R> {
    public final C813670VpC<R> LIZ = new C813670VpC<>();

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C813660VpB(kotlin.Pair<java.lang.String, ? extends kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, ? extends R>>... r11) {
        /*
            r10 = this;
            r10.<init>()
            X.0VpC r0 = new X.0VpC
            r0.<init>()
            r10.LIZ = r0
            int r7 = r11.length
            r6 = 0
        Lc:
            if (r6 >= r7) goto L76
            r0 = r11[r6]
            java.lang.Object r5 = r0.getFirst()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r0.getSecond()
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            X.0VpC<R> r9 = r10.LIZ
            r3 = 0
        L1f:
            int r0 = r5.length()
            if (r3 >= r0) goto L71
            char r0 = r5.charAt(r3)
            char r8 = java.lang.Character.toLowerCase(r0)
            r2 = 128(0x80, float:1.794E-43)
            if (r8 >= r2) goto L60
            X.0VpC<R>[] r0 = r9.LIZ
            r0 = r0[r8]
        L35:
            if (r0 != 0) goto L42
        L37:
            X.0VpC r0 = new X.0VpC
            r0.<init>()
            if (r8 >= r2) goto L46
            X.0VpC<R>[] r1 = r9.LIZ
            r1[r8] = r0
        L42:
            r9 = r0
            int r3 = r3 + 1
            goto L1f
        L46:
            java.util.Map<java.lang.Character, X.0VpC<R>> r1 = r9.LIZIZ
            if (r1 != 0) goto L51
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r9.LIZIZ = r1
        L51:
            java.util.Map<java.lang.Character, X.0VpC<R>> r2 = r9.LIZIZ
            if (r2 != 0) goto L58
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L58:
            java.lang.Character r1 = java.lang.Character.valueOf(r8)
            r2.put(r1, r0)
            goto L42
        L60:
            java.util.Map<java.lang.Character, X.0VpC<R>> r1 = r9.LIZIZ
            if (r1 == 0) goto L37
            java.lang.Character r0 = java.lang.Character.valueOf(r8)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.0VpC r0 = (X.C813670VpC) r0
            goto L35
        L71:
            r9.LIZJ = r4
            int r6 = r6 + 1
            goto Lc
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C813660VpB.<init>(kotlin.Pair[]):void");
    }

    public final void LIZ(String str, String str2) {
        C813670VpC<R> c813670VpC = this.LIZ;
        for (int i = 0; i < str.length(); i++) {
            char lowerCase = Character.toLowerCase(str.charAt(i));
            if (lowerCase < 128) {
                c813670VpC = c813670VpC.LIZ[lowerCase];
            } else {
                Map<Character, C813670VpC<R>> map = c813670VpC.LIZIZ;
                if (map != null) {
                    c813670VpC = (C813670VpC) ((LinkedHashMap) map).get(Character.valueOf(lowerCase));
                } else {
                    return;
                }
            }
            if (c813670VpC == null) {
                return;
            }
        }
        Function2<? super String, ? super String, ? extends R> function2 = c813670VpC.LIZJ;
        if (function2 != null) {
            function2.invoke(str, str2);
        }
    }
}
