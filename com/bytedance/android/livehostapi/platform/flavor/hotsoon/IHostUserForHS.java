package com.bytedance.android.livehostapi.platform.flavor.hotsoon;

import X.InterfaceC1485590oeY;
import X.InterfaceC20609615dz;
import X.InterfaceC20609715e0;
import X.InterfaceC20609915e2;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IUser;

/* loaded from: classes13.dex */
public interface IHostUserForHS extends IService {
    String getBindPhoneNumber();

    IUser getCurUser();

    long getCurUserId();

    boolean interceptOperation(String str);

    boolean isLogin();

    void login(FragmentActivity fragmentActivity, InterfaceC20609615dz interfaceC20609615dz, String str, String str2, int i, String str3, String str4, String str5);

    void markAsOutOfDate(boolean z);

    void onFollowStatusChanged(int i, long j);

    void registerCurrentUserUpdateListener(InterfaceC20609715e0 interfaceC20609715e0);

    void registerFollowStatusListener(InterfaceC1485590oeY interfaceC1485590oeY);

    void setRoomAttrsAdminFlag(int i);

    void unFollowWithConfirm(Activity activity, int i, long j, InterfaceC20609915e2 interfaceC20609915e2);

    void unRegisterCurrentUserUpdateListener(InterfaceC20609715e0 interfaceC20609715e0);

    void unRegisterFollowStatusListener(InterfaceC1485590oeY interfaceC1485590oeY);
}
