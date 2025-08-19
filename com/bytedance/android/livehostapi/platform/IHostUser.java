package com.bytedance.android.livehostapi.platform;

import X.C0VUA;
import X.C1485540oeT;
import X.C1585380rFV;
import X.C407690Frw;
import X.InterfaceC1485560oeV;
import X.InterfaceC1485590oeY;
import X.InterfaceC1585530rFk;
import X.InterfaceC20609615dz;
import X.InterfaceC20609715e0;
import X.InterfaceC20609815e1;
import X.InterfaceC20610315e6;
import X.InterfaceC2322331Foa;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;

/* loaded from: classes25.dex */
public interface IHostUser extends IMiddlewareHostUser, IHostUserForSaas {
    public static final int MESSAGE_NICKNAME_DUPLICATE = 20014;
    public static final int MESSAGE_NICKNAME_DUPLICATE_2 = 20041;

    InterfaceC1485560oeV createIContactActiveViewHolder(Fragment fragment, ImageView imageView);

    void fetchActiveStatusList(Fragment fragment, List<C1585380rFV> list);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostUser
    /* synthetic */ Disposable fetchMentionActiveStatusListBySecUids(Fragment fragment, List<String> list);

    void followRecommendUser(C1585380rFV c1585380rFV);

    String getBindPhoneNumber();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostUser
    /* bridge */ /* synthetic */ IBaseUser getCurUser();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostUser
    IUser getCurUser();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostUser
    /* synthetic */ String getCurUserId();

    String getSessionKey();

    void getTransferToken(String str, C0VUA<String> c0vua);

    int getUidContactPermissionState();

    boolean hasLivePermission();

    /* bridge */ /* synthetic */ C1485540oeT hostUserDetail();

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostUser
    /* bridge */ /* synthetic */ long hostUserId();

    boolean interceptOperation(String str);

    boolean isLogin();

    void loadRecentContact(int i, InterfaceC20610315e6 interfaceC20610315e6);

    void loadRecentContactWithActiveStatus(Context context, int i, InterfaceC20610315e6 interfaceC20610315e6);

    Observable<List<C1585380rFV>> loadRecommendUserList(int i);

    void loadSharePanelUserList(int i, InterfaceC20610315e6 interfaceC20610315e6);

    void logRecommendUserShow(C1585380rFV c1585380rFV);

    void login(FragmentActivity fragmentActivity, InterfaceC20609615dz interfaceC20609615dz, String str, String str2, int i, String str3, String str4, String str5);

    void login(FragmentActivity fragmentActivity, InterfaceC20609615dz interfaceC20609615dz, String str, String str2, int i, String str3, String str4, String str5, String str6, Bundle bundle);

    void markAsOutOfDate(boolean z);

    void observeAndUpdateActiveStatus(Fragment fragment, ImageView imageView, C1585380rFV c1585380rFV, InterfaceC1585530rFk interfaceC1585530rFk);

    @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostUser
    /* synthetic */ void observeAndUpdateActiveStatusBySecUid(Fragment fragment, ImageView imageView, String str, InterfaceC20609815e1 interfaceC20609815e1);

    void onFollowStatusChanged(int i, long j);

    void registerCurrentUserUpdateListener(InterfaceC20609715e0 interfaceC20609715e0);

    void registerFollowStatusListener(InterfaceC1485590oeY interfaceC1485590oeY);

    void requestLivePermission(InterfaceC2322331Foa interfaceC2322331Foa);

    Observable<C407690Frw> searchUserList(long j, String str, int i, int i2, int i3, int i4, String str2);

    void setRoomAttrsAdminFlag(int i);

    void unRegisterCurrentUserUpdateListener(InterfaceC20609715e0 interfaceC20609715e0);

    void unRegisterFollowStatusListener(InterfaceC1485590oeY interfaceC1485590oeY);

    void updateUser(IUser iUser);
}
