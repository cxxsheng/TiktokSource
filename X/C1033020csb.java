package X;

import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0csb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033020csb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(AwemeRawAd awemeRawAd, String label, String str) {
        Intrinsics.checkNotNullParameter(label, "label");
        AdLogService.LJI().onAdEventWithRefer("interstitial_ad", label, awemeRawAd, str).LJIIIZ();
    }
}
