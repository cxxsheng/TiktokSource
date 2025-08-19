package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08vU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2315308vU extends LandscapeFragmentBasePresenter {
    public void LLLIL() {
        throw null;
    }

    public void LLLILZ() {
        throw null;
    }

    public final boolean LLLIILIL() {
        C2302508tQ value = LLJZIJLIL().v1.getValue();
        if (value == null || value.LIZ != 1) {
            return false;
        }
        Boolean value2 = LLJZIJLIL().L.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value2, bool)) {
            return false;
        }
        Integer value3 = LLJZIJLIL().M.getValue();
        if (value3 != null && value3.intValue() == 5) {
            return false;
        }
        Integer value4 = LLJZIJLIL().v2.getValue();
        if ((value4 == null || value4.intValue() != 6) && !Intrinsics.areEqual(LLJZIJLIL().p2.getValue(), bool) && !Intrinsics.areEqual(LLJZIJLIL().i.getValue(), bool) && !Intrinsics.areEqual(LLJZIJLIL().P1.getValue(), bool)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2315308vU(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        if (z) {
            if (LLLIILIL()) {
                LLLILZ();
            } else {
                LLLIL();
            }
        }
    }
}
