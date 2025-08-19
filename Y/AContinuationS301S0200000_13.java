package Y;

import X.C0LMC;
import X.C0LNJ;
import X.C0LO1;
import X.C1231970i3U;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusOpt;

/* loaded from: classes6.dex */
public class AContinuationS301S0200000_13 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            default:
                return null;
        }
    }

    public static final Object then$5(AContinuationS301S0200000_13 aContinuationS301S0200000_13, Task task) {
        int i;
        C0LMC c0lmc = (C0LMC) aContinuationS301S0200000_13.l0;
        C0LNJ c0lnj = (C0LNJ) aContinuationS301S0200000_13.l1;
        c0lmc.getClass();
        if (c0lnj.LIZ == c0lmc.getCurrentAweme() && c0lmc.l == 0) {
            int i2 = c0lmc.f1649m;
            int i3 = c0lmc.mCurrentPosition;
            if (i2 <= i3) {
                i = i3 + 1;
            } else {
                i = i3 - 1;
            }
            if (i >= 0 && i < c0lmc.mAdapter.getCount()) {
                c0lmc.setCurrentItem(i, true);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object then$0(AContinuationS301S0200000_13 aContinuationS301S0200000_13, Task task) {
        C1231970i3U c1231970i3U = (C1231970i3U) aContinuationS301S0200000_13.l0;
        C0LNJ c0lnj = (C0LNJ) aContinuationS301S0200000_13.l1;
        c1231970i3U.getClass();
        if (c0lnj.LIZ == c1231970i3U.getCurrentAweme() && c1231970i3U.g != 0) {
            return null;
        }
        int i = c0lnj.LIZLLL;
        if (i >= 0) {
            if (i != 0) {
            }
            c1231970i3U.feedDataContext().LJIIJ(c0lnj.LIZ.getAid(), "live_delete");
            return null;
        }
        i = R.string.__res_0x7f111ada;
        if (!CheckLiveStatusOpt.LIZ() || c1231970i3U.getUserVisibleHint()) {
            DmtToast.makeNeutralToast(c1231970i3U.getActivity(), i).show();
        }
        c1231970i3U.feedDataContext().LJIIJ(c0lnj.LIZ.getAid(), "live_delete");
        return null;
    }

    public static final Object then$1(AContinuationS301S0200000_13 aContinuationS301S0200000_13, Task task) {
        int i;
        C1231970i3U c1231970i3U = (C1231970i3U) aContinuationS301S0200000_13.l0;
        C0LNJ c0lnj = (C0LNJ) aContinuationS301S0200000_13.l1;
        c1231970i3U.getClass();
        if (c0lnj.LIZ == c1231970i3U.getCurrentAweme() && c1231970i3U.g == 0) {
            if ("block_draw_next".equals(c0lnj.LIZJ)) {
                i = c1231970i3U.mCurrentPosition + 1;
            } else {
                int i2 = c1231970i3U.H1;
                int i3 = c1231970i3U.mCurrentPosition;
                if (i2 <= i3) {
                    i = i3 + 1;
                } else {
                    i = i3 - 1;
                }
            }
            if (i >= 0 && i < c1231970i3U.mAdapter.getCount()) {
                c1231970i3U.setCurrentItem(i, true);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object then$3(AContinuationS301S0200000_13 aContinuationS301S0200000_13, Task task) {
        int i;
        if (((C0LNJ) aContinuationS301S0200000_13.l0).LIZ != ((C0LO1) aContinuationS301S0200000_13.l1).LJIILL().Iw().LJIJJ()) {
            return null;
        }
        C0LO1 c0lo1 = (C0LO1) aContinuationS301S0200000_13.l1;
        if (c0lo1.e != 0) {
            return null;
        }
        if (c0lo1.b <= c0lo1.LJIILL().R90().mCurrentPosition) {
            i = ((C0LO1) aContinuationS301S0200000_13.l1).LJIILL().R90().mCurrentPosition + 1;
        } else {
            i = ((C0LO1) aContinuationS301S0200000_13.l1).LJIILL().R90().mCurrentPosition - 1;
        }
        if (i >= 0 && i < ((C0LO1) aContinuationS301S0200000_13.l1).LJIILL().Fu0().LJIJJLI().size()) {
            ((C0LO1) aContinuationS301S0200000_13.l1).LJIILL().R90().setCurrentItem(i, true);
        }
        return null;
    }

    public static final Object then$6(AContinuationS301S0200000_13 aContinuationS301S0200000_13, Task task) {
        C0LMC c0lmc = (C0LMC) aContinuationS301S0200000_13.l0;
        C0LNJ c0lnj = (C0LNJ) aContinuationS301S0200000_13.l1;
        c0lmc.getClass();
        if (c0lnj.LIZ == c0lmc.getCurrentAweme() && c0lmc.l != 0) {
            return null;
        }
        int i = c0lnj.LIZLLL;
        if (i >= 0) {
            if (i != 0) {
            }
            c0lmc.feedDataContext().LJIIJ(c0lnj.LIZ.getAid(), "none");
            return null;
        }
        i = R.string.__res_0x7f111ada;
        if (!CheckLiveStatusOpt.LIZ() || c0lmc.getUserVisibleHint()) {
            DmtToast.makeNeutralToast(c0lmc.getActivity(), i).show();
        }
        c0lmc.feedDataContext().LJIIJ(c0lnj.LIZ.getAid(), "none");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$4(Y.AContinuationS301S0200000_13 r4, bolts.Task r5) {
        /*
            java.lang.Object r0 = r4.l0
            X.0LNJ r0 = (X.C0LNJ) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.LIZ
            java.lang.Object r0 = r4.l1
            X.0LO1 r0 = (X.C0LO1) r0
            X.0LaC r0 = r0.LJIILL()
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.PageStateContextComponent r0 = r0.Iw()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIJJ()
            r3 = 0
            if (r1 != r0) goto L22
            java.lang.Object r0 = r4.l1
            X.0LO1 r0 = (X.C0LO1) r0
            int r0 = r0.e
            if (r0 == 0) goto L22
            return r3
        L22:
            java.lang.Object r0 = r4.l0
            X.0LNJ r0 = (X.C0LNJ) r0
            int r2 = r0.LIZLLL
            if (r2 < 0) goto L7e
            if (r2 == 0) goto L5a
        L2c:
            boolean r0 = com.ss.android.ugc.aweme.experiment.CheckLiveStatusOpt.LIZ()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r4.l1
            X.0LO1 r0 = (X.C0LO1) r0
            X.0LaC r0 = r0.LJIILL()
            androidx.fragment.app.Fragment r0 = r0.getFragment()
            if (r0 == 0) goto L5a
            boolean r1 = r0.getUserVisibleHint()
            r0 = 1
            if (r1 != r0) goto L5a
        L47:
            java.lang.Object r0 = r4.l1
            X.0LO1 r0 = (X.C0LO1) r0
            X.0LaC r0 = r0.LJIILL()
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r0, r2)
            r0.show()
        L5a:
            java.lang.Object r0 = r4.l1
            X.0LO1 r0 = (X.C0LO1) r0
            X.0LaC r0 = r0.LJIILL()
            X.0LNm r0 = r0.R90()
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r2 = r0.feedDataContext()
            java.lang.Object r0 = r4.l0
            X.0LNJ r0 = (X.C0LNJ) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ
            if (r0 == 0) goto L7c
            java.lang.String r1 = r0.getAid()
        L76:
            java.lang.String r0 = "none"
            r2.LJIIJ(r1, r0)
            return r3
        L7c:
            r1 = r3
            goto L76
        L7e:
            r2 = 2131827418(0x7f111ada, float:1.9287748E38)
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS301S0200000_13.then$4(Y.AContinuationS301S0200000_13, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$2(Y.AContinuationS301S0200000_13 r22, bolts.Task r23) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS301S0200000_13.then$2(Y.AContinuationS301S0200000_13, bolts.Task):java.lang.Object");
    }

    public AContinuationS301S0200000_13(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
