package com.bytedance.android.ad.sdk.api.user;

import X.InterfaceC2252441Cz9;
import android.content.Context;
import com.bytedance.android.ad.sdk.model.UserInfo;

/* loaded from: classes35.dex */
public interface IAdUserDepend {
    String getCurrentTelecomCarrier();

    UserInfo getCurrentUserInfo();

    boolean hasLogin();

    void login(Context context, InterfaceC2252441Cz9 interfaceC2252441Cz9);

    void logout(Context context);
}
