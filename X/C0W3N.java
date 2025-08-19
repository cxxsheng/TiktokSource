package X;

import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;

/* renamed from: X.0W3N, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W3N extends C821400W3z<AbstractC1074370dxI, C0W3M> {
    public final boolean LJJJJL() {
        T t2 = this.mModel;
        if (t2 != 0 && (t2 instanceof C1074380dxJ)) {
            return true;
        }
        return false;
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        Pair<String, Integer> pair;
        T t2 = this.mModel;
        if (t2 == 0) {
            pair = null;
        } else {
            pair = (Pair) t2.getData();
            if (pair != null) {
                AwemeService.LJIJI().LIZJ(pair.second.intValue(), pair.first);
            }
        }
        K k = this.mView;
        if (k != 0) {
            ((C0W3M) k).onItemDiggSuccess(pair);
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        K k = this.mView;
        if (k != 0) {
            ((C0W3M) k).onItemDiggFailed(exc);
        }
    }
}
