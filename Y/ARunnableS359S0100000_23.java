package Y;

import X.AbstractC1017700cTt;
import X.AbstractC1022640cbr;
import X.AbstractC1023460cdB;
import X.AbstractC1970207gv;
import X.AbstractC673860QOn;
import X.C0QLV;
import X.C0XH9;
import X.C1004220c89;
import X.C1008660cFJ;
import X.C1012670cLm;
import X.C179500fm;
import X.C20234413zf;
import X.C673850QOm;
import X.C862290XlQ;
import X.C870200XyB;
import X.C963130b3s;
import X.C969010bDM;
import X.C994460bsP;
import X.InterfaceC1017790cU2;
import X.InterfaceC928370a9o;
import X.RunnableC1004130c80;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.view.ViewLeakChecker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.ViewLeakReporterAB;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;

/* loaded from: classes17.dex */
public class ARunnableS359S0100000_23 implements Runnable {
    public final int $t;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$8(ARunnableS359S0100000_23 aRunnableS359S0100000_23) {
        EventBusWrapper.post((C994460bsP) aRunnableS359S0100000_23.l0);
    }

    public static final void run$2(ARunnableS359S0100000_23 aRunnableS359S0100000_23) {
        ((AbstractC1017700cTt) aRunnableS359S0100000_23.l0).G.LIZLLL();
    }

    public static final void run$1(ARunnableS359S0100000_23 aRunnableS359S0100000_23) {
        C20234413zf c20234413zf = (C20234413zf) aRunnableS359S0100000_23.l0;
        int i = C20234413zf.Z;
        c20234413zf.WV(((AbstractC1023460cdB) c20234413zf.r.getModel()).getItems().size());
    }

    public static final void run$5(ARunnableS359S0100000_23 aRunnableS359S0100000_23) {
        C1012670cLm c1012670cLm = (C1012670cLm) aRunnableS359S0100000_23.l0;
        int height = c1012670cLm.f2797t.getHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c1012670cLm.d.getLayoutParams();
        layoutParams.topMargin = height;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1012670cLm.d, layoutParams);
    }

    public static final void run$6(ARunnableS359S0100000_23 aRunnableS359S0100000_23) {
        C1008660cFJ c1008660cFJ = (C1008660cFJ) aRunnableS359S0100000_23.l0;
        if (c1008660cFJ.isViewValid()) {
            ((ViewGroup.MarginLayoutParams) c1008660cFJ.o.getLayoutParams()).bottomMargin = -c1008660cFJ.n.getHeight();
        }
    }

    public static final void run$9(ARunnableS359S0100000_23 aRunnableS359S0100000_23) {
        ((C0XH9) ((C1004220c89) aRunnableS359S0100000_23.l0).mView).showLoading();
        C994460bsP c994460bsP = new C994460bsP();
        c994460bsP.LIZLLL = false;
        EventBusWrapper.post(c994460bsP);
    }

    public static final void run$7(ARunnableS359S0100000_23 aRunnableS359S0100000_23) {
        C1008660cFJ c1008660cFJ = (C1008660cFJ) aRunnableS359S0100000_23.l0;
        if (c1008660cFJ.l != null) {
            Rect rect = new Rect();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(c1008660cFJ.l, rect);
            rect.right = (int) (rect.right + UIUtils.dip2Px(c1008660cFJ.getContext(), 20.0f));
            ((View) c1008660cFJ.l.getParent()).setTouchDelegate(new TouchDelegate(rect, c1008660cFJ.l));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$0(ARunnableS359S0100000_23 aRunnableS359S0100000_23) {
        C20234413zf c20234413zf = (C20234413zf) aRunnableS359S0100000_23.l0;
        int i = C20234413zf.Z;
        c20234413zf.getClass();
        try {
            if (((FeedFetchPresenter) c20234413zf.r).getModel() != 0 && ((AbstractC1022640cbr) ((FeedFetchPresenter) c20234413zf.r).getModel()).getItems() != null) {
                c20234413zf.WV(((AbstractC1022640cbr) ((FeedFetchPresenter) c20234413zf.r).getModel()).getItems().size());
            } else {
                c20234413zf.WV(0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.fee21", "lamfai16", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$10(ARunnableS359S0100000_23 aRunnableS359S0100000_23) {
        RunnableC1004130c80 runnableC1004130c80 = (RunnableC1004130c80) aRunnableS359S0100000_23.l0;
        T t2 = runnableC1004130c80.c.mModel;
        if (t2 != 0 && ((AbstractC1023460cdB) t2).getItems() != null && ((AbstractC1023460cdB) runnableC1004130c80.c.mModel).getItems().size() < 5) {
            C1004220c89 c1004220c89 = runnableC1004130c80.c;
            if (!c1004220c89.e) {
                K k = c1004220c89.mView;
                if ((k instanceof NearbyFullScreenFragmentPanel) && (((AbstractC1970207gv) k).getFragment() instanceof InterfaceC928370a9o)) {
                    C1004220c89 c1004220c892 = runnableC1004130c80.c;
                    c1004220c892.mModel.mIsLoading = false;
                    ((InterfaceC928370a9o) ((AbstractC1970207gv) c1004220c892.mView).getFragment()).onLoadMore();
                    runnableC1004130c80.c.l = true;
                }
            }
        }
        runnableC1004130c80.c.LJJJLIIL("no_data_refresh_success");
        runnableC1004130c80.c.i = false;
    }

    public static final void run$4(ARunnableS359S0100000_23 aRunnableS359S0100000_23) {
        C969010bDM c969010bDM = (C969010bDM) aRunnableS359S0100000_23.l0;
        c969010bDM.getClass();
        try {
            ViewLeakChecker viewLeakChecker = c969010bDM.LIZIZ;
            Lazy lazy = ViewLeakReporterAB.LIZIZ;
            viewLeakChecker.setLeakTimeThreshold(((C963130b3s) lazy.getValue()).LIZJ());
            c969010bDM.LIZIZ.setIncludeNotAttached(((C963130b3s) lazy.getValue()).LIZIZ());
            c969010bDM.LIZIZ.setSampleRate(((C963130b3s) lazy.getValue()).LJ());
            c969010bDM.LIZIZ.checkLeakedViews();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.v.ViewLeakChecker", "lambda$stop$0", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final void run$3(ARunnableS359S0100000_23 aRunnableS359S0100000_23) {
        InterfaceC1017790cU2 inflater = ((C0QLV) aRunnableS359S0100000_23.l0).getInflater();
        if (inflater instanceof AbstractC673860QOn) {
            C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
            c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3226, 1);
            if (C179500fm.LIZ) {
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30ee, 1);
            }
            c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3069, 2);
            c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3047, 6);
            Collection collectionLIZ = SearchInternal.LIZ(false);
            Iterator it = collectionLIZ.iterator();
            while (it.hasNext()) {
                c673850QOmLJ.LIZ(((Integer) it.next()).intValue(), 1);
            }
            ArrayList arrayList = (ArrayList) C870200XyB.LIZ();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                c673850QOmLJ.LIZ(((Integer) it2.next()).intValue(), 1);
            }
            c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30fd, 1);
            if (C179500fm.LIZ) {
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d311d, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30d5, 2);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30d7, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2f25, 3);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3138, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3123, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30c3, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3085, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3075, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d308b, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30c3, 2);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3085, 2);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3075, 2);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3037, 3);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3088, 3);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d307a, 3);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30a1, 2);
            }
            Iterator it3 = collectionLIZ.iterator();
            while (it3.hasNext()) {
                c673850QOmLJ.LIZ(((Integer) it3.next()).intValue(), 1);
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                c673850QOmLJ.LIZ(((Integer) it4.next()).intValue(), 1);
            }
            if (C179500fm.LIZ) {
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d305b, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d305c, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d305d, 1);
            }
            if (MixMultiColumnExperiment.LIZIZ) {
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30bb, 4);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30bc, 4);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30a9, 4);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30aa, 4);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30ab, 2);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3186, 4);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3177, 2);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30a7, 2);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30a8, 2);
            }
            if (C862290XlQ.LIZ) {
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30fd, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3105, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d320b, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3169, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d318d, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3168, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d318f, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30dc, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d30e5, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d11a4, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d1180, 1);
                c673850QOmLJ.LIZ(R.layout.__res_0x7f0d11a1, 1);
            }
            c673850QOmLJ.LIZIZ();
        }
    }

    public ARunnableS359S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
