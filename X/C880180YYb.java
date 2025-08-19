package X;

import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0YYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880180YYb {
    public static final Map<Integer, C880190YYc> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(6, new C880190YYc(R.drawable.__res_0x7f0831c6, R.drawable.__res_0x7f0831c7, R.drawable.__res_0x7f0831c8, R.drawable.__res_0x7f0831c9)), TuplesKt.to(4, new C880190YYc(R.drawable.__res_0x7f0831ca, R.drawable.__res_0x7f0831cb, R.drawable.__res_0x7f0831cc, R.drawable.__res_0x7f0831cd)), TuplesKt.to(5, new C880190YYc(R.drawable.__res_0x7f0831d2, R.drawable.__res_0x7f0831d3, R.drawable.__res_0x7f0831d4, R.drawable.__res_0x7f0831d5)), TuplesKt.to(3, new C880190YYc(R.drawable.__res_0x7f0831d6, R.drawable.__res_0x7f0831d7, R.drawable.__res_0x7f0831d8, R.drawable.__res_0x7f0831d9)), TuplesKt.to(2, new C880190YYc(R.drawable.__res_0x7f0831db, R.drawable.__res_0x7f0831db, R.drawable.__res_0x7f0831db, R.drawable.__res_0x7f0831db)), TuplesKt.to(1, new C880190YYc(R.drawable.__res_0x7f0831de, R.drawable.__res_0x7f0831de, R.drawable.__res_0x7f0831de, R.drawable.__res_0x7f0831de)), TuplesKt.to(7, new C880190YYc(R.drawable.__res_0x7f0831ce, R.drawable.__res_0x7f0831cf, R.drawable.__res_0x7f0831d0, R.drawable.__res_0x7f0831d1)));

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(com.ss.android.ugc.aweme.utils.UserVerify r6, boolean r7, boolean r8, boolean r9) {
        /*
            r5 = 0
            if (r6 == 0) goto L4c
            com.ss.android.ugc.aweme.profile.model.UserCertInfo r0 = r6.getUserCertInfo()
            if (r0 == 0) goto L4c
            java.lang.Integer r4 = r0.getLabelStyle()
            if (r4 == 0) goto L4d
            int r0 = r4.intValue()
            if (r0 != 0) goto L4d
            com.ss.android.ugc.aweme.profile.model.UserCertInfo r0 = r6.getUserCertInfo()
            java.lang.String r0 = r0.getLabelText()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Lca
            r0 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L28:
            java.util.Map<java.lang.Integer, X.0YYc> r0 = X.C880180YYb.LIZ
            java.lang.Object r0 = r0.get(r1)
            X.0YYc r0 = (X.C880190YYc) r0
            if (r0 == 0) goto L40
            if (r7 == 0) goto L49
            if (r8 == 0) goto L41
            int r0 = r0.LIZJ
        L38:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r5 = kotlin.TuplesKt.to(r0, r1)
        L40:
            return r5
        L41:
            if (r9 == 0) goto L46
            int r0 = r0.LIZLLL
            goto L38
        L46:
            int r0 = r0.LIZIZ
            goto L38
        L49:
            int r0 = r0.LIZ
            goto L38
        L4c:
            r4 = r5
        L4d:
            r3 = 4
            if (r4 == 0) goto L5c
            int r1 = r4.intValue()
            r0 = 1
            if (r1 != r0) goto L5c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            goto L28
        L5c:
            r2 = 5
            if (r4 == 0) goto L6b
            int r1 = r4.intValue()
            r0 = 2
            if (r1 != r0) goto L6b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            goto L28
        L6b:
            if (r6 == 0) goto L89
            com.ss.android.ugc.aweme.profile.model.UserCertInfo r0 = r6.getUserCertInfo()
            if (r0 == 0) goto L84
            java.lang.Integer r0 = r0.getLabelStyle()
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.profile.model.UserCertInfo r0 = r6.getUserCertInfo()
            java.lang.Integer r1 = r0.getLabelStyle()
            goto L28
        L82:
            if (r6 == 0) goto L89
        L84:
            java.lang.String r0 = r6.getEnterpriseVerifyReason()
            goto L8a
        L89:
            r0 = r5
        L8a:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L95
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            goto L28
        L95:
            if (r6 == 0) goto La6
            java.lang.String r0 = r6.getCustomVerify()
        L9b:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto La8
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            goto L28
        La6:
            r0 = r5
            goto L9b
        La8:
            if (r6 == 0) goto Lba
            java.lang.String r0 = r6.getWeiboVerify()
        Lae:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Lbc
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            goto L28
        Lba:
            r0 = r5
            goto Lae
        Lbc:
            if (r6 == 0) goto Lca
            com.ss.android.ugc.aweme.profile.model.UserCertInfo r0 = r6.getUserCertInfo()
            if (r0 == 0) goto Lca
            java.lang.Integer r1 = r0.getLabelStyle()
            goto L28
        Lca:
            r1 = r5
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C880180YYb.LIZ(com.ss.android.ugc.aweme.utils.UserVerify, boolean, boolean, boolean):kotlin.Pair");
    }
}
