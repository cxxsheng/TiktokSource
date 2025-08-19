package X;

import Y.AObjectS327S0100000_38;
import Y.AObjectS6S1101000_38;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.BlockStruct;
import com.ss.android.ugc.aweme.profile.model.BlockUserModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.10Xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19304610Xp extends C2244551CmQ<BlockUserModel, InterfaceC19304710Xq> implements InterfaceC19298310Ve {
    public User a;
    public final int b;
    public String c = "";
    public int d;

    @Override // X.InterfaceC19298310Ve
    public final void setPreviousPage(String str) {
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        String str;
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    str = null;
                } else {
                    str = "not_see_it";
                }
            } else {
                str = "block_it_see_me";
            }
        } else {
            str = "block_set";
        }
        privacyPermissionService.LJJIFFI(C821330W3s.LIZ(1, "awe_privacy_user_block_result", str, new AObjectS327S0100000_38(this, 13)));
        if (this.a == null) {
            return;
        }
        int blockStatus = ((BlockStruct) this.mModel.getData()).getBlockStatus();
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC19304710Xq) k).onBlockUserSuccess(this.a, blockStatus);
        }
        if (this.b == 2) {
            this.a.setUserNotSee(blockStatus);
            C556160Lkp.LIZ.LJJIFFI(this.a.m949clone());
        }
        if (this.b == 1) {
            this.a.setUserNotShow(blockStatus + 1);
            C556160Lkp.LIZ.LJJJLIIL(this.a.m949clone());
        }
        if (this.b == 3) {
            C192188100p.LIZIZ(this.a, 1, blockStatus);
            if (this.a.getUid() != null) {
                C556160Lkp.LIZ.LJJJJJL(new C845903Cc(this.a.getUid(), blockStatus));
            }
        }
        if (this.b == 4) {
            C192188100p.LIZIZ(this.a, 2, blockStatus);
            if (this.a.getUid() != null) {
                C556160Lkp.LIZ.LJJIIZ(new C845903Cc(this.a.getUid(), blockStatus));
            }
        }
        C1232420i4D c1232420i4D = new C1232420i4D(this.a.getUid(), this.b, blockStatus);
        c1232420i4D.LIZLLL = this.c;
        EventBusWrapper.post(c1232420i4D);
        this.a = null;
    }

    @Override // X.InterfaceC19298310Ve
    public final /* bridge */ /* synthetic */ void LJJIII(InterfaceC19304710Xq interfaceC19304710Xq) {
        super.LJJ(interfaceC19304710Xq);
    }

    @Override // X.InterfaceC19298310Ve
    public final void setEnterFrom(String str) {
        this.c = str;
    }

    public C19304610Xp(int i) {
        this.b = i;
        bindModel(new BlockUserModel());
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        String str;
        String errorMsg;
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        int iLJJIIZI = privacyPermissionService.LJJIIZI(exc);
        String strLJJIJ = privacyPermissionService.LJJIJ(exc);
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    str = null;
                } else {
                    str = "not_see_it";
                }
            } else {
                str = "block_it_see_me";
            }
        } else {
            str = "block_set";
        }
        privacyPermissionService.LJJIFFI(C821330W3s.LIZ(0, "awe_privacy_user_block_result", str, new AObjectS6S1101000_38(this, iLJJIIZI, strLJJIJ, 1)));
        if (this.a == null) {
            return;
        }
        if (exc instanceof ApiServerException) {
            errorMsg = ((ApiServerException) exc).getErrorMsg();
        } else {
            errorMsg = null;
        }
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC19304710Xq) k).onBlockUserFailed(this.a, errorMsg);
        }
        this.a = null;
    }

    @Override // X.InterfaceC19298310Ve
    public final boolean LJ(int i, User user) {
        this.d = i;
        if (this.a != null || !super.sendRequest(user.getUid(), user.getSecUid(), Integer.valueOf(i), Integer.valueOf(this.b))) {
            return false;
        }
        this.a = user;
        return true;
    }
}
