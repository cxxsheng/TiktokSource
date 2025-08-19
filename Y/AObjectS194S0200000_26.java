package Y;

import X.C1165090gJc;
import X.C1165300gJx;
import X.C1351240l9r;
import X.C888640Ymp;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes20.dex */
public class AObjectS194S0200000_26 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$0(AObjectS194S0200000_26 aObjectS194S0200000_26, Object obj) throws JSONException {
        C1351240l9r.vV((C1351240l9r) aObjectS194S0200000_26.l0, (View) aObjectS194S0200000_26.l1);
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS194S0200000_26 aObjectS194S0200000_26, Object obj) {
        final BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment = (BaseDiscoveryAndSearchFragment) aObjectS194S0200000_26.l0;
        final ImageView imageView = (ImageView) aObjectS194S0200000_26.l1;
        CallScope callScope = (CallScope) obj;
        baseDiscoveryAndSearchFragment.getClass();
        callScope.on(6, new Runnable() { // from class: X.03qH
            @Override // java.lang.Runnable
            public final void run() {
                Drawable drawable;
                BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment2 = baseDiscoveryAndSearchFragment;
                ImageView imageView2 = imageView;
                baseDiscoveryAndSearchFragment2.getClass();
                Integer numValueOf = Integer.valueOf(R.color.__res_0x7f060198);
                if (imageView2 != null && (drawable = ContextCompat.getDrawable(imageView2.getContext(), R.drawable.__res_0x7f082d8c)) != null) {
                    if (numValueOf == null) {
                        imageView2.setImageDrawable(drawable);
                    } else {
                        DrawableCompat.wrap(drawable);
                        Drawable drawableMutate = drawable.mutate();
                        DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView2.getContext(), numValueOf.intValue()));
                        imageView2.setImageDrawable(drawableMutate);
                    }
                }
                ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                if (layoutParams == null) {
                    ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams((int) UIUtils.dip2Px(imageView2.getContext(), 24.0f), (int) UIUtils.dip2Px(imageView2.getContext(), 24.0f));
                    layoutParams3.startToStart = R.id.w4q;
                    layoutParams3.topToTop = R.id.w4q;
                    layoutParams3.bottomToBottom = R.id.w4q;
                    layoutParams3.endToStart = R.id.et_search_kw;
                    layoutParams2 = layoutParams3;
                }
                layoutParams2.height = (int) UIUtils.dip2Px(imageView2.getContext(), 16.0f);
                layoutParams2.width = (int) UIUtils.dip2Px(imageView2.getContext(), 16.0f);
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.leftMargin = (int) TypedValue.applyDimension(1, 12.0f, imageView2.getContext().getResources().getDisplayMetrics());
                    marginLayoutParams.rightMargin = (int) TypedValue.applyDimension(1, 6.0f, imageView2.getContext().getResources().getDisplayMetrics());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.0gIK
            @Override // java.lang.Runnable
            public final void run() {
                BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment2 = baseDiscoveryAndSearchFragment;
                ImageView imageView2 = imageView;
                baseDiscoveryAndSearchFragment2.getClass();
                BaseDiscoveryAndSearchFragment.yW(imageView2, R.drawable.__res_0x7f085653);
            }
        });
    }

    public static final Object invoke$1(AObjectS194S0200000_26 aObjectS194S0200000_26, Object obj) {
        C1165090gJc c1165090gJc = (C1165090gJc) aObjectS194S0200000_26.l0;
        View view = (View) aObjectS194S0200000_26.l1;
        Map map = (Map) obj;
        if (c1165090gJc.g.LJI() != null) {
            map.put("recommend_word_id", c1165090gJc.g.LJI().getId());
        }
        map.put("recommend_word_session_id", C888640Ymp.LIZ((FragmentActivity) view.getContext()).c);
        return null;
    }

    public static final Object invoke$4(AObjectS194S0200000_26 aObjectS194S0200000_26, Object obj) {
        C1165300gJx c1165300gJx = (C1165300gJx) aObjectS194S0200000_26.l0;
        View view = (View) aObjectS194S0200000_26.l1;
        Map map = (Map) obj;
        if (c1165300gJx.f.LJI() != null) {
            map.put("recommend_word_id", c1165300gJx.f.LJI().getId());
        }
        map.put("recommend_word_session_id", C888640Ymp.LIZ((FragmentActivity) view.getContext()).c);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$3(Y.AObjectS194S0200000_26 r4, java.lang.Object r5) {
        /*
            java.lang.Object r3 = r4.l0
            X.0gau r3 = (X.C1175810gau) r3
            java.lang.Object r4 = r4.l1
            com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout r4 = (com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout) r4
            android.view.MotionEvent r5 = (android.view.MotionEvent) r5
            int r0 = X.C1175810gau.P0
            r3.getClass()
            if (r5 == 0) goto L56
            int r0 = r5.getAction()
            r2 = 1
            if (r0 != 0) goto L1b
            r4.setEnableGesture(r2)
        L1b:
            androidx.fragment.app.FragmentActivity r1 = r3.getActivity()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.activity.SearchResultActivity
            if (r0 == 0) goto L59
            com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity r1 = (com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity) r1
            boolean r0 = r1.swipeBackPriority()
            if (r0 == 0) goto L59
            com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout r0 = r1.X3()
            if (r0 == 0) goto L59
            com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout r0 = r1.X3()
            r0.onTouchEvent(r5)
        L38:
            int r0 = r5.getAction()
            if (r0 == r2) goto L45
            int r1 = r5.getAction()
            r0 = 3
            if (r1 != r0) goto L56
        L45:
            com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel r0 = r3.H
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.Zk1()
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.helper.ambient.TabInfo r0 = (com.ss.android.ugc.aweme.helper.ambient.TabInfo) r0
            int r0 = r0.LIZ
            r3.dW(r4, r0)
        L56:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L59:
            r4.onTouchEvent(r5)
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS194S0200000_26.invoke$3(Y.AObjectS194S0200000_26, java.lang.Object):java.lang.Object");
    }

    public AObjectS194S0200000_26(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
