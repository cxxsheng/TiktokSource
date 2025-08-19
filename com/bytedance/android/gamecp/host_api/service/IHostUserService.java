package com.bytedance.android.gamecp.host_api.service;

import X.AnonymousClass1264;
import X.C19726111zs;
import X.InterfaceC19642211mL;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.gamecp.host_api.business.auth.IOpenAuthListener;
import com.bytedance.android.gamecp.host_api.model.user.User;
import com.bytedance.android.gamecp.host_api.user.UserChangedCallback;

/* loaded from: classes35.dex */
public interface IHostUserService extends IBaseHostService {
    void LJJLIIIIJ(FragmentActivity fragmentActivity, C19726111zs c19726111zs, String str);

    void LJJLJ(int i, String str);

    void LLIIII(FragmentActivity fragmentActivity, IOpenAuthListener.OpenData openData, AnonymousClass1264 anonymousClass1264);

    String getCurUserId();

    User getCurrentUser();

    String getProtectedName(String str, String str2);

    int getUidContactPermissionState();

    boolean isLogin();

    void registerCurrentUserUpdateListener(UserChangedCallback userChangedCallback);

    InterfaceC19642211mL user();

    boolean userNameIsProtected();
}
