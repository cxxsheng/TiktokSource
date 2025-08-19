package X;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Da3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262361Da3 implements C1DZD {
    public final PostTabFragment2 a;

    @Override // X.C1DZD
    public final void B5() {
        this.a.u.LJ = false;
    }

    @Override // X.C1DZD
    public final Aweme G4() {
        return this.a.u.LJII;
    }

    @Override // X.C1DZD
    public final boolean II0() {
        return this.a.c;
    }

    @Override // X.C1DZD
    public final InterfaceC2262711Dac IM0() {
        return this.a.KV();
    }

    @Override // X.C1DZD
    public final int LJJJ() {
        this.a.getClass();
        return 0;
    }

    @Override // X.C1DZD
    public final C1296850jk8 Ld() {
        return this.a.G;
    }

    @Override // X.C1DZD
    public final ProfileViewModel Mh() {
        return this.a.y;
    }

    @Override // X.C1DZD
    public final InterfaceC2262811Dam QK0() {
        return this.a.v;
    }

    @Override // X.C1DZD
    public final C2262931Day TK0() {
        return this.a.r;
    }

    @Override // X.C1DZD
    public final AbsPostAwemeModel Va1() {
        return this.a.H;
    }

    @Override // X.C1DZD
    public final String getEnterFrom() {
        return this.a.u.LJIIZILJ;
    }

    @Override // X.C1DZD
    public final String getSecUserId() {
        return this.a.s.LIZJ;
    }

    @Override // X.C1DZD
    public final String getTabName() {
        return this.a.d;
    }

    @Override // X.C1DZD
    public final User getUser() {
        return this.a.s.LIZ;
    }

    @Override // X.C1DZD
    public final String getUserId() {
        return this.a.s.LIZIZ;
    }

    @Override // X.C1DZD
    public final LiveData<LifecycleOwner> getViewLifecycleOwnerLiveData() {
        return this.a.getViewLifecycleOwnerLiveData();
    }

    @Override // X.C1DZD
    public final C565660M0j gw() {
        return this.a.qq();
    }

    @Override // X.C1DZD
    public final String hc() {
        return this.a.u.LJFF;
    }

    @Override // X.C1DZD
    public final InterfaceC19288210Rh iZ0() {
        return this.a.w;
    }

    @Override // X.C1DZD
    public final void kc1() {
        this.a.c = false;
    }

    @Override // X.C1DZD
    public final AbsPostAwemeModel oT() {
        return this.a.v.a;
    }

    @Override // X.C1DZD
    public final Boolean tT() {
        return this.a.s.LIZLLL;
    }

    @Override // X.C1DZD
    public final RecyclerView LJIJI() {
        InterfaceC2262771Dai interfaceC2262771DaiLIZ = LIZ();
        if (interfaceC2262771DaiLIZ != null) {
            return interfaceC2262771DaiLIZ.getRecyclerView();
        }
        return null;
    }

    @Override // X.C1DZD
    public final C10UV LLLI() {
        return this.a.r.LIZJ.LIZ;
    }

    @Override // X.C1DZD
    public final Boolean Le1() {
        return Boolean.valueOf(this.a.s.LJ);
    }

    @Override // X.C1DZD
    public final Boolean P0() {
        return Boolean.valueOf(this.a.u.LJ);
    }

    @Override // X.C1DZD
    public final Boolean cK() {
        return Boolean.valueOf(this.a.s.LJI);
    }

    @Override // X.C1DZD
    public final PostAwemeAdapter getAwemeAdapter() {
        InterfaceC2262771Dai interfaceC2262771DaiLIZ = LIZ();
        if (interfaceC2262771DaiLIZ != null) {
            return interfaceC2262771DaiLIZ.getAwemeAdapter();
        }
        return null;
    }

    @Override // X.C1DZD
    public final Integer getFollowStatus() {
        return Integer.valueOf(this.a.u.LJI);
    }

    @Override // X.C1DZD
    public final String getPreviousPage() {
        String str = this.a.e;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C1DZD
    public final DmtStatusView getStatusView() {
        InterfaceC2262771Dai interfaceC2262771DaiLIZ = LIZ();
        if (interfaceC2262771DaiLIZ != null) {
            return interfaceC2262771DaiLIZ.getStatusView();
        }
        return null;
    }

    @Override // X.C1DZD
    public final Boolean isMyProfile() {
        return Boolean.valueOf(this.a.g);
    }

    @Override // X.C1DZD
    public final Boolean isViewValid() {
        return Boolean.valueOf(this.a.isViewValid());
    }

    @Override // X.C1DZD
    public final ViewGroup o3() {
        InterfaceC2262771Dai interfaceC2262771DaiLIZ = LIZ();
        if (interfaceC2262771DaiLIZ != null) {
            return interfaceC2262771DaiLIZ.o3();
        }
        return null;
    }

    @Override // X.C1DZD
    public final Integer tA() {
        return Integer.valueOf(this.a.u.LJIJI);
    }

    @Override // X.C1DZD
    public final InterfaceC2262901Dav yb() {
        InterfaceC2262771Dai interfaceC2262771DaiLIZ = LIZ();
        if (interfaceC2262771DaiLIZ != null) {
            return interfaceC2262771DaiLIZ.yb();
        }
        return null;
    }

    @Override // X.C1DZD
    public final C10NH z8() {
        InterfaceC2262771Dai interfaceC2262771DaiLIZ = LIZ();
        if (interfaceC2262771DaiLIZ != null) {
            return interfaceC2262771DaiLIZ.z8();
        }
        return null;
    }

    public final InterfaceC2262771Dai LIZ() {
        InterfaceC2262521DaJ interfaceC2262521DaJ = (InterfaceC2262521DaJ) this.a.uV(InterfaceC2262521DaJ.class);
        if (interfaceC2262521DaJ != null) {
            return interfaceC2262521DaJ.a60();
        }
        return null;
    }

    @Override // X.C1DZD
    public final C1332540kfh LJJJJ() {
        InterfaceC2262851Daq interfaceC2262851Daq = (InterfaceC2262851Daq) this.a.uV(InterfaceC2262851Daq.class);
        if (interfaceC2262851Daq != null) {
            return interfaceC2262851Daq.LJJJJ();
        }
        return null;
    }

    @Override // X.C1DZD
    @Deprecated(message = "实验中；新方法用[IPostTabLocateAwemeAbility-getPostTabLocateAwemePresenter()]")
    public final PostLocateAwemePresenter ce1() {
        if (SM0(true)) {
            return null;
        }
        PostTabFragment2 postTabFragment2 = this.a;
        if (!(postTabFragment2 instanceof C2262301DZx) || postTabFragment2 == null) {
            return null;
        }
        return postTabFragment2.ce1();
    }

    @Override // X.C1DZD
    @Deprecated(message = "实验中；新方法用[IPostTabLocateAwemeAbility-getPostTabLocateAwemePresenter()]")
    public final PostLocateAwemePresenter v00() {
        if (SM0(true)) {
            return this.a.ce1();
        }
        return this.a.ce1();
    }

    @Override // X.C1DZD
    public final ViewGroup rd() {
        if (SM0(false)) {
            InterfaceC2263331Dbc interfaceC2263331Dbc = (InterfaceC2263331Dbc) this.a.uV(InterfaceC2263331Dbc.class);
            if (interfaceC2263331Dbc == null) {
                return null;
            }
            return interfaceC2263331Dbc.OS0();
        }
        InterfaceC2262771Dai interfaceC2262771DaiLIZ = LIZ();
        if (interfaceC2262771DaiLIZ == null) {
            return null;
        }
        return interfaceC2262771DaiLIZ.rd();
    }

    @Override // X.C1DZD
    public final boolean SM0(boolean z) {
        return this.a.SM0(z);
    }

    public C2262361Da3(PostTabFragment2 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // X.C1DZD
    public final void setTabName(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.a.d = tabName;
    }

    @Override // X.C1DZD
    public final void m4(boolean z) {
        InterfaceC2262851Daq interfaceC2262851Daq = (InterfaceC2262851Daq) this.a.uV(InterfaceC2262851Daq.class);
        if (interfaceC2262851Daq != null) {
            interfaceC2262851Daq.m4(false);
        }
    }
}
