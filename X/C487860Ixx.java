package X;

import android.os.Bundle;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;

/* renamed from: X.0Ixx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487860Ixx {
    public static Bundle LIZ(BdpUserInfo bdpUserInfo) {
        Bundle bundle = new Bundle();
        if (bdpUserInfo != null) {
            bundle.putString("avatarUrl", bdpUserInfo.avatarUrl);
            bundle.putString("nickName", bdpUserInfo.nickName);
            bundle.putString("gender", bdpUserInfo.gender);
            bundle.putString("language", bdpUserInfo.language);
            bundle.putString("country", bdpUserInfo.country);
            bundle.putBoolean("isLogin", bdpUserInfo.isLogin);
            bundle.putString("userId", bdpUserInfo.userId);
            bundle.putString("sec_uid", bdpUserInfo.secUID);
            bundle.putString("sessionId", bdpUserInfo.sessionId);
        }
        return bundle;
    }
}
