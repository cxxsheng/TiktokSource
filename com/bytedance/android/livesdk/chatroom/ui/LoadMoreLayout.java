package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import X.InterfaceC1597470rZ0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LoadMoreLayout extends LinearLayout implements NestedScrollingParent2 {
    public final NestedScrollingParentHelper a;
    public InterfaceC1597470rZ0 b;
    public View c;
    public final int[] d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;

    public final void setEnableLoadMore(boolean z) {
        this.g = z;
    }

    public final void setFootView(View footView) {
        Intrinsics.checkNotNullParameter(footView, "footView");
        this.c = footView;
    }

    public final void setLoadMoreCallback(InterfaceC1597470rZ0 loadMoreCallback) {
        Intrinsics.checkNotNullParameter(loadMoreCallback, "loadMoreCallback");
        this.b = loadMoreCallback;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.LoadMoreLayout", "com_bytedance_android_livesdk_chatroom_ui_LoadMoreLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadMoreLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new int[2];
        this.g = true;
        this.a = new NestedScrollingParentHelper(this);
    }

    public final void LIZ(int i, int i2) {
        InterfaceC1597470rZ0 interfaceC1597470rZ0;
        if (!this.i) {
            InterfaceC1597470rZ0 interfaceC1597470rZ02 = this.b;
            if (interfaceC1597470rZ02 != null) {
                interfaceC1597470rZ02.LIZ();
            }
            this.i = true;
        }
        View view = this.c;
        if (view != null) {
            if (this.e) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i2 >= view.getMeasuredHeight()) {
                    return;
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i2 <= 0) {
                    i2 = -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                }
                this.f = false;
                scrollBy(0, i2);
                invalidate();
                return;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i2 >= view.getMeasuredHeight()) {
                i2 = view.getMeasuredHeight() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                if (!this.f && (interfaceC1597470rZ0 = this.b) != null) {
                    interfaceC1597470rZ0.LIZJ();
                }
                this.f = true;
            } else if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i2 < 0) {
                i2 = -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            }
            scrollBy(0, i2);
            invalidate();
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        View view;
        Intrinsics.checkNotNullParameter(target, "target");
        boolean z = this.f;
        this.e = z;
        if (z && !this.h && (view = this.c) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) == view.getMeasuredHeight()) {
            this.h = true;
            InterfaceC1597470rZ0 interfaceC1597470rZ0 = this.b;
            if (interfaceC1597470rZ0 != null) {
                interfaceC1597470rZ0.onLoading();
            }
        } else {
            this.e = false;
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0 && !this.e) {
                LIZ(0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            }
            InterfaceC1597470rZ0 interfaceC1597470rZ02 = this.b;
            if (interfaceC1597470rZ02 != null) {
                interfaceC1597470rZ02.LIZIZ();
            }
        }
        this.i = false;
        NestedScrollingParentHelper nestedScrollingParentHelper = this.a;
        if (nestedScrollingParentHelper != null) {
            nestedScrollingParentHelper.onStopNestedScroll(target);
        }
        stopNestedScroll();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        NestedScrollingParentHelper nestedScrollingParentHelper = this.a;
        if (nestedScrollingParentHelper != null) {
            nestedScrollingParentHelper.onNestedScrollAccepted(child, target, i, i2);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.g && i2 == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i2 < 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0) {
            LIZ(i, i2);
            consumed[1] = i2;
        } else {
            dispatchNestedPreScroll(i, i2, consumed, this.d);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (i2 == 0 && i4 > 0) {
            LIZ(i3, i4);
        } else {
            dispatchNestedScroll(i, i2, i3, i4, this.d);
        }
    }
}
