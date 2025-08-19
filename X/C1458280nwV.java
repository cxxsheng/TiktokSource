package X;

import Y.AUListenerS29S0101000_30;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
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

/* renamed from: X.0nwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458280nwV extends ViewPager2.OnPageChangeCallback implements TabLayout.OnTabSelectedListener {
    public final ViewPager2 a;
    public final TabLayout b;
    public final List<InterfaceC1458260nwT> c;
    public int d;
    public int e;
    public MenuType f;
    public Function1<? super MenuType, Unit> g;

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        LIZIZ(i);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
        this.d = this.e;
        this.e = i;
    }

    public final void LIZIZ(int i) {
        TabLayout.Tab tabAt;
        if (i != this.b.getSelectedTabPosition() && i < this.b.getTabCount() && (tabAt = this.b.getTabAt(i)) != null) {
            tabAt.select();
        }
        if (this.a.getCurrentItem() != i) {
            int currentItem = this.a.getCurrentItem();
            final ALambdaS174S0101000_30 aLambdaS174S0101000_30 = new ALambdaS174S0101000_30(this, i, 1);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS29S0101000_30(currentItem, this, 2));
            valueAnimatorOfFloat.setDuration(100L);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03ZU
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    aLambdaS174S0101000_30.invoke();
                }
            });
            valueAnimatorOfFloat.start();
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
            textView2.setTextAppearance(this.b.getContext(), R.style.__res_0x7f120c09);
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
        int tabCount = this.b.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            if (Intrinsics.areEqual(this.b.getTabAt(i), tab)) {
                LIZIZ(i);
                C1456350ntO.LIZIZ(this.c.get(this.b.getSelectedTabPosition()).getType());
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
            textView2.setTextAppearance(this.b.getContext(), R.style.__res_0x7f120c08);
        }
        if (tab != null) {
            customView3 = tab.getCustomView();
        }
        if ((customView3 instanceof TextView) && (textView = (TextView) customView3) != null) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }

    public C1458280nwV(ViewPager2 viewPager, TabLayout tabLayout, List<InterfaceC1458260nwT> list) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(list, "list");
        this.a = viewPager;
        this.b = tabLayout;
        this.c = list;
        this.f = MenuType.UNKNOWN;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        boolean z = true;
        if (this.e == 2 && this.d != 1) {
            z = false;
        }
        this.b.setScrollPosition(i, f, z);
    }
}
