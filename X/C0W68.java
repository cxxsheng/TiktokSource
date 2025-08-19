package X;

import Y.ACallableS0S1101000_9;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* renamed from: X.0W68, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W68 extends C2244551CmQ<C0G80<BaseResponse>, C0W6B> {
    public C0W68() {
        bindModel(new C0G80<BaseResponse>() { // from class: X.0FwM
            @Override // X.C0G80
            public final boolean checkParams(Object... objArr) {
                if (objArr.length != 2 && objArr.length != 3 && objArr.length != 4) {
                    return false;
                }
                return true;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... objArr) {
                if (!super.sendRequest(objArr)) {
                    return false;
                }
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS0S1101000_9((String) objArr[0], objArr, ((Integer) objArr[1]).intValue(), 1), 0);
                return true;
            }
        });
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        K k;
        T t2 = this.mModel;
        if (t2 != 0 && t2.getData() != null && (k = this.mView) != 0) {
            ((C0W6B) k).onChangeSuccess();
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        K k = this.mView;
        if (k != 0) {
            ((C0W6B) k).onChangeFailed();
        }
    }
}
