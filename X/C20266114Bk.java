package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS977S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.14Bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20266114Bk extends C20265814Bh {
    public final C20266314Bm d = new AbstractC1321470kNq<Aweme>() { // from class: X.14Bm
        @Override // X.AbstractC1321470kNq
        public final void LIZ(Aweme aweme) {
            InterfaceC2178808Yt interfaceC2178808Yt;
            InterfaceC2178708Ys interfaceC2178708YsLIZLLL;
            Aweme aweme2;
            Aweme data = aweme;
            Intrinsics.checkNotNullParameter(data, "data");
            QModel qModel = this.a.b;
            if ((qModel instanceof InterfaceC2178808Yt) && (interfaceC2178808Yt = (InterfaceC2178808Yt) qModel) != null && (interfaceC2178708YsLIZLLL = interfaceC2178808Yt.LIZLLL()) != null && (aweme2 = interfaceC2178708YsLIZLLL.getAweme()) != null && Intrinsics.areEqual(data.getAid(), aweme2.getAid())) {
                View view = this.a.getView();
                final C20266114Bk c20266114Bk = this.a;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.14Bo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DiggAnimationView diggAnimationView;
                        C20266114Bk c20266114Bk2 = c20266114Bk;
                        C1062680deR value = c20266114Bk2.U().al1().getValue();
                        Boolean boolValueOf = null;
                        if (value != null) {
                            boolValueOf = Boolean.valueOf(value.LIZIZ);
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            C1341530kuC c1341530kuCV = c20266114Bk2.V();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("has digg state: ");
                            sb.append(boolValueOf);
                            C1341530kuC.LIZJ(c1341530kuCV, "Story2DiggActionPresent", StringBuilderCache.release(sb));
                            return;
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                            C1341530kuC c1341530kuCV2 = c20266114Bk2.V();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handle digg state: ");
                            sb2.append(boolValueOf);
                            C1341530kuC.LIZJ(c1341530kuCV2, "Story2DiggActionPresent", StringBuilderCache.release(sb2));
                            View view2 = c20266114Bk2.getQuery().find(R.id.f55).view();
                            if ((view2 instanceof DiggAnimationView) && (diggAnimationView = (DiggAnimationView) view2) != null) {
                                diggAnimationView.LJ(diggAnimationView, true);
                            }
                            c20266114Bk2.U().Yk1(c20266114Bk2.getQContext().activity(), "click_like", new ALambdaS977S0100000_40(c20266114Bk2, 20));
                            return;
                        }
                        C1341530kuC c1341530kuCV3 = c20266114Bk2.V();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("unknow digg state: ");
                        sb3.append(boolValueOf);
                        C1341530kuC.LIZJ(c1341530kuCV3, "Story2DiggActionPresent", StringBuilderCache.release(sb3));
                    }
                });
            }
        }
    };
    public final C20265914Bi e = new InterfaceC20267514By() { // from class: X.14Bi
        @Override // X.InterfaceC20267514By
        public final void LIZIZ(DiggAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
        }

        @Override // X.InterfaceC20267514By
        public final void LJII(DiggAction action) {
            InterfaceC2178808Yt interfaceC2178808Yt;
            InterfaceC2178708Ys interfaceC2178708YsLIZLLL;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(action, "action");
            QModel qModel = this.LIZ.b;
            if ((qModel instanceof InterfaceC2178808Yt) && (interfaceC2178808Yt = (InterfaceC2178808Yt) qModel) != null && (interfaceC2178708YsLIZLLL = interfaceC2178808Yt.LIZLLL()) != null && (aweme = interfaceC2178708YsLIZLLL.getAweme()) != null) {
                this.LIZ.Z(aweme, action);
            }
        }

        @Override // X.InterfaceC20267514By
        public final void LIZLLL(Aweme aweme, DiggAction diggAction) {
            C14A5.LJI(aweme, diggAction);
        }

        @Override // X.InterfaceC20267514By
        public final void LJFF(Aweme aweme, DiggAction diggAction) {
            C14A5.LJFF(aweme, diggAction);
        }

        @Override // X.InterfaceC20267514By
        public final void LJIIIIZZ(Aweme aweme, DiggAction diggAction) {
            C14A5.LIZIZ(aweme, diggAction);
        }

        @Override // X.InterfaceC20267514By
        public final void LIZ(Aweme aweme, DiggAction diggAction, Throwable th) {
            C14A5.LJ(aweme, diggAction);
        }

        @Override // X.InterfaceC20267514By
        public final void LJ(Aweme aweme, DiggAction action, Throwable th) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(action, "action");
            C20266114Bk c20266114Bk = this.LIZ;
            DiggAction diggAction = DiggAction.DIGG;
            if (action == diggAction) {
                diggAction = DiggAction.UNDIGG;
            }
            c20266114Bk.Z(aweme, diggAction);
        }

        @Override // X.InterfaceC20267514By
        public final void LIZJ(Aweme aweme, DiggAction diggAction, EventJsonBuilder eventJsonBuilder, String str, String str2) {
            C14A5.LIZLLL(aweme, diggAction, eventJsonBuilder, str, str2);
        }

        @Override // X.InterfaceC20267514By
        public final void LJI(Aweme aweme, DiggAction diggAction, LikeVideoEvent likeVideoEvent, String str, String str2) {
            C14A5.LIZJ(aweme, diggAction, likeVideoEvent, str, str2);
        }
    };

    @Override // X.C20265814Bh
    public final InterfaceC20267514By T() {
        return this.e;
    }

    public final QLiveData<Aweme> Y() {
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment == null || !C1044620dBJ.LJJJJJ(fragment)) {
            return null;
        }
        return ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).B;
    }

    @Override // X.C20265814Bh
    public final void X(QModel model, InterfaceC1666690tMe diggParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
        super.X(model, diggParams);
        QLiveData<Aweme> qLiveDataY = Y();
        if (qLiveDataY != null) {
            qLiveDataY.removeObserver(this.d);
        }
    }

    @Override // X.C20265814Bh
    public final void W(QModel model, InterfaceC1666690tMe diggParams) {
        QLiveData<Aweme> qLiveDataY;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
        System.currentTimeMillis();
        super.W(model, diggParams);
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment != null && (qLiveDataY = Y()) != null) {
            qLiveDataY.observe(fragment, this.d);
        }
    }

    public final void Z(Aweme aweme, DiggAction diggAction) {
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment != null && C1044620dBJ.LJJJJJ(fragment)) {
            QLiveData<C1074500dxV> qLiveData = ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).z4;
            if (diggAction == DiggAction.DIGG) {
                qLiveData.postValue(new C1074500dxV(true, aweme.getAid()));
            } else {
                qLiveData.postValue(new C1074500dxV(false, aweme.getAid()));
            }
        }
    }
}
