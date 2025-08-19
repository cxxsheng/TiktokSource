package com.aweme.im.platform.host.business.infrastructure;

import X.C08CP;
import X.C1326150kVO;
import X.C1724850usS;
import X.C1851240yAJ;
import X.C1851260yAL;
import X.C1862160yRv;
import X.C19316810ax;
import X.C19339210eZ;
import X.C556160Lkp;
import X.InterfaceC1723110upe;
import X.InterfaceC1844670xzi;
import X.InterfaceC1851250yAK;
import Y.AObjectS173S0100000_36;
import Y.AObjectS175S0100000_38;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.sdk.abtest.ReversePullConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository$updateIMUserUserNotSee$1$1;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.model.BlockResponse;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.BlockUserResponse;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS10S1001000_4;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes33.dex */
public final class AwemeUserAbilityImpl implements InterfaceC1851250yAK {
    public static final AwemeUserAbilityImpl LIZ = new AwemeUserAbilityImpl();

    @Override // X.InterfaceC1851250yAK
    public final void LJIIIIZZ() {
        Observer<User> listener = new Observer() { // from class: X.099Z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                User user = (User) obj;
                String uid = user.getUid();
                String secUid = user.getSecUid();
                int i = user.userNotSee;
                IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                IMContactAdaptDataLayer.LIZ.getClass();
                if (!IMContactAdaptDataLayer.LJIIJ()) {
                    String strLIZ = C0FQE.LIZ();
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = uid;
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                    c0ff8.LIZ.LIZIZ = secUid;
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "IMUserRepository-updateIMUserUserNotSee";
                    IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS10S1001000_4(i, strLIZ, 2));
                    return;
                }
                String strLIZ2 = C0FQE.LIZ();
                if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                    IMUserRepository.LIZ.getClass();
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(IMUserRepository.LJJIIJ(false)), null, null, new IMUserRepository$updateIMUserUserNotSee$1$1(uid, secUid, i, strLIZ2, null), 3, null);
                }
                C0FF8 c0ff82 = new C0FF8();
                c0ff82.LIZ.LIZ = uid;
                c0ff82.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                c0ff82.LIZ.LIZIZ = secUid;
                UserRequestParam userRequestParam2 = c0ff82.LIZ;
                userRequestParam2.LJ = "IMUserRepository-updateIMUserUserNotSee";
                IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS10S1001000_4(i, strLIZ2, 1));
            }
        };
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LJJIJLIJ(listener);
    }

    @Override // X.InterfaceC1851250yAK
    public final void LJIIL() {
        Observer<FollowStatus> listener = new Observer() { // from class: X.0vdj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FollowStatus followStatus = (FollowStatus) obj;
                if (C1754140vdh.LJ && followStatus.isFollowSuccess() && followStatus.getFollowStatus() == 2) {
                    C1754140vdh.LIZLLL(null, C1754140vdh.LIZ, CollectionsKt__CollectionsJVMKt.listOf(followStatus.getSecUserId()));
                    if (((C1754170vdk) ReversePullConfigSettings.LIZIZ.getValue()).LIZIZ()) {
                        C1754050vdY.LJ().LIZ.storeLong("key_reverse_pull_time", 0L);
                    }
                }
            }
        };
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LJJIII(listener);
    }

    @Override // X.InterfaceC1851250yAK
    public final void LIZ(Observer<User> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LIZ(listener);
    }

    @Override // X.InterfaceC1851250yAK
    public final void LIZIZ(Observer<FollowStatus> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LIZIZ(listener);
    }

    @Override // X.InterfaceC1851250yAK
    public final String LIZJ(InterfaceC1844670xzi user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return UserNameUtils.LIZLLL(user);
    }

    @Override // X.InterfaceC1851250yAK
    public final void LIZLLL(InterfaceC1723110upe listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LJIILLIIL(new C19316810ax(listener));
    }

    @Override // X.InterfaceC1851250yAK
    public final void LJIIJ(C1851240yAJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LJI(new C1862160yRv(listener));
    }

    @Override // X.InterfaceC1851250yAK
    public final String LJIILL(InterfaceC1844670xzi user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return UserNameUtils.LIZIZ(user, "");
    }

    @Override // X.InterfaceC1851250yAK
    public final void LJ(LifecycleOwner lifecycleOwner, Observer<C1851260yAL> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LJIJI(C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 15)), new AObjectS173S0100000_36(listener, 0));
    }

    @Override // X.InterfaceC1851250yAK
    public final void LJI(LifecycleOwner lifecycleOwner, Observer<C1724850usS> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LJJIIJ(C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 14)), new AObjectS175S0100000_38(listener, 1));
    }

    @Override // X.InterfaceC1851250yAK
    public final void LJIIIZ(LifecycleOwner lifecycleOwner, Observer<FollowStatus> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 11)), listener);
    }

    @Override // X.InterfaceC1851250yAK
    public final void LJIIJJI(LifecycleOwner lifecycleOwner, Observer<User> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LJJIZ(C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 13)), listener);
    }

    @Override // X.InterfaceC1851250yAK
    public final void LJIILIIL(LifecycleOwner lifecycleOwner, InterfaceC1723110upe listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LJFF(C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 12)), new C19316810ax(listener));
    }

    @Override // X.InterfaceC1851250yAK
    public final void LJIILJJIL(LifecycleOwner lifecycleOwner, C1851240yAJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C556160Lkp.LIZ.LJIJI(C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 16)), new C1862160yRv(listener));
    }

    @Override // X.InterfaceC1851250yAK
    public final void LJII(Bundle bundle, List list, int i) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1326150kVO.LIZIZ(bundle, list, i);
    }

    @Override // X.InterfaceC1851250yAK
    public final BlockResponse LJFF(int i, int i2, String uid, String str, String str2) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(uid, "uid");
        IUserService iUserService = C556160Lkp.LIZ;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str2 != null) {
            str4 = str2;
        }
        BlockUserResponse blockUserResponseLJIILIIL = iUserService.LJIILIIL(new C19339210eZ(uid, str3, i, i2, str4, ""));
        BlockResponse blockResponse = new BlockResponse();
        blockResponse.status_code = blockUserResponseLJIILIIL.status_code;
        blockResponse.status_msg = blockUserResponseLJIILIIL.status_msg;
        blockResponse.extra = blockUserResponseLJIILIIL.extra;
        blockResponse.prompts = blockUserResponseLJIILIIL.prompts;
        blockResponse.message = blockUserResponseLJIILIIL.message;
        blockResponse.error_code = blockUserResponseLJIILIIL.error_code;
        blockResponse.setBlockStaus(blockUserResponseLJIILIIL.getBlockStatus());
        return blockResponse;
    }
}
