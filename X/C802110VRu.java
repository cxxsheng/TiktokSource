package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C802110VRu extends AbstractC794140Uyn {
    @Override // X.AbstractC794050Uye
    /* renamed from: LJII */
    public void LJFF(C0V19<C0VFW> c0v19) {
        HashMap map = new HashMap();
        map.put("event", "on send code success");
        C802100VRt c802100VRt = C802100VRt.LIZ;
        String string = map.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c802100VRt.LIZIZ(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    @Override // X.AbstractC794050Uye
    /* renamed from: LJI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZLLL(X.C0V19<X.C0VFW> r7, int r8) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L47
            int r0 = r7.error
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L9:
            java.lang.String r4 = ""
            if (r0 != 0) goto L3d
            r2 = r4
            if (r7 == 0) goto L12
        L10:
            java.lang.String r5 = r7.errorMsg
        L12:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r1 = "event"
            java.lang.String r0 = "on send code error"
            r3.put(r1, r0)
            if (r2 != 0) goto L21
            r2 = r4
        L21:
            java.lang.String r0 = "errorCode"
            r3.put(r0, r2)
            if (r5 == 0) goto L29
            r4 = r5
        L29:
            java.lang.String r0 = "errorMsg"
            r3.put(r0, r4)
            X.0VRt r2 = X.C802100VRt.LIZ
            java.lang.String r1 = r3.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.LIZIZ(r1)
            return
        L3d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            int r0 = r7.error
            java.lang.String r2 = java.lang.String.valueOf(r0)
            goto L10
        L47:
            r0 = r5
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C802110VRu.LIZLLL(X.0V19, int):void");
    }
}
