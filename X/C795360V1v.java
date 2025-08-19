package X;

import android.net.Uri;
import android.text.TextUtils;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795360V1v {
    public static boolean LIZIZ(boolean z) {
        boolean z2;
        int i = C0V6R.LIZ;
        boolean zContains = C0VLO.LIZ.contains(Integer.valueOf(i));
        if (i != 2001 && i != 2063 && i != 2138 && i != 1011 && i != 1342) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z && !zContains && z2) {
            return false;
        }
        return true;
    }

    public static Map LIZ(ThirdPartyAuthInfo authInfo, int i, String ticket, boolean z) {
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(authInfo.d)) {
            map.put("uid", Uri.encode(authInfo.d));
        }
        if (i != -1) {
            map.put("verify_type", Uri.encode(String.valueOf(i)));
        }
        if (!TextUtils.isEmpty(ticket)) {
            map.put("verified_ticket", Uri.encode(ticket));
        }
        if (z) {
            C800460VLl.LJ().LJIILIIL();
            map.put("multi_login", Uri.encode(ProfileManager.VERSION));
        }
        if (!TextUtils.isEmpty(authInfo.j)) {
            map.put("profile_key", Uri.encode(authInfo.j));
        }
        return map;
    }
}
