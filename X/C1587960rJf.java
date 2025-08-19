package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.0rJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587960rJf {
    public static String LIZIZ(IBaseUser iBaseUser) {
        String nickName;
        if (iBaseUser == null || (nickName = iBaseUser.getNickName()) == null) {
            return "";
        }
        return nickName;
    }

    public static String LIZ(IBaseUser iBaseUser, boolean z) {
        String properNickName;
        if (iBaseUser != null) {
            IMiddlewareBaseInteractService iMiddlewareBaseInteractService = (IMiddlewareBaseInteractService) ServiceManager.getService(IMiddlewareBaseInteractService.class);
            if (iMiddlewareBaseInteractService != null && iMiddlewareBaseInteractService.isAudienceLinkEngineOn()) {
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
