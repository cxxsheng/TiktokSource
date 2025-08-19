package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;

/* renamed from: X.0rmU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605830rmU {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(IBaseUser iBaseUser, boolean z) {
        String properNickName;
        if (iBaseUser != null) {
            if (((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).isAudienceLinkEngineOn()) {
                properNickName = iBaseUser.getSafeNicName();
                if (TextUtils.isEmpty(properNickName)) {
                    properNickName = iBaseUser.getProperNickName(z);
                }
            } else {
                properNickName = iBaseUser.getProperNickName(z);
            }
            if (properNickName != null) {
                return properNickName;
            }
        }
        return "";
    }
}
