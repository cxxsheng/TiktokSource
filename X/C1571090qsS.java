package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* renamed from: X.0qsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571090qsS {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ = "button_lynx";
    public Aweme LIZIZ;
    public String LIZJ;

    public final C1570200qr1 LIZ(int i, String str, String str2, String str3, Long l) {
        String creativeIdStr;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        Long groupId;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Aweme aweme = this.LIZIZ;
        String string = null;
        if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        Aweme aweme2 = this.LIZIZ;
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        Aweme aweme3 = this.LIZIZ;
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (groupId = awemeRawAdLIZIZ.getGroupId()) != null) {
            string = groupId.toString();
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", str, creativeIdStr, logExtra, string, null, this.LIZ));
        c1570200qr1LIZ.LJII = Integer.valueOf(i);
        c1570200qr1LIZ.LJIIIZ = str2;
        c1570200qr1LIZ.LJI = this.LIZJ;
        if (l != null) {
            c1570200qr1LIZ.LJIIJ = l;
        }
        if (str3 != null) {
            c1570200qr1LIZ.LIZ(str3, "load_url");
        }
        return c1570200qr1LIZ;
    }
}
