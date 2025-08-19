package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

@Deprecated(message = "see PostTabMonitorUtils")
/* renamed from: X.1Da0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262331Da0 implements InterfaceC2262711Dac, C10S6 {
    public final InterfaceC2262711Dac a;
    public final PostTabFragment2 b;

    @Override // X.InterfaceC2262781Daj
    public final void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC2262781Daj
    public final void onItemChanged(int i) {
    }

    @Override // X.InterfaceC2262711Dac
    public final void If() {
        this.a.If();
    }

    @Override // X.InterfaceC2262711Dac
    public final void Ko() {
        this.a.Ko();
    }

    @Override // X.InterfaceC2262781Daj
    public final void LLIFFJFJJ() {
        this.a.LLIFFJFJJ();
    }

    @Override // X.InterfaceC2262711Dac
    public final void LLJILJILJ() {
        this.a.LLJILJILJ();
    }

    @Override // X.InterfaceC2262711Dac
    public final C10UV LLLI() {
        return this.a.LLLI();
    }

    @Override // X.InterfaceC2262711Dac
    public final C2261961DYp R5() {
        return this.a.R5();
    }

    @Override // X.InterfaceC2262711Dac
    public final void Xh() {
        this.a.Xh();
    }

    @Override // X.InterfaceC2262711Dac
    public final boolean Yh() {
        return this.a.Yh();
    }

    @Override // X.InterfaceC2262711Dac
    public final void g2() {
        this.a.g2();
    }

    @Override // X.InterfaceC2262711Dac
    public final PostAwemeAdapter getAwemeAdapter() {
        return this.a.getAwemeAdapter();
    }

    @Override // X.InterfaceC2262711Dac
    public final void qf() {
        this.a.qf();
    }

    @Override // X.InterfaceC2262711Dac
    public final void t1() {
        this.a.t1();
    }

    @Override // X.C10S6
    public final boolean tryRefreshList() {
        return this.b.KV().LJIIJ();
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadEmpty() throws JSONException {
        if (C330901Aa.LIZ) {
            LIZ(0, this.b.g, false);
        }
        this.a.showLoadEmpty();
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreLoading() {
        this.a.showLoadMoreLoading();
        PostTabFragment2 postTabFragment2 = this.b;
        boolean z = postTabFragment2.g;
        postTabFragment2.getClass();
        C14F5.LJFF(0, 4, z);
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoading() {
        this.a.showLoading();
        this.b.getClass();
        C14F5.LJFF(0, 1, this.b.g);
    }

    @Override // X.InterfaceC2262711Dac
    public final void Q5(Exception exc) {
        this.a.Q5(exc);
    }

    @Override // X.InterfaceC2262781Daj
    public final void onItemDeleted(int i) {
        this.a.onItemDeleted(i);
    }

    @Override // X.InterfaceC2262711Dac
    public final void qh(Exception exc) {
        this.a.qh(exc);
    }

    @Override // X.InterfaceC2262711Dac
    public final void T0(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.T0(value);
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadError(Exception exc) throws JSONException {
        PostAwemeModel postAwemeModel;
        boolean zLJJJLZIJ;
        int i;
        this.a.showLoadError(exc);
        PostTabFragment2 postTabFragment2 = this.b;
        boolean z = postTabFragment2.g;
        AbsPostAwemeModel absPostAwemeModel = postTabFragment2.H;
        if (absPostAwemeModel instanceof PostAwemeModel) {
            postAwemeModel = (PostAwemeModel) absPostAwemeModel;
        } else {
            postAwemeModel = null;
        }
        if (postAwemeModel != null) {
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
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this.b);
            int i2 = -1;
            if (c19290610SfLIZ != null) {
                i = c19290610SfLIZ.LJIJ;
            } else {
                i = -1;
            }
            c2262751Dag.LJIILLIIL = i;
            C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(this.b);
            if (c19290610SfLIZ2 != null) {
                i2 = c19290610SfLIZ2.LJIIZILJ;
            }
            c2262751Dag.LJIILL = i2;
        }
        C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
        C19293210Tf.LIZ(this.b, z).LJI(c19361310i8LIZ);
        C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(z);
        if (c19361010i5LIZ != null) {
            c19361010i5LIZ.LIZJ(c19361310i8LIZ);
        }
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreError(Exception exc) throws JSONException {
        PostAwemeModel postAwemeModel;
        boolean zLJJJLZIJ;
        int i;
        this.a.showLoadMoreError(exc);
        PostTabFragment2 postTabFragment2 = this.b;
        boolean z = postTabFragment2.g;
        AbsPostAwemeModel absPostAwemeModel = postTabFragment2.H;
        if (absPostAwemeModel instanceof PostAwemeModel) {
            postAwemeModel = (PostAwemeModel) absPostAwemeModel;
        } else {
            postAwemeModel = null;
        }
        if (postAwemeModel != null) {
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
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this.b);
            int i2 = -1;
            if (c19290610SfLIZ != null) {
                i = c19290610SfLIZ.LJIJ;
            } else {
                i = -1;
            }
            c2262751Dag.LJIILLIIL = i;
            C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(this.b);
            if (c19290610SfLIZ2 != null) {
                i2 = c19290610SfLIZ2.LJIIZILJ;
            }
            c2262751Dag.LJIILL = i2;
        }
        C19293210Tf.LIZ(this.b, z).LJI(c2262751Dag.LIZ());
    }

    @Override // X.InterfaceC2262711Dac
    public final void LJLJJL(int i, boolean z) {
        this.a.LJLJJL(i, z);
    }

    @Override // X.InterfaceC2262711Dac
    public final void eV(int i, C11ET c11et) {
        this.a.eV(i, c11et);
    }

    @Override // X.InterfaceC2262781Daj
    public final void onItemInserted(List<Aweme> list, int i) {
        this.a.onItemInserted(list, i);
    }

    public C2262331Da0(C2262321DZz proxy, PostTabFragment2 fragment) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = proxy;
        this.b = fragment;
    }

    @Override // X.InterfaceC2262781Daj
    public final void Zb(FeedItemList feedItemList, int i) throws JSONException {
        PostAwemeModel postAwemeModel;
        boolean zLJJJLZIJ;
        int i2;
        int i3;
        boolean z;
        int i4;
        this.a.Zb(feedItemList, i);
        boolean z2 = this.b.g;
        PostAwemeAdapter awemeAdapter = getAwemeAdapter();
        AbsPostAwemeModel absPostAwemeModel = this.b.H;
        if (absPostAwemeModel instanceof PostAwemeModel) {
            postAwemeModel = (PostAwemeModel) absPostAwemeModel;
        } else {
            postAwemeModel = null;
        }
        boolean z3 = false;
        if (postAwemeModel != null) {
            zLJJJLZIJ = postAwemeModel.LJJJLZIJ();
        } else {
            zLJJJLZIJ = false;
        }
        if (feedItemList != null) {
            C14F5.LIZLLL(0, z2);
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = 0;
            c2262751Dag.LIZIZ = 4;
            c2262751Dag.LJ = i;
            c2262751Dag.LJIILJJIL = zLJJJLZIJ;
            long j = 0;
            if (awemeAdapter != null) {
                long j2 = awemeAdapter.b4;
                awemeAdapter.b4 = 0L;
                j = j2;
            }
            c2262751Dag.LJFF = j;
            PostTabFragment2 postTabFragment2 = this.b;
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
                z3 = true;
            }
            c2262751Dag.LJIIJJI = z3;
            if (!z2) {
                C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(postTabFragment2);
                int i5 = -1;
                if (c19290610SfLIZ != null) {
                    i4 = c19290610SfLIZ.LJIJ;
                } else {
                    i4 = -1;
                }
                c2262751Dag.LJIILLIIL = i4;
                C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(this.b);
                if (c19290610SfLIZ2 != null) {
                    i5 = c19290610SfLIZ2.LJIIZILJ;
                }
                c2262751Dag.LJIILL = i5;
            }
            C19293210Tf.LIZ(this.b, z2).LJII(c2262751Dag.LIZ());
        }
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) throws JSONException {
        int size;
        boolean zLJJJLZIJ;
        int i;
        PostAwemeModel postAwemeModel;
        PostTabFragment2 postTabFragment2 = this.b;
        boolean z2 = postTabFragment2.g;
        RecyclerView recyclerView = postTabFragment2.o;
        if (Lists.isEmpty(list)) {
            size = 0;
        } else {
            Intrinsics.checkNotNull(list);
            size = list.size();
        }
        C14F6.LIZJ(0, z2).LJII(size);
        C14F6.LJFF(0, size, z2);
        this.a.onRefreshResult(list, z);
        AbsPostAwemeModel absPostAwemeModel = this.b.H;
        if ((absPostAwemeModel instanceof PostAwemeModel) && (postAwemeModel = (PostAwemeModel) absPostAwemeModel) != null) {
            zLJJJLZIJ = postAwemeModel.LJJJLZIJ();
        } else {
            zLJJJLZIJ = false;
        }
        if (recyclerView != null && recyclerView.getLayoutManager() != null) {
            LIZ(size, z2, zLJJJLZIJ);
        } else {
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = 0;
            c2262751Dag.LIZIZ = 1;
            c2262751Dag.LJIILJJIL = zLJJJLZIJ;
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this.b);
            int i2 = -1;
            if (c19290610SfLIZ != null) {
                i = c19290610SfLIZ.LJIJ;
            } else {
                i = -1;
            }
            c2262751Dag.LJIILLIIL = i;
            C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(this.b);
            if (c19290610SfLIZ2 != null) {
                i2 = c19290610SfLIZ2.LJIIZILJ;
            }
            c2262751Dag.LJIILL = i2;
            ApiServerException apiServerException = new ApiServerException(18);
            apiServerException.setErrorMsg("listView or layoutManager is null");
            c2262751Dag.LIZLLL = apiServerException;
            C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
            C19293210Tf.LIZ(this.b, z2).LJI(c19361310i8LIZ);
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(z2);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LIZJ(c19361310i8LIZ);
            }
        }
        if (this.b.isViewValid()) {
            C14F5.LIZLLL(0, z2);
        }
    }

    @Override // X.InterfaceC2262711Dac
    public final void Mc(FeedItemList feedItemList, FeedItemList feedItemList2, FeedItemList feedItemList3) {
        this.a.Mc(feedItemList, feedItemList2, feedItemList3);
    }

    public final void LIZ(int i, boolean z, boolean z2) throws JSONException {
        int i2;
        int i3;
        C2262751Dag c2262751Dag = new C2262751Dag();
        int i4 = 0;
        c2262751Dag.LIZ = 0;
        c2262751Dag.LIZIZ = 1;
        c2262751Dag.LJ = i;
        c2262751Dag.LJIILJJIL = z2;
        PostTabFragment2 postTabFragment2 = this.b;
        PostAwemeModel postAwemeModel = postTabFragment2.v.a;
        if (postAwemeModel != null) {
            i2 = postAwemeModel.r;
        } else {
            i2 = 0;
        }
        c2262751Dag.LJIIIZ = i2;
        if (postAwemeModel != null) {
            i4 = postAwemeModel.s;
        }
        c2262751Dag.LJIIJ = i4;
        if (!z) {
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(postTabFragment2);
            int i5 = -1;
            if (c19290610SfLIZ != null) {
                i3 = c19290610SfLIZ.LJIJ;
            } else {
                i3 = -1;
            }
            c2262751Dag.LJIILLIIL = i3;
            C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(this.b);
            if (c19290610SfLIZ2 != null) {
                i5 = c19290610SfLIZ2.LJIIZILJ;
            }
            c2262751Dag.LJIILL = i5;
        }
        C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
        C19293210Tf.LIZ(this.b, z).LJII(c19361310i8LIZ);
        C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(z);
        if (c19361010i5LIZ != null) {
            c19361010i5LIZ.LIZLLL(c19361310i8LIZ);
        }
    }

    @Override // X.InterfaceC2262711Dac
    public final void uc(FeedItemList feedItemList, FeedItemList feedItemList2, int i) throws JSONException {
        int i2;
        this.a.uc(feedItemList, feedItemList2, i);
        boolean z = this.b.g;
        PostAwemeAdapter awemeAdapter = getAwemeAdapter();
        if (feedItemList != null && this.b.isViewValid()) {
            int i3 = 0;
            C14F5.LIZLLL(0, z);
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = 0;
            c2262751Dag.LIZIZ = UserPublishActiveness.INVALID_VALUE;
            c2262751Dag.LJ = i;
            Intrinsics.checkNotNull(awemeAdapter);
            long j = awemeAdapter.b4;
            awemeAdapter.b4 = 0L;
            c2262751Dag.LJFF = j;
            PostAwemeModel postAwemeModel = this.b.v.a;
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
            C19293210Tf.LIZ(this.b, z).LJII(c2262751Dag.LIZ());
        }
    }
}
