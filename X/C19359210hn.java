package X;

import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feedback.service.RuntimeBehaviorServiceImpl;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import org.json.JSONObject;

/* renamed from: X.10hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19359210hn extends C821400W3z<C0G80<FollowStatus>, InterfaceC19359610hr> implements InterfaceC19319110bK {
    public int b = -1;
    public final CompositeDisposable c = new CompositeDisposable();
    public int d = -1;
    public int e = -1;
    public String f;

    @Override // X.InterfaceC19319110bK
    public final String getUserId() {
        return this.f;
    }

    @Override // X.C2244551CmQ
    public final void unBindView() {
        super.unBindView();
        this.c.dispose();
    }

    public C19359210hn() {
        bindModel(new C19359710hs(this));
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        FollowStatus followStatus;
        T t2 = this.mModel;
        if (t2 != 0 && (followStatus = (FollowStatus) t2.getData()) != null) {
            K k = this.mView;
            if (k != 0) {
                ((InterfaceC19359610hr) k).onFollowSuccess(followStatus);
            }
            EventBusWrapper.post(followStatus);
            User user = new User();
            user.setUid(followStatus.getUserId());
            user.setSecUid(followStatus.getSecUserId());
            user.setFollowStatus(followStatus.getFollowStatus());
            user.setFollowerStatus(followStatus.getFollowerStatus());
            IMProxy.get().getContactService().LJJJLL(IMProxy.get().getContactService().convert(user));
            C2396831IlS.LIZIZ.LJFF().LIZJ(followStatus);
        }
    }

    @Override // X.C821400W3z, X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        return super.sendRequest(objArr);
    }

    @Override // X.InterfaceC19319110bK
    public boolean LJIIZILJ(C19358710hi c19358710hi) {
        if (c19358710hi == null || !super.sendRequest(c19358710hi)) {
            return false;
        }
        return true;
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        if (this.mView != 0) {
            if (C819590Vyk.LIZJ(exc) != null) {
                int i = this.b;
                if (i == 1) {
                    RuntimeBehaviorServiceImpl.LIZ().event("follow_user", String.valueOf(C819590Vyk.LIZJ(exc).getErrorCode()));
                } else if (i == 0) {
                    RuntimeBehaviorServiceImpl.LIZ().event("unfollow_user", String.valueOf(C819590Vyk.LIZJ(exc).getErrorCode()));
                }
            }
            boolean z = exc.getCause() instanceof CronetIOException;
            Exception exc2 = exc;
            if (z) {
                if (((CronetIOException) exc.getCause()).getCronetInternalErrorCode() != -199 && ((CronetIOException) exc.getCause()).getStatusCode() != 504) {
                    ApiServerException apiServerException = new ApiServerException(-1012);
                    apiServerException.setErrorMsg("服务器打瞌睡了，请稍后再试～");
                    exc2 = apiServerException;
                } else {
                    ApiServerException apiServerException2 = new ApiServerException(-1011);
                    apiServerException2.setErrorMsg("请检查网络后重试");
                    exc2 = apiServerException2;
                }
            }
            ((InterfaceC19359610hr) this.mView).onFollowFail(exc2);
        }
        String str = this.f;
        FollowStatus followStatus = new FollowStatus();
        followStatus.setUserId(str);
        int i2 = this.d;
        if (i2 != -1) {
            followStatus.setFollowStatus(i2);
        } else {
            int i3 = this.b;
            if (i3 == 0) {
                if (this.e == 1) {
                    followStatus.setFollowStatus(2);
                } else {
                    followStatus.setFollowStatus(1);
                }
            } else if (i3 == 1) {
                followStatus.setFollowStatus(0);
            } else {
                followStatus.setFollowStatus(0);
            }
        }
        followStatus.setFollowSuccess(false);
        followStatus.setLastFollowStatus(followStatus.getFollowStatus());
        EventBusWrapper.post(followStatus);
        C556160Lkp.LIZ.LJJII(followStatus);
    }

    @Override // X.InterfaceC19319110bK
    public void LJJJJIZL(JSONObject jSONObject, AnonymousClass1105 anonymousClass1105) {
        AnonymousClass1103.LIZ(jSONObject, anonymousClass1105, this);
    }
}
