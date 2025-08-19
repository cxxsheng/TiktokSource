package com.bytedance.android.live.profile.customview;

import X.C0WSB;
import X.C0XNL;
import X.C954880aqZ;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.ui.component.descriptioncomponent.mylive.ProfileTabsComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ProfileNestedScrollView extends NestedScrollView {
    public boolean a;
    public List<C0WSB> b;
    public View c;
    public View d;
    public OverScroller e;
    public Method f;
    public boolean g;

    public ProfileNestedScrollView() {
        throw null;
    }

    public final int getScrolledHeight() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
    }

    public final int getMaxScrollHeight() {
        if (this.c == null) {
            this.c = getChildAt(0);
        }
        if (this.d == null) {
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r8n);
        }
        View view = this.c;
        if (view == null) {
            ALogger.e("ProfileNestedScrollView", "getMaxScrollHeight, directChild is null");
            return 0;
        }
        View view2 = this.d;
        if (view2 == null) {
            ALogger.e("ProfileNestedScrollView", "getMaxScrollHeight, myLiveChild is null");
            return 0;
        }
        int height = view.getHeight() - view2.getHeight();
        int i = C954880aqZ.LJIIIZ;
        int iLJIIJ = height - UtilityKotlinExtentionsKt.LJIIJ(52);
        int i2 = ProfileTabsComponent.LJIIL;
        return iLJIIJ + UtilityKotlinExtentionsKt.LJIIJ(16);
    }

    public final void setMyLiveScroll(boolean z) {
        this.a = z;
    }

    public static String LJ(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return "";
                    }
                    return "MotionEvent.ACTION_CANCEL";
                }
                return "MotionEvent.ACTION_MOVE";
            }
            return "MotionEvent.ACTION_UP";
        }
        return "MotionEvent.ACTION_DOWN";
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean z;
        Object obj;
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.a) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        } else {
            int actionMasked = ev.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onInterceptTouchEvent, eventType = ");
                    sb.append(LJ(ev));
                    sb.append(", stop block scroll, reset ignoreCurrentSequence = false");
                    ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb));
                    this.g = false;
                }
            } else {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) >= getMaxScrollHeight()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onInterceptTouchEvent, eventType = ");
                    sb2.append(LJ(ev));
                    sb2.append(", block scroll, set ignoreCurrentSequence = true");
                    ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb2));
                    z = true;
                } else {
                    z = false;
                }
                this.g = z;
            }
            if (this.g) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onInterceptTouchEvent, eventType = ");
                sb3.append(LJ(ev));
                sb3.append(", ignoreCurrentSequence");
                ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb3));
                zOnInterceptTouchEvent = false;
            } else {
                if (ev.getActionMasked() == 0) {
                    try {
                        if (this.e == null) {
                            Field declaredField = NestedScrollView.class.getDeclaredField("mScroller");
                            if (declaredField != null) {
                                declaredField.setAccessible(true);
                            }
                            OverScroller overScroller = null;
                            if (declaredField == null) {
                                obj = null;
                            } else {
                                obj = declaredField.get(this);
                            }
                            if (obj instanceof OverScroller) {
                                overScroller = (OverScroller) obj;
                            }
                            this.e = overScroller;
                        }
                        if (this.f == null) {
                            Method declaredMethod = NestedScrollView.class.getDeclaredMethod("abortAnimatedScroll", new Class[0]);
                            this.f = declaredMethod;
                            if (declaredMethod != null) {
                                declaredMethod.setAccessible(true);
                            }
                        }
                        OverScroller overScroller2 = this.e;
                        if (overScroller2 == null || !overScroller2.isFinished()) {
                            ALogger.i("ProfileNestedScrollView", "setParentScrollerFinish set mScroller finish");
                            Method method = this.f;
                            if (method != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[0]);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.pr.cus12.ProfileNestedScrollView", "separ4scr7fin1", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.e("ProfileNestedScrollView", "setParentScrollerFinish error, " + th.getMessage());
                    }
                }
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
                if (ev.getActionMasked() == 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onInterceptTouchEvent, eventType = ");
                    sb4.append(LJ(ev));
                    sb4.append(", result = ");
                    sb4.append(zOnInterceptTouchEvent);
                    ALogger.e("ProfileNestedScrollView", StringBuilderCache.release(sb4));
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onInterceptTouchEvent, eventType = ");
                    sb5.append(LJ(ev));
                    sb5.append(", result = ");
                    sb5.append(zOnInterceptTouchEvent);
                    ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb5));
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.cus12.ProfileNestedScrollView", "com_bytedance_android_live_profile_customview_ProfileNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zOnTouchEvent = false;
        if (!this.a) {
            try {
                zOnTouchEvent = super.onTouchEvent(ev);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.cus12.ProfileNestedScrollView", "com_bytedance_android_live_profile_customview_ProfileNestedScrollView__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, (String) null);
            }
        } else {
            int actionMasked = ev.getActionMasked();
            boolean z = true;
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTouchEvent, eventType = ");
                    sb.append(LJ(ev));
                    sb.append(", stop block scroll, reset ignoreCurrentSequence = false");
                    ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb));
                    this.g = false;
                }
            } else {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) >= getMaxScrollHeight()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onTouchEvent, eventType = ");
                    sb2.append(LJ(ev));
                    sb2.append(", block scroll, set ignoreCurrentSequence = true");
                    ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb2));
                } else {
                    z = false;
                }
                this.g = z;
            }
            if (this.g) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onTouchEvent, eventType = ");
                sb3.append(LJ(ev));
                sb3.append(", ignoreCurrentSequence");
                ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb3));
            } else {
                try {
                    zOnTouchEvent = super.onTouchEvent(ev);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.pr.cus12.ProfileNestedScrollView", "com_bytedance_android_live_profile_customview_ProfileNestedScrollView__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    SafetyGuard.ensureNotReachHere(e2, (String) null);
                }
                if (ev.getActionMasked() == 0) {
                    ALogger.e("ProfileNestedScrollView", "onTouchEvent, eventType = " + LJ(ev) + ", result = " + zOnTouchEvent);
                } else {
                    ALogger.i("ProfileNestedScrollView", "onTouchEvent, eventType = " + LJ(ev) + ", result = " + zOnTouchEvent);
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.l.pr.cus12.ProfileNestedScrollView", "com_bytedance_android_live_profile_customview_ProfileNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileNestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.a) {
            return super.onStartNestedScroll(child, target, i, i2);
        }
        if ((i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        List<C0WSB> list = this.b;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((C0WSB) it.next()).LIZ(i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), getMaxScrollHeight());
            }
        }
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (!this.a) {
            super.onNestedPreScroll(target, i, i2, consumed, i3);
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        int maxScrollHeight = getMaxScrollHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNestedPreScroll, scrolled = ");
        sb.append(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
        sb.append(", maxScrollHeight = ");
        sb.append(maxScrollHeight);
        ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb));
        if (i2 > 0) {
            if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < maxScrollHeight) {
                int iMin = Math.min(i2, maxScrollHeight - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onNestedPreScroll, up, dy = ");
                sb2.append(i2);
                sb2.append(", canScroll = ");
                sb2.append(iMin);
                ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb2));
                smoothScrollBy(0, iMin);
                consumed[1] = iMin;
                return;
            }
            return;
        }
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= maxScrollHeight) {
            return;
        }
        int iMin2 = Math.min(Math.abs(i2), iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onNestedPreScroll, down, dy = ");
        sb3.append(i2);
        sb3.append(", canScroll = ");
        sb3.append(iMin2);
        ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb3));
        int i4 = -iMin2;
        smoothScrollBy(0, i4);
        consumed[1] = i4;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (!this.a) {
            super.onNestedScroll(target, i, i2, i3, i4, i5, consumed);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNestedScroll, dyConsumed = ");
        sb.append(i2);
        sb.append(", dyUnconsumed = ");
        sb.append(i4);
        ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb));
        if (i4 < 0 && (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) > 0) {
            int iMin = Math.min(Math.abs(i4), iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onNestedScroll, down, dyUnconsumed = ");
            sb2.append(i4);
            sb2.append(", canScroll = ");
            sb2.append(iMin);
            ALogger.i("ProfileNestedScrollView", StringBuilderCache.release(sb2));
            int i6 = -iMin;
            smoothScrollBy(0, i6);
            consumed[1] = i6;
        }
    }
}
