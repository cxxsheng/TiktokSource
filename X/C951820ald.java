package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ald, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951820ald {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0029 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.C146D r4, boolean r5) {
        /*
            r3 = 0
            r2 = 1
            if (r5 == 0) goto Lf
            if (r4 == 0) goto L23
            com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum r0 = com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum.AdPhotoHardAdControlCenter
            com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent r0 = r4.LJI(r0)
            if (r0 == 0) goto Lf
            return r2
        Lf:
            if (r4 == 0) goto L23
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r4.getAweme()
            if (r3 == 0) goto L23
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r3)
            if (r0 == 0) goto L23
            int r1 = r0.pricingType
            r0 = 2
            if (r1 != r0) goto L23
        L22:
            return r2
        L23:
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJ(r3)
            if (r0 != 0) goto L22
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C951820ald.LIZ(X.146D, boolean):boolean");
    }

    public static boolean LIZIZ(int i, C146D c146d, boolean z) {
        Fragment fragment;
        C951760alX value;
        String aid;
        C1673830tYA<C951760alX> c1673830tYA;
        if (i == 0 || LIZ(c146d, z) || c146d == null || (fragment = c146d.getFragment()) == null) {
            return false;
        }
        C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragment, 6);
        String str = null;
        if (c1673740tY1LIZ != null && (c1673830tYA = c1673740tY1LIZ.v) != null) {
            value = c1673830tYA.getValue();
        } else {
            value = null;
        }
        Aweme aweme = c146d.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (value != null) {
            str = value.LIZ;
        }
        if (!Intrinsics.areEqual(aid, str) || value == null || !value.LIZIZ) {
            return false;
        }
        return true;
    }
}
