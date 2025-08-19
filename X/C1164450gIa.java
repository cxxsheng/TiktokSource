package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS23S0201000_26;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.search.halfscreen.DisplayUtils;
import com.ss.android.ugc.aweme.search.halfscreen.ViewStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0gIa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164450gIa implements InterfaceC1164460gIb {
    public GestureDetector LIZ;
    public GestureDetectorOnGestureListenerC1164470gIc LIZIZ;
    public FrameLayout LIZJ;
    public View LIZLLL;
    public View LJ;
    public int LJFF;
    public float LJI = 0.3f;
    public FragmentActivity LJII;
    public C1163440gGx LJIIIIZZ;
    public SearchIntermediateViewModel LJIIIZ;
    public boolean LJIIJ;

    public final void LJ() {
        FragmentActivity fragmentActivity = this.LJII;
        if (fragmentActivity != null) {
            fragmentActivity.overridePendingTransition(R.anim.__res_0x7f0102a4, R.anim.__res_0x7f0102a5);
        }
    }

    @Override // X.InterfaceC1164460gIb
    public final boolean LIZ() {
        ViewStatus viewStatusYk1;
        C1163440gGx c1163440gGx = this.LJIIIIZZ;
        if (c1163440gGx != null) {
            viewStatusYk1 = c1163440gGx.Yk1();
        } else {
            viewStatusYk1 = null;
        }
        if (viewStatusYk1 != ViewStatus.EXPANDED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1164460gIb
    public final void LIZIZ(float f) {
        ViewStatus viewStatusYk1;
        float f2 = this.LJI * this.LJFF;
        if (f <= 0.0f) {
            float fAbs = Math.abs(f);
            if (fAbs >= f2) {
                LJFF(0);
                return;
            }
            LJFF((int) (f2 - fAbs));
        }
        C1163440gGx c1163440gGx = this.LJIIIIZZ;
        if (c1163440gGx != null) {
            viewStatusYk1 = c1163440gGx.Yk1();
        } else {
            viewStatusYk1 = null;
        }
        if (viewStatusYk1 != ViewStatus.EXPANDED && f > 0.0f) {
            LJFF((int) (f2 + f));
        }
    }

    public final void LJFF(int i) {
        ViewStatus status;
        FrameLayout frameLayout = this.LIZJ;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
        }
        View view = this.LIZLLL;
        if (view != null) {
            view.getLayoutParams().height = i;
        }
        C1163440gGx c1163440gGx = this.LJIIIIZZ;
        if (c1163440gGx != null) {
            if (i <= 0) {
                status = ViewStatus.EXPANDED;
            } else {
                status = ViewStatus.COLLAPSED;
            }
            Intrinsics.checkNotNullParameter(status, "status");
            c1163440gGx.a.setValue(status);
        }
    }

    public final boolean LIZLLL(MotionEvent motionEvent) {
        Boolean boolValueOf;
        Integer numValueOf;
        ViewStatus viewStatusYk1;
        int i;
        ViewStatus viewStatusYk12 = null;
        if (motionEvent != null) {
            GestureDetector gestureDetector = this.LIZ;
            if (gestureDetector != null) {
                boolValueOf = Boolean.valueOf(gestureDetector.onTouchEvent(motionEvent));
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                EventBusWrapper.post(new C0Z07(null));
                return true;
            }
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && numValueOf.intValue() == 1) {
                C1163440gGx c1163440gGx = this.LJIIIIZZ;
                if (c1163440gGx != null) {
                    viewStatusYk1 = c1163440gGx.Yk1();
                } else {
                    viewStatusYk1 = null;
                }
                if (viewStatusYk1 != ViewStatus.EXPANDED) {
                    FrameLayout frameLayout = this.LIZJ;
                    if (frameLayout != null) {
                        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        i = ((FrameLayout.LayoutParams) layoutParams).topMargin;
                    } else {
                        i = 0;
                    }
                    float f = this.LJI * this.LJFF;
                    C1163440gGx c1163440gGx2 = this.LJIIIIZZ;
                    if (c1163440gGx2 != null) {
                        viewStatusYk12 = c1163440gGx2.Yk1();
                    }
                    if (viewStatusYk12 != ViewStatus.COLLAPSED || i != ((int) f)) {
                        float f2 = i;
                        int i2 = this.LJFF;
                        float f3 = i2;
                        if (f2 <= 0.15f * f3) {
                            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                            valueAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.46d, 0.0d, 0.18d, 1.0d));
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS23S0201000_26(i, booleanRef, this, 4));
                            valueAnimatorOfFloat.setDuration(260L);
                            valueAnimatorOfFloat.start();
                            return true;
                        }
                        if (f2 <= f) {
                            LJFF((int) f);
                            return true;
                        }
                        float f4 = f3 * 0.5f;
                        if (f2 < f4) {
                            LJFF((int) f);
                            return true;
                        }
                        if (f2 >= f4) {
                            LJFF(i2);
                            FragmentActivity fragmentActivity = this.LJII;
                            if (fragmentActivity != null) {
                                fragmentActivity.finish();
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0gIc] */
    public final void LIZJ(Bundle bundle, FragmentActivity activity, FrameLayout frameLayout, View view, View view2, Function0 setStatusBarColor) {
        ViewStatus viewStatusYk1;
        NextLiveData<Integer> nextLiveDataYl1;
        MutableLiveData<ViewStatus> mutableLiveData;
        ViewStatus status;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(setStatusBarColor, "setStatusBarColor");
        this.LJIIIIZZ = (C1163440gGx) ViewModelProviders.of(activity).get(C1163440gGx.class);
        SearchIntermediateViewModel.Companion.getClass();
        this.LJIIIZ = SearchIntermediateViewModel.Companion.LIZIZ(activity);
        if (bundle != null) {
            int i = bundle.getInt("half_screen_page_status");
            C1163440gGx c1163440gGx = this.LJIIIIZZ;
            if (c1163440gGx != null) {
                if (i == 0) {
                    status = ViewStatus.EXPANDED;
                } else {
                    status = ViewStatus.COLLAPSED;
                }
                Intrinsics.checkNotNullParameter(status, "status");
                c1163440gGx.a.setValue(status);
            }
        }
        this.LJII = activity;
        this.LIZJ = frameLayout;
        this.LJ = view;
        this.LIZLLL = view2;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3695));
        }
        FrameLayout frameLayout2 = this.LIZJ;
        if (frameLayout2 != null) {
            C0YN2.LJIIJ(frameLayout2, 16, true, true, false, false);
        }
        DisplayUtils.ScreenType screenType = DisplayUtils.LIZ;
        int iLIZ = DisplayUtils.LIZ(this.LJII);
        this.LJFF = iLIZ;
        final int i2 = (int) (iLIZ * this.LJI);
        this.LIZIZ = new GestureDetector.OnGestureListener(this, i2) { // from class: X.0gIc
            public final InterfaceC1164460gIb a;
            public final int b;
            public boolean c;
            public boolean d;

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.d) {
                    return true;
                }
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                boolean z;
                Intrinsics.checkNotNullParameter(e, "e");
                this.d = false;
                if (e.getY() >= this.b) {
                    z = true;
                } else {
                    z = false;
                }
                this.c = z;
                return false;
            }

            {
                this.a = this;
                this.b = i2;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                InterfaceC1164460gIb interfaceC1164460gIb;
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (!this.c) {
                    this.d = false;
                    return false;
                }
                InterfaceC1164460gIb interfaceC1164460gIb2 = this.a;
                if (interfaceC1164460gIb2 != null && !interfaceC1164460gIb2.LIZ()) {
                    this.d = false;
                    return false;
                }
                if (motionEvent != null) {
                    Float fValueOf = Float.valueOf(e2.getY() - motionEvent.getY());
                    Float fValueOf2 = Float.valueOf(e2.getX() - motionEvent.getX());
                    if (fValueOf2 != null) {
                        float fFloatValue = fValueOf2.floatValue();
                        if (fValueOf != null) {
                            if (Math.abs(fFloatValue) >= Math.abs(fValueOf.floatValue())) {
                                if (!this.d) {
                                    return false;
                                }
                                return true;
                            }
                            fValueOf.floatValue();
                            interfaceC1164460gIb = this.a;
                            if (interfaceC1164460gIb != null && interfaceC1164460gIb.LIZ()) {
                                this.d = true;
                                interfaceC1164460gIb.LIZIZ(fValueOf.floatValue());
                                return true;
                            }
                        }
                    } else if (fValueOf != null) {
                        fValueOf.floatValue();
                        interfaceC1164460gIb = this.a;
                        if (interfaceC1164460gIb != null) {
                            this.d = true;
                            interfaceC1164460gIb.LIZIZ(fValueOf.floatValue());
                            return true;
                        }
                    }
                }
                return false;
            }
        };
        FragmentActivity fragmentActivity = this.LJII;
        GestureDetectorOnGestureListenerC1164470gIc gestureDetectorOnGestureListenerC1164470gIc = this.LIZIZ;
        Intrinsics.checkNotNull(gestureDetectorOnGestureListenerC1164470gIc);
        this.LIZ = new GestureDetector(fragmentActivity, gestureDetectorOnGestureListenerC1164470gIc);
        C1163440gGx c1163440gGx2 = this.LJIIIIZZ;
        if (c1163440gGx2 != null) {
            viewStatusYk1 = c1163440gGx2.Yk1();
        } else {
            viewStatusYk1 = null;
        }
        if (viewStatusYk1 == ViewStatus.EXPANDED) {
            LJFF(0);
            this.LJIIJ = true;
            setStatusBarColor.invoke();
        } else {
            StatusBarUtils.setTransparent(this.LJII);
            LJFF((int) (this.LJI * this.LJFF));
        }
        FragmentActivity fragmentActivity2 = this.LJII;
        if (fragmentActivity2 != null) {
            C1163440gGx c1163440gGx3 = this.LJIIIIZZ;
            if (c1163440gGx3 != null && (mutableLiveData = c1163440gGx3.a) != null) {
                mutableLiveData.observe(fragmentActivity2, new C1322304zi(new ALambdaS499S0200000_26(this, (C1164450gIa) setStatusBarColor, (Function0<Unit>) 85)));
            }
            SearchIntermediateViewModel searchIntermediateViewModel = this.LJIIIZ;
            if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null) {
                nextLiveDataYl1.observe(fragmentActivity2, new C1322304zi(new ALambdaS910S0100000_26(this, 537)));
            }
        }
    }
}
