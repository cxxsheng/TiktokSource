package X;

import Y.ACallableS425S0100000_38;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.10hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19359110hm extends C821400W3z<C0G80<FollowStatus>, InterfaceC19359610hr> {
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public String e;

    public C19359110hm() {
        bindModel(new C0G80<FollowStatus>() { // from class: X.10hl
            @Override // X.C0G80
            public final boolean checkParams(Object... objArr) {
                Object obj;
                if (objArr != null && objArr.length == 1 && (obj = objArr[0]) != null && (obj instanceof C19358710hi)) {
                    this.a.getClass();
                    return true;
                }
                CrashlyticsWrapper.catchException(new IllegalArgumentException("Illegal arguments for follow request"));
                return false;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... objArr) {
                if (!super.sendRequest(objArr)) {
                    return false;
                }
                C19358710hi c19358710hi = (C19358710hi) objArr[0];
                C19359110hm c19359110hm = this.a;
                c19359110hm.e = c19358710hi.LIZ;
                c19359110hm.b = c19358710hi.LJIIJJI;
                C556160Lkp.LIZ.LJJJJJ();
                C19342310f4 c19342310f4LIZ = BasicUserService.LIZ.LIZ(c19358710hi.LIZ);
                if (c19342310f4LIZ != null) {
                    C19342210f3<Integer> c19342210f3 = c19342310f4LIZ.LJIIIIZZ;
                    if (c19342210f3.LIZIZ) {
                        this.a.c = c19342210f3.LIZ.intValue();
                    }
                }
                this.a.d = c19358710hi.LJIJJ;
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS425S0100000_38(c19358710hi, 0), 0);
                return true;
            }
        });
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        FollowStatus followStatus;
        T t2 = this.mModel;
        if (t2 != 0 && (followStatus = (FollowStatus) t2.getData()) != null) {
            followStatus.setUserId(this.e);
            K k = this.mView;
            if (k != 0) {
                ((InterfaceC19359610hr) k).onFollowSuccess(followStatus);
                EventBusWrapper.post(followStatus);
                C556160Lkp.LIZ.LJJII(followStatus);
            }
            User user = new User();
            user.setUid(followStatus.getUserId());
            user.setSecUid(followStatus.getSecUserId());
            user.setFollowStatus(followStatus.getFollowStatus());
            IMUser iMUserConvert = IMProxy.get().getContactService().convert(user);
            if (iMUserConvert != null) {
                IMProxy.get().getContactService().LJJJLL(iMUserConvert);
            }
        }
    }

    @Override // X.C821400W3z, X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        return super.sendRequest(objArr);
    }

    public final boolean LJIIZILJ(C19358710hi c19358710hi) {
        if (super.sendRequest(c19358710hi)) {
            return true;
        }
        return false;
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC19359610hr) k).onFollowFail(exc);
            String str = this.e;
            FollowStatus followStatus = new FollowStatus();
            followStatus.setUserId(str);
            int i = this.c;
            if (i != -1) {
                followStatus.setFollowStatus(i);
            }
            int i2 = this.d;
            if (i2 != -1) {
                followStatus.setFollowReqStatus(i2);
            }
            followStatus.setFollowSuccess(false);
            followStatus.setFollowerStatus(this.b);
            EventBusWrapper.post(followStatus);
            C556160Lkp.LIZ.LJJII(followStatus);
        }
    }
}
