package X;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBar;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;

/* renamed from: X.1BTx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209781BTx {
    public final DoubleColorBallAnimationView LIZ;
    public final TextView LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final HashMap<String, WeakReference<AbstractC2209791BTy>> LJII = new HashMap<>();
    public WeakHashMap<Fragment, WeakReference<AbstractC2209791BTy>> LJIIIIZZ;

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(androidx.fragment.app.Fragment r4) {
        /*
            r3 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.HpTabLoadingRefreshStyleExperiment.LIZLLL()
            if (r0 == 0) goto L2b
            java.util.WeakHashMap<androidx.fragment.app.Fragment, java.lang.ref.WeakReference<X.1BTy>> r0 = r3.LJIIIIZZ
            if (r0 == 0) goto L49
            java.lang.Object r0 = r0.get(r4)
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            if (r0 == 0) goto L49
            java.lang.Object r2 = r0.get()
            X.1BTy r2 = (X.AbstractC2209791BTy) r2
        L18:
            if (r2 == 0) goto L27
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto L24
            r0 = 0
            r1.currentSelectTab(r0)
        L24:
            r2.LIZJ()
        L27:
            r3.LIZIZ(r2)
            return
        L2b:
            java.util.HashMap<java.lang.String, java.lang.ref.WeakReference<X.1BTy>> r1 = r3.LJII
            if (r4 != 0) goto L40
            java.lang.String r0 = "null"
        L31:
            java.lang.Object r0 = r1.get(r0)
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            if (r0 == 0) goto L49
            java.lang.Object r2 = r0.get()
            X.1BTy r2 = (X.AbstractC2209791BTy) r2
            goto L18
        L40:
            java.lang.Class r0 = r4.getClass()
            java.lang.String r0 = r0.getName()
            goto L31
        L49:
            r2 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2209781BTx.LIZ(androidx.fragment.app.Fragment):void");
    }

    public final void LIZIZ(AbstractC2209791BTy abstractC2209791BTy) {
        String strCurrentSelectTab;
        View view = this.LJ;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.LJ;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        View view3 = this.LJ;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
        }
        TextView textView = this.LIZIZ;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        Integer numValueOf = null;
        if (topTabAbility != null) {
            strCurrentSelectTab = topTabAbility.currentSelectTab(true);
        } else {
            strCurrentSelectTab = null;
        }
        C2209801BTz.LIZ(textView, strCurrentSelectTab);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetOperableViews: ");
        if (abstractC2209791BTy != null) {
            numValueOf = Integer.valueOf(abstractC2209791BTy.LIZJ);
        }
        sb.append(numValueOf);
        ALog.d("MSRPageChanged", StringBuilderCache.release(sb));
        if (abstractC2209791BTy != null && abstractC2209791BTy.LIZJ == 1) {
            return;
        }
        Integer num = this.LJFF;
        if (num != null) {
            int iIntValue = num.intValue();
            View view4 = this.LIZJ;
            if (view4 != null) {
                view4.setVisibility(iIntValue);
            }
            View view5 = this.LIZJ;
            if (view5 != null) {
                view5.setAlpha(1.0f);
            }
        }
        Integer num2 = this.LJI;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            View view6 = this.LIZLLL;
            if (view6 != null) {
                view6.setVisibility(iIntValue2);
            }
            View view7 = this.LIZLLL;
            if (view7 != null) {
                view7.setAlpha(1.0f);
            }
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LIZ;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.LIZJ();
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.LIZ;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.setVisibility(8);
        }
        TextView textView2 = this.LIZIZ;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public C2209781BTx(DoubleColorBallAnimationView doubleColorBallAnimationView, TextView textView, View view, View view2, MainTitleBar mainTitleBar, Integer num, Integer num2) {
        this.LIZ = doubleColorBallAnimationView;
        this.LIZIZ = textView;
        this.LIZJ = view;
        this.LIZLLL = view2;
        this.LJ = mainTitleBar;
        this.LJFF = num;
        this.LJI = num2;
    }
}
