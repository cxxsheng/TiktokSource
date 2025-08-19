package X;

import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1572940qvR {
    public static final /* synthetic */ int LIZ = 0;

    public static C1570200qr1 LIZ(C1572920qvP model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new C1570200qr1(model.LIZ, model.LIZIZ, model.LIZJ, model.LIZLLL, model.LJ, model.LJFF, model.LJI);
    }

    public static C1570200qr1 LIZIZ(String tag, String label, AwemeRawAd awemeRawAd, String str) {
        String creativeIdStr;
        String logExtra;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Long groupId = null;
        if (awemeRawAd != null) {
            creativeIdStr = awemeRawAd.getCreativeIdStr();
            logExtra = awemeRawAd.getLogExtra();
            groupId = awemeRawAd.getGroupId();
        } else {
            creativeIdStr = null;
            logExtra = null;
        }
        return new C1570200qr1(tag, label, creativeIdStr, logExtra, String.valueOf(groupId), null, str);
    }
}
