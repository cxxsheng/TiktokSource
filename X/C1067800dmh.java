package X;

import com.ss.android.ugc.aweme.commerce.service.models.AdLogExtra;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;

/* renamed from: X.0dmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067800dmh {
    public static final /* synthetic */ int LIZ = 0;

    public static AdLogExtra LIZ(AwemeRawAd awemeRawAd) {
        String string;
        String string2 = null;
        if (awemeRawAd == null) {
            return null;
        }
        AdLogExtra adLogExtra = new AdLogExtra();
        Long creativeId = awemeRawAd.getCreativeId();
        if (creativeId != null) {
            string2 = creativeId.toString();
        }
        String str = "";
        if (string2 == null) {
            string2 = "";
        }
        adLogExtra.setCreativeId(string2);
        String logExtra = awemeRawAd.getLogExtra();
        if (logExtra == null) {
            logExtra = "";
        }
        adLogExtra.setLogExtra(logExtra);
        adLogExtra.setAdExtraData("");
        Long groupId = awemeRawAd.getGroupId();
        if (groupId != null && (string = groupId.toString()) != null) {
            str = string;
        }
        adLogExtra.setGroupId(str);
        return adLogExtra;
    }
}
