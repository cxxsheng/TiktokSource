package X;

import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262181DZl implements C1DZN {
    public final FireFoxAwemeListFragment a;

    @Override // X.C1DZN
    public final void B5() {
    }

    @Override // X.C1DZN
    public final Boolean P0() {
        return null;
    }

    @Override // X.C1DZN
    public final C1296850jk8 Ld() {
        return this.a.z;
    }

    @Override // X.C1DZN
    public final String getUserId() {
        return this.a.h;
    }

    @Override // X.C1DZN
    public final C2263011Db6 xj() {
        return this.a.q;
    }

    @Override // X.C1DZN
    @Deprecated(message = "see FireFoxListRvComponent")
    public final C1332540kfh LJJJJ() {
        if (this.a.OV()) {
            return null;
        }
        return this.a.y;
    }

    @Override // X.C1DZN
    public final String getTabName() {
        FireFoxAwemeListFragment fireFoxAwemeListFragment = this.a;
        if (fireFoxAwemeListFragment.OV()) {
            return fireFoxAwemeListFragment.q.LIZ;
        }
        return fireFoxAwemeListFragment.d;
    }

    @Override // X.C1DZN
    public final Boolean isMyProfile() {
        return Boolean.valueOf(this.a.g);
    }

    @Override // X.C1DZN
    public final Boolean isViewValid() {
        return Boolean.valueOf(this.a.isViewValid());
    }

    @Override // X.C1DZN
    public final RecyclerView LJIJI() {
        if (this.a.OV()) {
            InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) this.a.uV(InterfaceC2262541DaL.class);
            if (interfaceC2262541DaL != null) {
                return interfaceC2262541DaL.LJIJI();
            }
            return null;
        }
        return this.a.o;
    }

    @Override // X.C1DZN
    public final Integer LJJJ() {
        InterfaceC2262671DaY interfaceC2262671DaY = this.a.x;
        if (interfaceC2262671DaY != null) {
            return Integer.valueOf(interfaceC2262671DaY.LJJJ());
        }
        return null;
    }

    @Override // X.C1DZN
    public final C2261671DXm getAwemeAdapter() {
        if (this.a.OV()) {
            InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) this.a.uV(InterfaceC2262541DaL.class);
            if (interfaceC2262541DaL != null) {
                return interfaceC2262541DaL.getAdapter();
            }
            return null;
        }
        return this.a.f11881t;
    }

    @Override // X.C1DZN
    public final C19347610fv getViewModel() {
        MyPandaFragment myPandaFragmentLIZ = C19287610Rb.LIZ(this.a);
        if (myPandaFragmentLIZ != null && myPandaFragmentLIZ.getActivity() != null && !myPandaFragmentLIZ.isDetached()) {
            return (C19347610fv) ViewModelProviders.of(myPandaFragmentLIZ).get(C19347610fv.class);
        }
        if (C712250Rq0.LIZJ(this.a.getActivity())) {
            return (C19347610fv) ViewModelProviders.of(this.a.getActivity()).get(C19347610fv.class);
        }
        return null;
    }

    public C2262181DZl(FireFoxAwemeListFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }
}
