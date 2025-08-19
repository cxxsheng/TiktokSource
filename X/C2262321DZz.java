package X;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.experiment.WeakNetUISwitchABNew;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1DZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262321DZz implements InterfaceC2262711Dac {
    public final PostTabFragment2 a;
    public final C2262501DaH b;

    @Override // X.InterfaceC2262781Daj
    public final void onDelete(C083W c083w) {
    }

    public final C2262381Da5 LIZIZ() {
        return this.a.r.LIZLLL;
    }

    public final AbsPostAwemeModel LIZLLL() {
        return this.a.v.a;
    }

    public final C2262741Daf LJFF() {
        return this.a.r.LIZIZ;
    }

    public final boolean LJII() {
        return this.a.isViewValid();
    }

    public final InterfaceC2262521DaJ LJ() {
        return (InterfaceC2262521DaJ) LIZ(InterfaceC2262521DaJ.class);
    }

    @Override // X.InterfaceC2262781Daj
    public final void LLIFFJFJJ() {
        InterfaceC2262851Daq interfaceC2262851Daq = (InterfaceC2262851Daq) LIZ(InterfaceC2262851Daq.class);
        if (interfaceC2262851Daq != null) {
            interfaceC2262851Daq.mo0(false);
        }
    }

    @Override // X.InterfaceC2262711Dac
    public final C10UV LLLI() {
        return this.a.r.LIZJ.LIZ;
    }

    @Override // X.InterfaceC2262711Dac
    public final void g2() {
        InterfaceC2263351Dbe interfaceC2263351Dbe = (InterfaceC2263351Dbe) LIZ(InterfaceC2263351Dbe.class);
        if (interfaceC2263351Dbe != null) {
            interfaceC2263351Dbe.g2();
        }
    }

    @Override // X.InterfaceC2262711Dac
    public final void qf() {
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.qf();
        }
    }

    @Override // X.InterfaceC2262711Dac
    public final void If() {
        if (LJI(false)) {
            InterfaceC2262891Dau interfaceC2262891Dau = (InterfaceC2262891Dau) LIZ(InterfaceC2262891Dau.class);
            if (interfaceC2262891Dau != null) {
                interfaceC2262891Dau.If();
                return;
            }
            return;
        }
        LIZJ().LJJI();
    }

    public final PostLocateAwemePresenter LIZJ() {
        if (LJI(true)) {
            return this.a.ce1();
        }
        return this.a.ce1();
    }

    public final boolean LJIIJ() {
        InterfaceC2263171DbM interfaceC2263171DbM;
        if (!LJII() || (interfaceC2263171DbM = (InterfaceC2263171DbM) LIZ(InterfaceC2263171DbM.class)) == null) {
            return false;
        }
        return interfaceC2263171DbM.tryRefreshList();
    }

    @Override // X.InterfaceC2262711Dac
    public final C2261961DYp R5() {
        InterfaceC2262771Dai interfaceC2262771DaiA60;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null && (interfaceC2262771DaiA60 = interfaceC2262521DaJLJ.a60()) != null) {
            return interfaceC2262771DaiA60.R5();
        }
        return null;
    }

    @Override // X.InterfaceC2262711Dac
    public final void Xh() {
        InterfaceC19501011Bd interfaceC19501011Bd;
        if (this.a.g && (interfaceC19501011Bd = (InterfaceC19501011Bd) LIZ(InterfaceC19501011Bd.class)) != null) {
            interfaceC19501011Bd.Xh();
        }
    }

    @Override // X.InterfaceC2262711Dac
    public final boolean Yh() {
        InterfaceC2262771Dai interfaceC2262771DaiA60;
        RecyclerView recyclerView;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null && (interfaceC2262771DaiA60 = interfaceC2262521DaJLJ.a60()) != null && (recyclerView = interfaceC2262771DaiA60.getRecyclerView()) != null && !recyclerView.canScrollVertically(-1)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2262711Dac
    public final PostAwemeAdapter getAwemeAdapter() {
        InterfaceC2262771Dai interfaceC2262771DaiA60;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null && (interfaceC2262771DaiA60 = interfaceC2262521DaJLJ.a60()) != null) {
            return interfaceC2262771DaiA60.getAwemeAdapter();
        }
        return null;
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreLoading() {
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.showLoadMoreLoading();
        }
        if (LJI(false)) {
            C14F5.LJFF(0, 4, this.b.LIZ.g);
        }
    }

    @Override // X.InterfaceC2262711Dac
    @Deprecated(message = "see PostTabListRVComponent-swapAdapter")
    public final void t1() {
        InterfaceC2262521DaJ interfaceC2262521DaJLJ;
        if (!LJI(true) && (interfaceC2262521DaJLJ = LJ()) != null) {
            interfaceC2262521DaJLJ.t1();
        }
    }

    @Override // X.InterfaceC2262711Dac
    public final void Ko() {
        InterfaceC2263171DbM interfaceC2263171DbM;
        if (LIZLLL() != null) {
            AbsPostAwemeModel absPostAwemeModelLIZLLL = LIZLLL();
            Intrinsics.checkNotNull(absPostAwemeModelLIZLLL);
            if (((PostAwemeModel) absPostAwemeModelLIZLLL).k != null && (interfaceC2263171DbM = (InterfaceC2263171DbM) LIZ(InterfaceC2263171DbM.class)) != null) {
                Intrinsics.checkNotNull(LIZLLL());
                interfaceC2263171DbM.Kl(!((PostAwemeModel) r0).k.isHasMore());
            }
        }
    }

    public final void LJIIIIZZ() {
        if (this.a.g) {
            InterfaceC2263551Dby interfaceC2263551Dby = (InterfaceC2263551Dby) LIZ(InterfaceC2263551Dby.class);
            if (interfaceC2263551Dby != null) {
                interfaceC2263551Dby.hh();
                return;
            }
            return;
        }
        if (LJI(false)) {
            InterfaceC2262891Dau interfaceC2262891Dau = (InterfaceC2262891Dau) LIZ(InterfaceC2262891Dau.class);
            if (interfaceC2262891Dau == null) {
                return;
            }
            interfaceC2262891Dau.hh();
            return;
        }
        LIZJ().getClass();
    }

    @Override // X.InterfaceC2262711Dac
    @Deprecated(message = "see PostTabListRVComponent-onLayoutManagerCompleted")
    public final void LLJILJILJ() {
        if (LJI(true)) {
            return;
        }
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.LLJILJILJ();
        }
        if (this.a.g) {
            C1DZX c1dzx = (C1DZX) LIZ(C1DZX.class);
            if (c1dzx != null) {
                c1dzx.Vj1();
            }
            C1DZX c1dzx2 = (C1DZX) LIZ(C1DZX.class);
            if (c1dzx2 != null) {
                c1dzx2.Ui1();
            }
        }
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoading() {
        InterfaceC2263591Dc2 interfaceC2263591Dc2;
        if (WeakNetUISwitchABNew.LIZ() && (interfaceC2263591Dc2 = (InterfaceC2263591Dc2) LIZ(InterfaceC2263591Dc2.class)) != null) {
            interfaceC2263591Dc2.uF0();
        }
        if (!LJII()) {
            return;
        }
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.onShowLoading();
        }
        if (LJI(false)) {
            C2262501DaH c2262501DaH = this.b;
            c2262501DaH.LIZ.getClass();
            C14F5.LJFF(0, 1, c2262501DaH.LIZ.g);
        }
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadEmpty() {
        if (LJI(false)) {
            C2262501DaH c2262501DaH = this.b;
            c2262501DaH.getClass();
            if (C330901Aa.LIZ) {
                c2262501DaH.LIZJ(0, c2262501DaH.LIZ.g, false);
            }
        }
        PandaLog.LIZLLL("PostTabFragment2TAG", "showLoadEmpty() start");
        if (!LJII()) {
            return;
        }
        InterfaceC2263131DbI interfaceC2263131DbI = (InterfaceC2263131DbI) LIZ(InterfaceC2263131DbI.class);
        if (interfaceC2263131DbI != null) {
            interfaceC2263131DbI.BK0(new ArrayList());
        }
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.showLoadEmpty();
        }
    }

    public final <T extends IAbility> T LIZ(Class<? extends T> cls) {
        return (T) this.a.uV(cls);
    }

    public final boolean LJI(boolean z) {
        return this.a.SM0(z);
    }

    @Override // X.InterfaceC2262711Dac
    public final void qh(Exception exc) {
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.qh(exc);
        }
    }

    public C2262321DZz(PostTabFragment2 postTabFragment) {
        Intrinsics.checkNotNullParameter(postTabFragment, "postTabFragment");
        this.a = postTabFragment;
        this.b = new C2262501DaH(postTabFragment);
    }

    @Override // X.InterfaceC2262711Dac
    public final void Q5(Exception exc) {
        if (LJI(false)) {
            InterfaceC2262891Dau interfaceC2262891Dau = (InterfaceC2262891Dau) LIZ(InterfaceC2262891Dau.class);
            if (interfaceC2262891Dau != null) {
                interfaceC2262891Dau.Q5(exc);
                return;
            }
            return;
        }
        LIZJ().LJIJI(exc);
    }

    @Override // X.InterfaceC2262711Dac
    public final void T0(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC2263251DbU interfaceC2263251DbU = (InterfaceC2263251DbU) LIZ(InterfaceC2263251DbU.class);
        if (interfaceC2263251DbU != null) {
            interfaceC2263251DbU.T0(value);
        }
    }

    @Override // X.InterfaceC2262781Daj
    public final void onItemChanged(int i) {
        InterfaceC2262521DaJ interfaceC2262521DaJLJ;
        if (LJII() && (interfaceC2262521DaJLJ = LJ()) != null) {
            interfaceC2262521DaJLJ.onItemChanged(i);
        }
    }

    @Override // X.InterfaceC2262781Daj
    public final void onItemDeleted(int i) {
        InterfaceC2262521DaJ interfaceC2262521DaJLJ;
        if (LJII() && (interfaceC2262521DaJLJ = LJ()) != null) {
            interfaceC2262521DaJLJ.onItemDeleted(i);
        }
    }

    public final void LJIIIZ(int i) {
        InterfaceC2262891Dau interfaceC2262891Dau;
        if (!this.a.g) {
            if (LJI(false) && (interfaceC2262891Dau = (InterfaceC2262891Dau) LIZ(InterfaceC2262891Dau.class)) != null) {
                interfaceC2262891Dau.LLZZZZ(i);
            }
            InterfaceC2262851Daq interfaceC2262851Daq = (InterfaceC2262851Daq) LIZ(InterfaceC2262851Daq.class);
            if (interfaceC2262851Daq != null) {
                interfaceC2262851Daq.LLZZZZ(i);
            }
        }
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreError(Exception exc) throws JSONException {
        boolean zLJJJLZIJ;
        int i;
        PostAwemeModel postAwemeModel;
        if (!LJII()) {
            return;
        }
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.showLoadMoreError(exc);
        }
        if (LJI(false)) {
            C2262501DaH c2262501DaH = this.b;
            PostTabFragment2 postTabFragment2 = c2262501DaH.LIZ;
            boolean z = postTabFragment2.g;
            AbsPostAwemeModel absPostAwemeModel = postTabFragment2.H;
            if ((absPostAwemeModel instanceof PostAwemeModel) && (postAwemeModel = (PostAwemeModel) absPostAwemeModel) != null) {
                zLJJJLZIJ = postAwemeModel.LJJJLZIJ();
            } else {
                zLJJJLZIJ = false;
            }
            C566650M4e.LIZIZ(0, exc, true);
            C14F5.LIZIZ(0, C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), z);
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = 0;
            c2262751Dag.LJIILJJIL = zLJJJLZIJ;
            c2262751Dag.LIZIZ = 4;
            c2262751Dag.LIZLLL = exc;
            if (!z) {
                C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(c2262501DaH.LIZ);
                int i2 = -1;
                if (c19290610SfLIZ != null) {
                    i = c19290610SfLIZ.LJIJ;
                } else {
                    i = -1;
                }
                c2262751Dag.LJIILLIIL = i;
                C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(c2262501DaH.LIZ);
                if (c19290610SfLIZ2 != null) {
                    i2 = c19290610SfLIZ2.LJIIZILJ;
                }
                c2262751Dag.LJIILL = i2;
            }
            C19293210Tf.LIZ(c2262501DaH.LIZ, z).LJI(c2262751Dag.LIZ());
        }
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadError(Exception exc) throws JSONException {
        boolean zLJJJLZIJ;
        int i;
        PostAwemeModel postAwemeModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLoadError() e: ");
        String message = null;
        if (exc != null) {
            message = exc.getMessage();
        }
        sb.append(message);
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        if (!LJII()) {
            return;
        }
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.showLoadError(exc);
        }
        InterfaceC2263131DbI interfaceC2263131DbI = (InterfaceC2263131DbI) LIZ(InterfaceC2263131DbI.class);
        if (interfaceC2263131DbI != null) {
            interfaceC2263131DbI.BK0(new ArrayList());
        }
        LIZIZ().LIZJ = true;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ2 = LJ();
        if (interfaceC2262521DaJLJ2 != null) {
            interfaceC2262521DaJLJ2.Ax0();
        }
        InterfaceC2263341Dbd interfaceC2263341Dbd = (InterfaceC2263341Dbd) LIZ(InterfaceC2263341Dbd.class);
        if (interfaceC2263341Dbd != null) {
            interfaceC2263341Dbd.Cq0(false);
        }
        InterfaceC2263521Dbv interfaceC2263521Dbv = (InterfaceC2263521Dbv) LIZ(InterfaceC2263521Dbv.class);
        if (interfaceC2263521Dbv != null) {
            interfaceC2263521Dbv.e20();
        }
        if (LJI(false)) {
            C2262501DaH c2262501DaH = this.b;
            PostTabFragment2 postTabFragment2 = c2262501DaH.LIZ;
            boolean z = postTabFragment2.g;
            AbsPostAwemeModel absPostAwemeModel = postTabFragment2.H;
            if ((absPostAwemeModel instanceof PostAwemeModel) && (postAwemeModel = (PostAwemeModel) absPostAwemeModel) != null) {
                zLJJJLZIJ = postAwemeModel.LJJJLZIJ();
            } else {
                zLJJJLZIJ = false;
            }
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = 0;
            c2262751Dag.LJIILJJIL = zLJJJLZIJ;
            c2262751Dag.LIZIZ = 1;
            c2262751Dag.LIZLLL = exc;
            if (!z) {
                C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(c2262501DaH.LIZ);
                int i2 = -1;
                if (c19290610SfLIZ != null) {
                    i = c19290610SfLIZ.LJIJ;
                } else {
                    i = -1;
                }
                c2262751Dag.LJIILLIIL = i;
                C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(c2262501DaH.LIZ);
                if (c19290610SfLIZ2 != null) {
                    i2 = c19290610SfLIZ2.LJIIZILJ;
                }
                c2262751Dag.LJIILL = i2;
            }
            C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
            C19293210Tf.LIZ(c2262501DaH.LIZ, z).LJI(c19361310i8LIZ);
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(z);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LIZJ(c19361310i8LIZ);
            }
        }
    }

    @Override // X.InterfaceC2262711Dac
    @Deprecated(message = "see PostTabListRVComponent-changeBackgroundColor")
    public final void LJLJJL(int i, boolean z) {
        InterfaceC2262521DaJ interfaceC2262521DaJLJ;
        if (!LJI(true) && (interfaceC2262521DaJLJ = LJ()) != null) {
            interfaceC2262521DaJLJ.LJLJJL(i, z);
        }
    }

    @Override // X.InterfaceC2262711Dac
    public final void eV(int i, C11ET c11et) {
        InterfaceC19501011Bd interfaceC19501011Bd;
        if (this.a.g && (interfaceC19501011Bd = (InterfaceC19501011Bd) LIZ(InterfaceC19501011Bd.class)) != null) {
            interfaceC19501011Bd.jx0(i, c11et);
        }
    }

    @Override // X.InterfaceC2262781Daj
    public final void onItemInserted(List<Aweme> list, int i) {
        InterfaceC2262521DaJ interfaceC2262521DaJLJ;
        if (LJII() && (interfaceC2262521DaJLJ = LJ()) != null) {
            interfaceC2262521DaJLJ.onItemInserted(list, i);
        }
    }

    @Override // X.InterfaceC2262781Daj
    public final void Zb(FeedItemList feedItemList, int i) throws JSONException {
        boolean zLJJJLZIJ;
        int i2;
        int i3;
        boolean z;
        int i4;
        PostAwemeModel postAwemeModel;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.Zb(feedItemList, i);
        }
        boolean z2 = false;
        if (LJI(false)) {
            C2262501DaH c2262501DaH = this.b;
            boolean z3 = c2262501DaH.LIZ.g;
            PostAwemeAdapter postAwemeAdapterLIZ = c2262501DaH.LIZ();
            AbsPostAwemeModel absPostAwemeModel = c2262501DaH.LIZ.H;
            if ((absPostAwemeModel instanceof PostAwemeModel) && (postAwemeModel = (PostAwemeModel) absPostAwemeModel) != null) {
                zLJJJLZIJ = postAwemeModel.LJJJLZIJ();
            } else {
                zLJJJLZIJ = false;
            }
            if (feedItemList != null) {
                C14F5.LIZLLL(0, z3);
                C2262751Dag c2262751Dag = new C2262751Dag();
                c2262751Dag.LIZ = 0;
                c2262751Dag.LIZIZ = 4;
                c2262751Dag.LJ = i;
                c2262751Dag.LJIILJJIL = zLJJJLZIJ;
                long j = 0;
                if (postAwemeAdapterLIZ != null) {
                    long j2 = postAwemeAdapterLIZ.b4;
                    postAwemeAdapterLIZ.b4 = 0L;
                    j = j2;
                }
                c2262751Dag.LJFF = j;
                PostTabFragment2 postTabFragment2 = c2262501DaH.LIZ;
                PostAwemeModel postAwemeModel2 = postTabFragment2.v.a;
                if (postAwemeModel2 != null) {
                    i2 = postAwemeModel2.r;
                } else {
                    i2 = 0;
                }
                c2262751Dag.LJIIIZ = i2;
                if (postAwemeModel2 != null) {
                    i3 = postAwemeModel2.s;
                } else {
                    i3 = 0;
                }
                c2262751Dag.LJIIJ = i3;
                if (postAwemeModel2 != null && postAwemeModel2.q) {
                    z = true;
                } else {
                    z = false;
                }
                c2262751Dag.LJIIIIZZ = z;
                if (postTabFragment2.u.LJIJI == 1) {
                    z2 = true;
                }
                c2262751Dag.LJIIJJI = z2;
                if (!z3) {
                    C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(postTabFragment2);
                    int i5 = -1;
                    if (c19290610SfLIZ != null) {
                        i4 = c19290610SfLIZ.LJIJ;
                    } else {
                        i4 = -1;
                    }
                    c2262751Dag.LJIILLIIL = i4;
                    C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(c2262501DaH.LIZ);
                    if (c19290610SfLIZ2 != null) {
                        i5 = c19290610SfLIZ2.LJIIZILJ;
                    }
                    c2262751Dag.LJIILL = i5;
                }
                C19293210Tf.LIZ(c2262501DaH.LIZ, z3).LJII(c2262751Dag.LIZ());
            }
        }
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) throws JSONException {
        boolean zIsLocateItemAvailable;
        FeedItemList feedItemList;
        FeedItemList feedItemList2;
        boolean zIsLocateItemAvailable2;
        FeedItemList feedItemList3;
        FeedItemList feedItemList4;
        long locateItemCursor;
        FeedItemList feedItemList5;
        int size;
        boolean zLJJJLZIJ;
        int i;
        PostAwemeModel postAwemeModel;
        PandaTabLayout pandaTabLayout;
        IFollowingListUnreadService iFollowingListUnreadServiceLJIJI;
        int i2;
        int size2;
        if (LJI(false)) {
            boolean z2 = this.b.LIZ.g;
            if (Lists.isEmpty(list)) {
                size2 = 0;
            } else {
                Intrinsics.checkNotNull(list);
                size2 = list.size();
            }
            C14F6.LIZJ(0, z2).LJII(size2);
            C14F6.LJFF(0, size2, z2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult() list size: ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", hasMore: ");
        sb.append(z);
        sb.append(", this: ");
        sb.append(this);
        sb.append(", stackTrace: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        StringBuilderCache.release(sb);
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.onRefreshResult(list, z);
        }
        C20175513qA.LIZ().LIZIZ(1);
        int i3 = -1;
        if (list != null && (iFollowingListUnreadServiceLJIJI = C985103mQ.LIZ.LJIJI()) != null) {
            User user = LJFF().LIZ;
            PostTabFragment2 postTabFragment2 = this.a;
            String str = postTabFragment2.e;
            boolean z3 = postTabFragment2.g;
            C19348710g6 c19348710g6 = postTabFragment2.r.LIZ;
            if (c19348710g6 != null) {
                i2 = c19348710g6.LJLJLJ;
            } else {
                i2 = -1;
            }
            iFollowingListUnreadServiceLJIJI.onProfilePostFeedRefreshed(user, list, str, z3, i2);
        }
        InterfaceC2262851Daq interfaceC2262851Daq = (InterfaceC2262851Daq) LIZ(InterfaceC2262851Daq.class);
        if (interfaceC2262851Daq != null) {
            interfaceC2262851Daq.mo0(true);
        }
        InterfaceC2263341Dbd interfaceC2263341Dbd = (InterfaceC2263341Dbd) LIZ(InterfaceC2263341Dbd.class);
        if (interfaceC2263341Dbd != null) {
            interfaceC2263341Dbd.Cq0(false);
        }
        InterfaceC2263511Dbu interfaceC2263511Dbu = (InterfaceC2263511Dbu) LIZ(InterfaceC2263511Dbu.class);
        if (interfaceC2263511Dbu != null) {
            interfaceC2263511Dbu.LJJIIZ();
        }
        if (this.a.g) {
            InterfaceC2263521Dbv interfaceC2263521Dbv = (InterfaceC2263521Dbv) LIZ(InterfaceC2263521Dbv.class);
            if (interfaceC2263521Dbv != null) {
                interfaceC2263521Dbv.LJJIIZ();
            }
            InterfaceC19501011Bd interfaceC19501011Bd = (InterfaceC19501011Bd) LIZ(InterfaceC19501011Bd.class);
            if (interfaceC19501011Bd != null) {
                interfaceC19501011Bd.LJJIIZ();
            }
            InterfaceC2262161DZj interfaceC2262161DZj = (InterfaceC2262161DZj) LIZ(InterfaceC2262161DZj.class);
            if (interfaceC2262161DZj != null) {
                interfaceC2262161DZj.onRefreshResult(list);
            }
        }
        InterfaceC2263251DbU interfaceC2263251DbU = (InterfaceC2263251DbU) LIZ(InterfaceC2263251DbU.class);
        if (interfaceC2263251DbU != null) {
            interfaceC2263251DbU.yN0();
        }
        InterfaceC2263251DbU interfaceC2263251DbU2 = (InterfaceC2263251DbU) LIZ(InterfaceC2263251DbU.class);
        if (interfaceC2263251DbU2 != null) {
            interfaceC2263251DbU2.SD0("onRefreshResult");
        }
        if (this.a.g) {
            InterfaceC2262521DaJ interfaceC2262521DaJ = (InterfaceC2262521DaJ) LIZ(InterfaceC2262521DaJ.class);
            if (interfaceC2262521DaJ != null) {
                interfaceC2262521DaJ.xK0(list);
            }
            InterfaceC19509511Ek interfaceC19509511Ek = (InterfaceC19509511Ek) LIZ(InterfaceC19509511Ek.class);
            if (interfaceC19509511Ek != null) {
                PostAwemeAdapter awemeAdapter = getAwemeAdapter();
                PostTabFragment2 postTabFragment22 = this.a;
                interfaceC19509511Ek.n50(awemeAdapter, postTabFragment22.y, postTabFragment22);
                interfaceC19509511Ek.q10(getAwemeAdapter(), this.a);
            }
            InterfaceC2263481Dbr interfaceC2263481Dbr = (InterfaceC2263481Dbr) LIZ(InterfaceC2263481Dbr.class);
            if (interfaceC2263481Dbr != null) {
                interfaceC2263481Dbr.Fw();
            }
            C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.a);
            if (c19290810ShLIZIZ != null && (pandaTabLayout = (PandaTabLayout) c19290810ShLIZIZ.a.LIZLLL(PandaTabLayout.class)) != null) {
                pandaTabLayout.LLFZ();
            }
        } else {
            LIZIZ().LJJIJ = true;
            if (LJII()) {
                InterfaceC2262521DaJ interfaceC2262521DaJLJ2 = LJ();
                if (interfaceC2262521DaJLJ2 != null) {
                    interfaceC2262521DaJLJ2.gi1(list);
                }
                C2262381Da5 c2262381Da5LIZIZ = LIZIZ();
                AbsPostAwemeModel absPostAwemeModelLIZLLL = LIZLLL();
                if (absPostAwemeModelLIZLLL != null && (feedItemList5 = ((PostAwemeModel) absPostAwemeModelLIZLLL).k) != null) {
                    locateItemCursor = feedItemList5.getLocateItemCursor();
                } else {
                    locateItemCursor = 0;
                }
                c2262381Da5LIZIZ.LJJIJIIJI = locateItemCursor;
            }
            long locateItemCursor2 = -1;
            if (LJI(false)) {
                C2262381Da5 c2262381Da5LIZIZ2 = LIZIZ();
                AbsPostAwemeModel absPostAwemeModelLIZLLL2 = LIZLLL();
                if (absPostAwemeModelLIZLLL2 != null && (feedItemList4 = ((PostAwemeModel) absPostAwemeModelLIZLLL2).k) != null) {
                    zIsLocateItemAvailable2 = feedItemList4.isLocateItemAvailable();
                } else {
                    zIsLocateItemAvailable2 = false;
                }
                c2262381Da5LIZIZ2.LJJJJI = zIsLocateItemAvailable2;
                C2262381Da5 c2262381Da5LIZIZ3 = LIZIZ();
                AbsPostAwemeModel absPostAwemeModelLIZLLL3 = LIZLLL();
                if (absPostAwemeModelLIZLLL3 != null && (feedItemList3 = ((PostAwemeModel) absPostAwemeModelLIZLLL3).k) != null) {
                    locateItemCursor2 = feedItemList3.getLocateItemCursor();
                }
                c2262381Da5LIZIZ3.LJJJJIZL = locateItemCursor2;
            } else {
                PostLocateAwemePresenter postLocateAwemePresenterLIZJ = LIZJ();
                AbsPostAwemeModel absPostAwemeModelLIZLLL4 = LIZLLL();
                if (absPostAwemeModelLIZLLL4 != null && (feedItemList2 = ((PostAwemeModel) absPostAwemeModelLIZLLL4).k) != null) {
                    zIsLocateItemAvailable = feedItemList2.isLocateItemAvailable();
                } else {
                    zIsLocateItemAvailable = false;
                }
                C2262381Da5 c2262381Da5LIZLLL = postLocateAwemePresenterLIZJ.LIZLLL();
                if (c2262381Da5LIZLLL != null) {
                    c2262381Da5LIZLLL.LJJJJI = zIsLocateItemAvailable;
                }
                PostLocateAwemePresenter postLocateAwemePresenterLIZJ2 = LIZJ();
                AbsPostAwemeModel absPostAwemeModelLIZLLL5 = LIZLLL();
                if (absPostAwemeModelLIZLLL5 != null && (feedItemList = ((PostAwemeModel) absPostAwemeModelLIZLLL5).k) != null) {
                    locateItemCursor2 = feedItemList.getLocateItemCursor();
                }
                C2262381Da5 c2262381Da5LIZLLL2 = postLocateAwemePresenterLIZJ2.LIZLLL();
                if (c2262381Da5LIZLLL2 != null) {
                    c2262381Da5LIZLLL2.LJJJJIZL = locateItemCursor2;
                }
            }
            InterfaceC2263351Dbe interfaceC2263351Dbe = (InterfaceC2263351Dbe) LIZ(InterfaceC2263351Dbe.class);
            if (interfaceC2263351Dbe != null) {
                interfaceC2263351Dbe.xl();
            }
        }
        if (LJI(false)) {
            C2262501DaH c2262501DaH = this.b;
            PostTabFragment2 postTabFragment23 = c2262501DaH.LIZ;
            boolean z4 = postTabFragment23.g;
            RecyclerView recyclerView = postTabFragment23.o;
            if (Lists.isEmpty(list)) {
                size = 0;
            } else {
                Intrinsics.checkNotNull(list);
                size = list.size();
            }
            AbsPostAwemeModel absPostAwemeModel = c2262501DaH.LIZ.H;
            if ((absPostAwemeModel instanceof PostAwemeModel) && (postAwemeModel = (PostAwemeModel) absPostAwemeModel) != null) {
                zLJJJLZIJ = postAwemeModel.LJJJLZIJ();
            } else {
                zLJJJLZIJ = false;
            }
            if (recyclerView != null && recyclerView.getLayoutManager() != null) {
                c2262501DaH.LIZJ(size, z4, zLJJJLZIJ);
            } else {
                C2262751Dag c2262751Dag = new C2262751Dag();
                c2262751Dag.LIZ = 0;
                c2262751Dag.LIZIZ = 1;
                c2262751Dag.LJIILJJIL = zLJJJLZIJ;
                C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(c2262501DaH.LIZ);
                if (c19290610SfLIZ != null) {
                    i = c19290610SfLIZ.LJIJ;
                } else {
                    i = -1;
                }
                c2262751Dag.LJIILLIIL = i;
                C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(c2262501DaH.LIZ);
                if (c19290610SfLIZ2 != null) {
                    i3 = c19290610SfLIZ2.LJIIZILJ;
                }
                c2262751Dag.LJIILL = i3;
                ApiServerException apiServerException = new ApiServerException(18);
                apiServerException.setErrorMsg("listView or layoutManager is null");
                c2262751Dag.LIZLLL = apiServerException;
                C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
                C19293210Tf.LIZ(c2262501DaH.LIZ, z4).LJI(c19361310i8LIZ);
                C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(z4);
                if (c19361010i5LIZ != null) {
                    c19361010i5LIZ.LIZJ(c19361310i8LIZ);
                }
            }
            if (c2262501DaH.LIZ.isViewValid()) {
                C14F5.LIZLLL(0, z4);
            }
        }
    }

    @Override // X.InterfaceC2262711Dac
    public final void Mc(FeedItemList feedItemList, FeedItemList feedItemList2, FeedItemList feedItemList3) {
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.Mc(feedItemList, feedItemList2, feedItemList3);
        }
    }

    @Override // X.InterfaceC2262711Dac
    public final void uc(FeedItemList feedItemList, FeedItemList feedItemList2, int i) throws JSONException {
        int i2;
        InterfaceC2262521DaJ interfaceC2262521DaJLJ = LJ();
        if (interfaceC2262521DaJLJ != null) {
            interfaceC2262521DaJLJ.uc(feedItemList, feedItemList2, i);
        }
        int i3 = 0;
        if (LJI(false)) {
            C2262501DaH c2262501DaH = this.b;
            boolean z = c2262501DaH.LIZ.g;
            PostAwemeAdapter postAwemeAdapterLIZ = c2262501DaH.LIZ();
            if (feedItemList != null && c2262501DaH.LIZ.isViewValid()) {
                C14F5.LIZLLL(0, z);
                C2262751Dag c2262751Dag = new C2262751Dag();
                c2262751Dag.LIZ = 0;
                c2262751Dag.LIZIZ = UserPublishActiveness.INVALID_VALUE;
                c2262751Dag.LJ = i;
                Intrinsics.checkNotNull(postAwemeAdapterLIZ);
                long j = postAwemeAdapterLIZ.b4;
                postAwemeAdapterLIZ.b4 = 0L;
                c2262751Dag.LJFF = j;
                PostAwemeModel postAwemeModel = c2262501DaH.LIZ.v.a;
                if (postAwemeModel != null) {
                    i2 = postAwemeModel.r;
                } else {
                    i2 = 0;
                }
                c2262751Dag.LJIIIZ = i2;
                if (postAwemeModel != null) {
                    i3 = postAwemeModel.s;
                }
                c2262751Dag.LJIIJ = i3;
                c2262751Dag.LJIIIIZZ = true;
                C19293210Tf.LIZ(c2262501DaH.LIZ, z).LJII(c2262751Dag.LIZ());
            }
        }
    }
}
