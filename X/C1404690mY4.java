package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mY4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404690mY4 extends BaseListPresenter<C1404580mXt> {
    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        super.onSuccess();
    }

    public final void LJJJJZI(C1404580mXt c1404580mXt) {
        super.bindModel(c1404580mXt);
    }

    @Override // X.C2244551CmQ
    public final void bindModel(C0G80 c0g80) {
        super.bindModel(c0g80);
    }

    public C1404690mY4(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter
    public final boolean LJJJJLL(Object obj) {
        List<Aweme> list;
        Object next;
        C1402430mUQ c1402430mUQZk1;
        if (obj instanceof String) {
            C1404580mXt c1404580mXt = (C1404580mXt) getModel();
            if (c1404580mXt == null || obj == null || (list = c1404580mXt.f) == null) {
                return false;
            }
            Iterator<T> it = list.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Aweme) next).getAid(), obj));
            Aweme aweme = (Aweme) next;
            if (aweme == null) {
                return false;
            }
            C1402880mV9 c1402880mV9 = c1404580mXt.d;
            if (c1402880mV9 != null && (c1402430mUQZk1 = c1402880mV9.Zk1(aweme)) != null) {
                c1404580mXt.b.LJIILJJIL(c1402430mUQZk1);
            }
            return true;
        }
        if (!(obj instanceof Aweme)) {
            return false;
        }
        return super.LJJJJLL(obj);
    }
}
