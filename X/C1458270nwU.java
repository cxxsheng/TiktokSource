package X;

import Y.AUListenerS29S0101000_30;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS174S0101000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0nwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458270nwU implements TabLayout.OnTabSelectedListener {
    public final TabLayout a;
    public final List<InterfaceC1458260nwT> b;
    public MenuType c;
    public Function1<? super MenuType, Unit> d;
    public int e;

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    public final void LIZ(int i) {
        TabLayout.Tab tabAt;
        if (i != this.a.getSelectedTabPosition() && i < this.a.getTabCount() && (tabAt = this.a.getTabAt(i)) != null) {
            tabAt.select();
        }
        final int i2 = this.e;
        if (i2 != i) {
            final ALambdaS174S0101000_30 aLambdaS174S0101000_30 = new ALambdaS174S0101000_30(this, i, 0);
            if (i2 >= 0 && i2 < this.b.size()) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS29S0101000_30(i2, this, 0));
                valueAnimatorOfFloat.setDuration(100L);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0nwX
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.b.get(i2).getRootView().setVisibility(8);
                        aLambdaS174S0101000_30.invoke();
                    }
                });
                valueAnimatorOfFloat.start();
            } else {
                aLambdaS174S0101000_30.invoke();
            }
            this.e = i;
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
        View customView;
        CharSequence text;
        View customView2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("un selected ");
        View customView3 = null;
        if (tab != null) {
            customView = tab.getCustomView();
        } else {
            customView = null;
        }
        if ((customView instanceof TextView) && (textView3 = (TextView) customView) != null) {
            text = textView3.getText();
        } else {
            text = null;
        }
        sb.append((Object) text);
        FloatWindowDebugLog.LIZIZ("onTabSelected", StringBuilderCache.release(sb));
        if (tab != null) {
            customView2 = tab.getCustomView();
        } else {
            customView2 = null;
        }
        if ((customView2 instanceof TextView) && (textView2 = (TextView) customView2) != null) {
            textView2.setTextAppearance(this.a.getContext(), R.style.__res_0x7f120c09);
        }
        if (tab != null) {
            customView3 = tab.getCustomView();
        }
        if ((customView3 instanceof TextView) && (textView = (TextView) customView3) != null) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        View customView;
        CharSequence text;
        View customView2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        if (tab != null) {
            tab.select();
        }
        int tabCount = this.a.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            if (Intrinsics.areEqual(this.a.getTabAt(i), tab)) {
                LIZ(i);
                C1456350ntO.LIZIZ(this.b.get(this.e).getType());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("selected ");
                sb.append(i);
                FloatWindowDebugLog.LIZIZ("onTabSelected", StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("selected ");
        View customView3 = null;
        if (tab != null) {
            customView = tab.getCustomView();
        } else {
            customView = null;
        }
        if ((customView instanceof TextView) && (textView3 = (TextView) customView) != null) {
            text = textView3.getText();
        } else {
            text = null;
        }
        sb2.append((Object) text);
        FloatWindowDebugLog.LIZIZ("onTabSelected", StringBuilderCache.release(sb2));
        if (tab != null) {
            customView2 = tab.getCustomView();
        } else {
            customView2 = null;
        }
        if ((customView2 instanceof TextView) && (textView2 = (TextView) customView2) != null) {
            textView2.setTextAppearance(this.a.getContext(), R.style.__res_0x7f120c08);
        }
        if (tab != null) {
            customView3 = tab.getCustomView();
        }
        if ((customView3 instanceof TextView) && (textView = (TextView) customView3) != null) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    public C1458270nwU(TabLayout tabLayout, List<InterfaceC1458260nwT> list) {
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(list, "list");
        this.a = tabLayout;
        this.b = list;
        this.c = MenuType.UNKNOWN;
    }
}
