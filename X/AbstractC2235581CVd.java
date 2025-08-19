package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.ViewOffsetBehavior;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2235581CVd<T extends AppBarLayout> extends CoordinatorLayout {
    public boolean a;
    public int b;
    public boolean c;
    public T d;
    public CollapsingToolbarLayout e;
    public Toolbar f;

    public abstract int getLayoutIntRes();

    public abstract void setScrollEnable(boolean z);

    public final T getAppBarLayout() {
        return this.d;
    }

    public final CollapsingToolbarLayout getCollapsingToolbarLayout() {
        return this.e;
    }

    public final Toolbar getFoldToolBar() {
        return this.f;
    }

    public final T getMAppBarLayout() {
        return this.d;
    }

    public final CollapsingToolbarLayout getMCollapsingToolbarLayout() {
        return this.e;
    }

    public final Toolbar getMFoldToolBar() {
        return this.f;
    }

    public final int getMInitScrollFlag() {
        return this.b;
    }

    public final boolean getMScrollEnable() {
        return this.a;
    }

    public final void setCompatContainerPopup(boolean z) {
        this.c = z;
    }

    public final void setMInitScrollFlag(int i) {
        this.b = i;
    }

    public final void setMScrollEnable(boolean z) {
        this.a = z;
    }

    public final void setMAppBarLayout(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.d = t2;
    }

    public final void setMCollapsingToolbarLayout(CollapsingToolbarLayout collapsingToolbarLayout) {
        Intrinsics.checkNotNullParameter(collapsingToolbarLayout, "<set-?>");
        this.e = collapsingToolbarLayout;
    }

    public final void setMFoldToolBar(Toolbar toolbar) {
        Intrinsics.checkNotNullParameter(toolbar, "<set-?>");
        this.f = toolbar;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.FoldToolbarLayout", "com_bytedance_ies_xelement_viewpager_FoldToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        if (layoutParams != null) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (this.c && (behavior instanceof AppBarLayout.Behavior)) {
                ViewOffsetBehavior viewOffsetBehavior = (ViewOffsetBehavior) behavior;
                if (viewOffsetBehavior.getTopAndBottomOffset() >= 0) {
                    if (i > 0) {
                        if (viewOffsetBehavior.getTopAndBottomOffset() == 0) {
                            return true;
                        }
                    } else if (i < 0 && viewOffsetBehavior.getTopAndBottomOffset() == 0) {
                        return false;
                    }
                    return super.canScrollVertically(i);
                }
                return true;
            }
            return super.canScrollVertically(i);
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
    }

    public AbstractC2235581CVd(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.a = true;
        if (context instanceof LynxContext) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("context is: ");
            sb.append(((ContextWrapper) context).getBaseContext());
            LLog.i("FoldToolbarLayout", StringBuilderCache.release(sb));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutIntRes(), this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a06);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.app_bar_layout)");
        this.d = (T) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d5i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.collapsing_toolbar_layout)");
        this.e = (CollapsingToolbarLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5au_res_0x7f0acb1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.x_fold_toolbar)");
        this.f = (Toolbar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        if (layoutParams instanceof AppBarLayout.LayoutParams) {
            this.b = ((AppBarLayout.LayoutParams) layoutParams).getScrollFlags();
        }
    }
}
