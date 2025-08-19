package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.commercialize.feed.preload.PreloadData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0qQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553830qQc {
    public static C1554520qRj LIZ(Aweme aweme, AwemeRawAd awemeRawAd, String tag, String adExtraData) {
        Boolean boolValueOf;
        String appName;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJ(aweme);
        c1554270qRK.LJIL(tag);
        c1554270qRK.LJIJJLI("playable");
        c1554270qRK.LIZ(adExtraData);
        c1554270qRK.LJI(C0G0D.LJII(awemeRawAd.getCreativeId()));
        c1554270qRK.LJIILIIL(C0G0D.LJII(awemeRawAd.getGroupId()));
        c1554270qRK.LJIILL(awemeRawAd.getLogExtra());
        c1554270qRK.LIZIZ(awemeRawAd.getType());
        c1554270qRK.LIZ.LIZ.LJFF = awemeRawAd.getSystemOrigin();
        c1554270qRK.LJIJ(awemeRawAd.getOpenUrl());
        c1554270qRK.LJIILLIIL(awemeRawAd.getMicroAppUrl());
        boolean z = false;
        c1554270qRK.LIZ.LIZIZ.LJIIJ = 0;
        String webUrl = awemeRawAd.getWebUrl();
        if (webUrl != null && webUrl.length() > 0) {
            c1554270qRK.LJJIFFI(awemeRawAd.getWebUrl());
            c1554270qRK.LIZ.LIZIZ.LJIIJ = 1;
        }
        c1554270qRK.LJJI(awemeRawAd.getWebTitle());
        c1554270qRK.LIZ.LIZIZ.LJFF = awemeRawAd.isReportEnable();
        c1554270qRK.LIZJ(1);
        c1554270qRK.LIZ.LIZIZ.LJII = true;
        c1554270qRK.LJJ(awemeRawAd.getUseOrdinaryWeb());
        PreloadData preloadData = awemeRawAd.getPreloadData();
        if (preloadData != null) {
            c1554270qRK.LIZ.LIZIZ.LJIIIIZZ = preloadData;
        }
        c1554270qRK.LIZ.LIZIZ.LJIIIZ = awemeRawAd.getPreloadWeb();
        c1554270qRK.LIZ.LIZIZ.LJIIJJI = awemeRawAd.getWebType();
        if (!awemeRawAd.isUseDefaultColor()) {
            c1554270qRK.LJFF(-1);
        }
        c1554270qRK.LIZ.LJFF.LIZLLL = awemeRawAd.isDisableDownloadDialog();
        c1554270qRK.LJIIJ(awemeRawAd.getDownloadUrl());
        c1554270qRK.LJIJI(awemeRawAd.getPackageName());
        c1554270qRK.LIZ.LJFF.LJ = true;
        c1554270qRK.LJIJJ(awemeRawAd.getQuickAppUrl());
        String appName2 = awemeRawAd.getAppName();
        String strReplace$default = null;
        if (appName2 != null) {
            if (appName2.length() == 0) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            appName = awemeRawAd.getWebTitle();
        } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            appName = awemeRawAd.getAppName();
        } else {
            appName = "";
        }
        c1554270qRK.LIZLLL(appName);
        c1554270qRK.LJIIIIZZ(awemeRawAd.getDownloadMode());
        c1554270qRK.LJIILJJIL(awemeRawAd.getLinkMode());
        c1554270qRK.LIZ.LJFF.LJIIIZ = awemeRawAd.isSupportMultiple();
        c1554270qRK.LJIIL(awemeRawAd.getWebUrl());
        c1554270qRK.LJIIJJI(awemeRawAd.getWebTitle());
        String openUrl = awemeRawAd.getOpenUrl();
        if (C193I.LJ(openUrl)) {
            Uri.Builder builderBuildUpon = Uri.parse(InterfaceC1553840qQd.LIZ).buildUpon();
            if (openUrl != null) {
                String string = builderBuildUpon.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                strReplace$default = StringsKt__StringsJVMKt.replace$default(openUrl, "__back_url__", string, false, 4, (Object) null);
            }
            openUrl = strReplace$default;
        }
        c1554270qRK.LJIIIZ(openUrl);
        return c1554270qRK.LIZ;
    }
}
