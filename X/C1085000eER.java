package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* renamed from: X.0eER, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085000eER {
    public final Aweme LIZ;
    public final Bundle LIZIZ;
    public final SharePackage LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1085000eER(com.ss.android.ugc.aweme.feed.model.Aweme r8, android.os.Bundle r9, com.ss.android.ugc.aweme.sharer.ui.SharePackage r10, java.lang.String r11) {
        /*
            r7 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "awemePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "channelKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r7.<init>()
            java.lang.String r2 = ""
            r7.LIZLLL = r2
            r7.LJ = r2
            r7.LJFF = r2
            r7.LJI = r2
            r7.LIZ = r8
            r7.LIZIZ = r9
            r7.LIZJ = r10
            android.os.Bundle r1 = r10.getExtras()
            if (r1 == 0) goto L35
            java.lang.String r0 = "scene"
            java.lang.String r0 = r1.getString(r0)
            if (r0 != 0) goto L36
        L35:
            r0 = r2
        L36:
            r7.LIZLLL = r0
            java.lang.String r0 = "enter_method"
            java.lang.String r1 = r9.getString(r0, r2)
            java.lang.String r0 = "click_share_button"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r3 = "normal_share"
            if (r0 == 0) goto Lc4
            r0 = r3
        L49:
            r7.LJI = r0
            android.os.Bundle r1 = r10.getExtras()
            if (r1 == 0) goto L59
            java.lang.String r0 = "specific_platform"
            java.lang.String r0 = r1.getString(r0)
            if (r0 != 0) goto L5a
        L59:
            r0 = r11
        L5a:
            r7.LJFF = r0
            r0 = 3
            boolean r6 = com.ss.android.ugc.aweme.share.utils.ShareHelper.LIZIZ(r0, r11)
            r0 = 5
            boolean r5 = com.ss.android.ugc.aweme.share.utils.ShareHelper.LIZIZ(r0, r11)
            r0 = 11
            boolean r4 = com.ss.android.ugc.aweme.share.utils.ShareHelper.LIZIZ(r0, r11)
            r0 = 7
            boolean r0 = com.ss.android.ugc.aweme.share.utils.ShareHelper.LIZIZ(r0, r11)
            r2 = 1
            if (r0 != 0) goto Lc2
            r0 = 6
            boolean r0 = com.ss.android.ugc.aweme.share.utils.ShareHelper.LIZIZ(r0, r11)
            if (r0 != 0) goto Lc2
            r0 = 8
            boolean r0 = com.ss.android.ugc.aweme.share.utils.ShareHelper.LIZIZ(r0, r11)
            if (r0 != 0) goto Lc2
            r1 = 0
        L84:
            boolean r0 = r8.isForwardAweme()
            if (r0 == 0) goto Lc0
            boolean r0 = com.ss.android.ugc.aweme.share.utils.ShareHelper.LJFF(r11)
            if (r0 == 0) goto Lc0
        L90:
            if (r1 != 0) goto Lbd
            if (r2 != 0) goto Lbd
            boolean r0 = X.C16EO.LJJJJJL(r8)
            if (r0 != 0) goto La8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            boolean r0 = r8.isReviewed()
            if (r0 != 0) goto La8
            java.lang.String r3 = "link_unreviewed"
        La5:
            r7.LJ = r3
            return
        La8:
            if (r6 == 0) goto Lad
            java.lang.String r3 = "download_then_share"
            goto La5
        Lad:
            if (r5 == 0) goto Lb2
            java.lang.String r3 = "token"
            goto La5
        Lb2:
            if (r4 == 0) goto Lb7
            java.lang.String r3 = "change_app_id"
            goto La5
        Lb7:
            java.lang.String r0 = "weixin_moments"
            android.text.TextUtils.equals(r11, r0)
            goto La5
        Lbd:
            java.lang.String r3 = "shaped_qr_code"
            goto La5
        Lc0:
            r2 = 0
            goto L90
        Lc2:
            r1 = 1
            goto L84
        Lc4:
            java.lang.String r0 = "long_press"
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1085000eER.<init>(com.ss.android.ugc.aweme.feed.model.Aweme, android.os.Bundle, com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.lang.String):void");
    }
}
