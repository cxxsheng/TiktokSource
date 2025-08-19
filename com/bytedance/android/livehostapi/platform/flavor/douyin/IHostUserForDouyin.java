package com.bytedance.android.livehostapi.platform.flavor.douyin;

import X.C1585380rFV;
import X.C407690Frw;
import X.InterfaceC1485590oeY;
import X.InterfaceC20609615dz;
import X.InterfaceC20609715e0;
import X.InterfaceC20609915e2;
import X.InterfaceC20610315e6;
import X.InterfaceC2322331Foa;
import android.app.Activity;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IUser;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes13.dex */
public interface IHostUserForDouyin extends IService {
    public static final int MESSAGE_NICKNAME_DUPLICATE = 20014;
    public static final int MESSAGE_NICKNAME_DUPLICATE_2 = 20041;

    void fetchActiveStatusList(Fragment fragment, List<C1585380rFV> list);

    String getBindPhoneNumber();

    IUser getCurUser();

    long getCurUserId();

    int getUidContactPermissionState();

    boolean hasLivePermission();

    boolean isLogin();

    void loadRecentContact(int i, InterfaceC20610315e6 interfaceC20610315e6);

    void login(FragmentActivity fragmentActivity, InterfaceC20609615dz interfaceC20609615dz, String str, String str2, int i, String str3, String str4, String str5);

    void observeAndUpdateActiveStatus(Fragment fragment, ImageView imageView, C1585380rFV c1585380rFV);

    void onFollowStatusChanged(int i, long j);

    void registerCurrentUserUpdateListener(InterfaceC20609715e0 interfaceC20609715e0);

    void registerFollowStatusListener(InterfaceC1485590oeY interfaceC1485590oeY);

    void requestLivePermission(InterfaceC2322331Foa interfaceC2322331Foa);

    Observable<C407690Frw> searchUserList(long j, String str, int i, int i2, int i3, int i4, String str2);

    void unFollowWithConfirm(Activity activity, int i, long j, InterfaceC20609915e2 interfaceC20609915e2);

    void unRegisterCurrentUserUpdateListener(InterfaceC20609715e0 interfaceC20609715e0);

    void unRegisterFollowStatusListener(InterfaceC1485590oeY interfaceC1485590oeY);
}
