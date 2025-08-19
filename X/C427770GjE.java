package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427770GjE {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(BaseShortVideoContext baseShortVideoContext, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (baseShortVideoContext == null) {
            return "";
        }
        return LIZIZ(new C737900SqH(baseShortVideoContext), key);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[PHI: r1
      0x0034: PHI (r1v3 java.lang.String) = (r1v2 java.lang.String), (r1v4 java.lang.String) binds: [B:30:0x006f, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(X.InterfaceC737870SqE r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r1 = r4.hashCode()
            r0 = 502589089(0x1df4e6a1, float:6.4824727E-21)
            java.lang.String r2 = ""
            if (r1 == r0) goto L56
            r0 = 831846208(0x3194f740, float:4.335476E-9)
            if (r1 == r0) goto L3d
            r0 = 2061724374(0x7ae36ad6, float:5.9040914E35)
            if (r1 != r0) goto L6f
            java.lang.String r0 = "shoot_entrance"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L6f
            if (r3 == 0) goto L6f
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r3.getEditReportModel()
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r3.getEditReportModel()
            java.lang.String r1 = r0.getStoryShootEntrance()
        L32:
            if (r1 == 0) goto L71
        L34:
            java.lang.String r0 = "null"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto L71
            return r1
        L3d:
            java.lang.String r0 = "content_type"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L6f
            if (r3 == 0) goto L6f
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r3.getEditReportModel()
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r3.getEditReportModel()
            java.lang.String r1 = r0.getContentType()
            goto L32
        L56:
            java.lang.String r0 = "content_source"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L6f
            if (r3 == 0) goto L6f
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r3.getEditReportModel()
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r3.getEditReportModel()
            java.lang.String r1 = r0.getContentSource()
            goto L32
        L6f:
            r1 = r2
            goto L34
        L71:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C427770GjE.LIZIZ(X.0SqE, java.lang.String):java.lang.String");
    }
}
