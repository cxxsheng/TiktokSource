package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.SearchOutflowAppInfoStyle;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YUO, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YUO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(AwemeRawAd awemeRawAd, String str, int i) {
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, "otherclick", null);
        c19818112ZcLJ.LIZLLL("download_compliance", "refer");
        c19818112ZcLJ.LIZJ(str, "click_type");
        if (i >= 0) {
            c19818112ZcLJ.LIZJ(Integer.valueOf(i), "order");
        }
        c19818112ZcLJ.LJIIIZ();
    }

    public static void LIZJ(SpannableStringBuilder builder, PkgInfos pkgInfos, String prefixString, String endString) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(pkgInfos, "pkgInfos");
        Intrinsics.checkNotNullParameter(prefixString, "prefixString");
        Intrinsics.checkNotNullParameter(endString, "endString");
        String developerName = pkgInfos.getDeveloperName();
        if (developerName != null) {
            builder.append((CharSequence) prefixString);
            builder.append((CharSequence) developerName);
            builder.append((CharSequence) endString);
        }
    }

    public static void LJFF(SpannableStringBuilder builder, PkgInfos pkgInfos, String prefixString, String endString) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(pkgInfos, "pkgInfos");
        Intrinsics.checkNotNullParameter(prefixString, "prefixString");
        Intrinsics.checkNotNullParameter(endString, "endString");
        String versionName = pkgInfos.getVersionName();
        if (versionName != null) {
            builder.append((CharSequence) prefixString);
            builder.append((CharSequence) versionName);
            builder.append((CharSequence) endString);
        }
    }

    public static SpannableStringBuilder LIZ(Context context, int i, AwemeRawAd awemeRawAd, PkgInfos pkgInfos, boolean z, int i2) throws Resources.NotFoundException {
        int i3;
        String string;
        String string2;
        String appName;
        String string3;
        SearchOutflowAppInfoStyle searchOutflowAppInfoStyle;
        if ((i2 & 16) != 0) {
            z = true;
        }
        boolean zAreEqual = false;
        if ((i2 & 32) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgInfos, "pkgInfos");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (awemeRawAd != null && (searchOutflowAppInfoStyle = awemeRawAd.getSearchOutflowAppInfoStyle()) != null) {
            zAreEqual = Intrinsics.areEqual(searchOutflowAppInfoStyle.getShowAppName(), Boolean.TRUE);
        }
        if (zAreEqual && (appName = pkgInfos.getAppName()) != null) {
            Resources resources = context.getResources();
            if (resources != null) {
                string3 = resources.getString(R.string.__res_0x7f1125ff);
            } else {
                string3 = null;
            }
            spannableStringBuilder.append((CharSequence) string3);
            spannableStringBuilder.append((CharSequence) appName);
            spannableStringBuilder.append((CharSequence) " | ");
        }
        Resources resources2 = context.getResources();
        String str = "";
        if (resources2 == null || (string = resources2.getString(R.string.__res_0x7f11246e)) == null) {
            string = "";
        }
        LIZJ(spannableStringBuilder, pkgInfos, string, " | ");
        Resources resources3 = context.getResources();
        if (resources3 != null && (string2 = resources3.getString(R.string.__res_0x7f11b68f)) != null) {
            str = string2;
        }
        LJFF(spannableStringBuilder, pkgInfos, str, " | ");
        if (z) {
            LIZLLL(spannableStringBuilder, context, awemeRawAd, pkgInfos, i, i3, false, false);
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.text.SpannableStringBuilder r14, final android.content.Context r15, final com.ss.android.ugc.aweme.feed.model.AwemeRawAd r16, final com.ss.android.ugc.aweme.feed.model.PkgInfos r17, final int r18, final int r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YUO.LIZLLL(android.text.SpannableStringBuilder, android.content.Context, com.ss.android.ugc.aweme.feed.model.AwemeRawAd, com.ss.android.ugc.aweme.feed.model.PkgInfos, int, int, boolean, boolean):void");
    }
}
