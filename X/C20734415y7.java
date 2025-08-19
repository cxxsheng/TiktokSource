package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20734415y7 extends AbstractC20734715yA {
    public final String LJIIIZ;
    public final ImageUrlStruct LJIIJ;
    public final Handler LJIIJJI;

    @Override // X.AbstractC20734715yA
    public final UrlModel LJ() {
        return null;
    }

    @Override // X.AbstractC20734715yA
    public final ImageUrlStruct LIZJ() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC20734715yA
    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    @Override // X.AbstractC20734715yA
    public final boolean LIZ() {
        return this.LJII.LIZIZ(this);
    }

    @Override // X.AbstractC20734715yA
    public final void LJFF(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LJIIJJI.post(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C20734415y7(X.C20726215wn r6, com.ss.ugc.aweme.ImageUrlStruct r7, com.ss.android.ugc.bytex.async.stack.TransmitHandler r8, X.C20733515xy r9) {
        /*
            r5 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "handler"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r5.<init>()
            java.lang.String r0 = ""
            r5.LJIIIZ = r0
            X.15yN r0 = new X.15yN
            r0.<init>(r5)
            java.lang.String r1 = "<set-?>"
            r5.LJIIIIZZ = r0
            r5.LJIIJJI = r8
            X.15y6 r0 = X.C20734315y6.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r5.LJII = r0
            int r0 = r6.LIZJ
            if (r0 <= 0) goto L2e
            r5.LIZIZ = r0
        L2e:
            r2 = 0
            r5.LJ = r2
            boolean r0 = X.C019B.LIZ()
            java.lang.String r1 = "get(...)"
            r4 = 0
            if (r0 == 0) goto L4c
            boolean r0 = r6.LJFF
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r3 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r3.selfWaterMarkSettingExperimentIsEnabled()
            if (r0 == 0) goto L72
            boolean r0 = r3.isWaterMarkChecked(r4)
            if (r0 == 0) goto L72
        L4c:
            if (r7 == 0) goto L6d
            java.util.List<java.lang.String> r0 = r7.downloadUrlList
            if (r0 == 0) goto L6d
            java.util.List<java.lang.String> r0 = r7.downloadUrlList
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 <= 0) goto L6d
            java.util.List<java.lang.String> r0 = r7.downloadUrlList
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.get(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            r5.LJIIIZ = r0
        L6d:
            r5.LJIIJ = r7
            r5.LJFF = r9
            return
        L72:
            if (r7 == 0) goto L6d
            java.util.List<java.lang.String> r0 = r7.urlList
            if (r0 == 0) goto L6d
            java.util.List<java.lang.String> r0 = r7.urlList
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 <= 0) goto L6d
            java.util.List<java.lang.String> r0 = r7.urlList
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.get(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            r5.LJIIIZ = r0
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20734415y7.<init>(X.15wn, com.ss.ugc.aweme.ImageUrlStruct, com.ss.android.ugc.bytex.async.stack.TransmitHandler, X.15xy):void");
    }
}
