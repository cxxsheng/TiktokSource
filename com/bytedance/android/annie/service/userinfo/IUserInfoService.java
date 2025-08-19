package com.bytedance.android.annie.service.userinfo;

import X.C1421850mzk;
import X.C1421900mzp;
import X.InterfaceC646602Xl;
import android.app.Activity;

/* loaded from: classes25.dex */
public interface IUserInfoService extends InterfaceC646602Xl {

    public interface ILoginStatusCallback {
        void onFail();

        void onSuccess();
    }

    public interface ILogoutStatusCallback {
        void onFail(String str);

        void onSuccess();
    }

    void LJJIIZI(Activity activity, C1421850mzk c1421850mzk, LoginParamsExt loginParamsExt);

    void LJJLIIIJLLLLLLLZ(Activity activity, C1421850mzk c1421850mzk);

    void LJJZZIII(Activity activity, C1421900mzp c1421900mzp);

    void getUserId();

    void hasLogin();

    public static final class LoginParamsExt {
        public boolean keepOpen = true;

        public final boolean getKeepOpen() {
            return this.keepOpen;
        }

        public final void setKeepOpen(boolean z) {
            this.keepOpen = z;
        }
    }

    public static final class UserModelExt {
        public String shortID;

        public final String getShortID() {
            return this.shortID;
        }

        public final void setShortID(String str) {
            this.shortID = str;
        }
    }
}
