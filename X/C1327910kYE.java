package X;

import Y.ARunnableS364S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.ugc.tools.view.widget.statusview.ButtonStyle;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.0kYE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327910kYE extends ScrollView implements InterfaceC1327940kYH, InterfaceC1327950kYI {
    public C1327920kYF a;
    public int b;
    public int c;
    public LinearLayout d;
    public StyleTextView e;
    public StyleTextView f;
    public StyleTextView g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f3189m;
    public boolean n;
    public View.OnClickListener o;
    public int p;
    public boolean q;
    public int r;
    public int s;

    public final void LIZ() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            if (i >= 0) {
                this.b = i;
            } else if (i != -2) {
            } else {
                throw new IllegalArgumentException("DmtDefaultView doesn't support layout_height set to WRAP_CONTENT!");
            }
        }
    }

    public final void LIZLLL() {
        StyleTextView styleTextView;
        StyleTextView styleTextView2 = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        this.e = styleTextView2;
        C1327920kYF c1327920kYF = this.a;
        if (c1327920kYF.LJFF) {
            styleTextView2.setText(c1327920kYF.LIZ);
        }
        C1327920kYF c1327920kYF2 = this.a;
        if (c1327920kYF2.LJII) {
            LinearLayout linearLayout = this.d;
            if (c1327920kYF2.LIZJ == ButtonStyle.SOLID) {
                styleTextView = new StyleTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120b5f));
            } else {
                styleTextView = new StyleTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120b5e));
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.l, this.k);
            layoutParams.gravity = 1;
            linearLayout.addView(styleTextView, layoutParams);
            styleTextView.setText(c1327920kYF2.LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextView, c1327920kYF2.LJ);
            this.g = styleTextView;
        }
        StyleTextView styleTextView3 = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        this.f = styleTextView3;
        C1327920kYF c1327920kYF3 = this.a;
        if (c1327920kYF3.LJI) {
            styleTextView3.setText(c1327920kYF3.LIZIZ);
        }
    }

    public final void LIZJ() {
        int i;
        LIZ();
        if (this.q) {
            this.b = C706770RhA.LJI(getContext()) - this.s;
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
            this.r = iArr[1];
        }
        C1327920kYF c1327920kYF = this.a;
        if (c1327920kYF != null && (i = this.b) >= this.h) {
            if (c1327920kYF.LJFF) {
                int i2 = (int) ((i * 0.3f) + 0.5f);
                if (this.q) {
                    i2 -= this.r;
                }
                LJI(i2, this.e);
                if (this.a.LJII) {
                    int iLIZIZ = (((((this.b - i2) - LIZIZ(this.e)) - this.i) - LIZIZ(this.f)) - this.k) - this.j;
                    if (this.q) {
                        iLIZIZ -= this.r;
                    }
                    setButtonMargin(iLIZIZ);
                }
            } else {
                int i3 = (int) ((i * 0.3f) + 0.5f);
                if (this.q) {
                    i3 -= this.r;
                }
                LJI(i3, this.f);
            }
            StyleTextView styleTextView = this.f;
            if (styleTextView != null) {
                styleTextView.requestLayout();
            }
        }
    }

    public final void LJ() {
        LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        setScrollY(0);
        if (this.q) {
            this.b = C706770RhA.LJI(getContext()) - this.s;
        }
        C1327920kYF c1327920kYF = this.a;
        if (c1327920kYF != null && this.b >= this.h) {
            if (c1327920kYF.LJFF) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d371c, this, true);
                this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.layout_parent);
                LIZLLL();
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3719, this, true);
                this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.layout_parent);
                StyleTextView styleTextView = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
                this.f = styleTextView;
                C1327920kYF c1327920kYF2 = this.a;
                if (c1327920kYF2.LJI) {
                    styleTextView.setText(c1327920kYF2.LIZIZ);
                }
            }
            this.d.addView(new Space(getContext()), new LinearLayout.LayoutParams(-1, this.j));
            View.OnClickListener onClickListener = this.o;
            if (onClickListener != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, onClickListener);
            }
            this.n = true;
            LJFF();
            if (ViewCompat.getLayoutDirection(this) == 1) {
                setLayoutDirection(0);
                this.d.setLayoutDirection(1);
            }
            LIZJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF() {
        int i;
        int color;
        int i2;
        int color2;
        int color3;
        int color4;
        if (this.d == null || this.a == null) {
            return;
        }
        Resources resources = getResources();
        StyleTextView styleTextView = this.e;
        if (styleTextView != null) {
            if (this.p == 0) {
                color4 = ResourcesCompat.getColor(resources, R.color.__res_0x7f061c2f, null);
            } else {
                color4 = ResourcesCompat.getColor(resources, R.color.__res_0x7f061c2e, null);
            }
            styleTextView.setTextColor(color4);
        }
        StyleTextView styleTextView2 = this.f;
        if (styleTextView2 != null) {
            if (this.p == 0) {
                color3 = ResourcesCompat.getColor(resources, R.color.__res_0x7f061c33, null);
            } else {
                color3 = ResourcesCompat.getColor(resources, R.color.__res_0x7f061c32, null);
            }
            styleTextView2.setTextColor(color3);
        }
        StyleTextView styleTextView3 = this.g;
        if (styleTextView3 != 0) {
            if (styleTextView3 instanceof C2191708bY) {
                ((C2191708bY) styleTextView3).onColorModeChange(this.p);
                return;
            }
            if (this.a.LIZJ == ButtonStyle.SOLID) {
                if (this.p == 0) {
                    i2 = R.drawable.__res_0x7f085eef;
                } else {
                    i2 = R.drawable.__res_0x7f085eee;
                }
                styleTextView3.setBackgroundResource(i2);
                if (this.p == 0) {
                    color2 = ResourcesCompat.getColor(resources, R.color.__res_0x7f061c2a, null);
                } else {
                    color2 = ResourcesCompat.getColor(resources, R.color.__res_0x7f061c29, null);
                }
                styleTextView3.setTextColor(color2);
                return;
            }
            if (this.p == 0) {
                i = R.drawable.__res_0x7f085ef1;
            } else {
                i = R.drawable.__res_0x7f085eeb;
            }
            styleTextView3.setBackgroundResource(i);
            if (this.p == 0) {
                color = ResourcesCompat.getColor(resources, R.color.__res_0x7f061c2f, null);
            } else {
                color = ResourcesCompat.getColor(resources, R.color.__res_0x7f061c2e, null);
            }
            styleTextView3.setTextColor(color);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // X.InterfaceC1327940kYH
    public final void onColorModeChange(int i) {
        if (this.p != i) {
            this.p = i;
            LJFF();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.o = onClickListener;
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, onClickListener);
        }
    }

    public final int LIZIZ(StyleTextView styleTextView) {
        styleTextView.measure(View.MeasureSpec.makeMeasureSpec(this.c - (this.f3189m * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        return styleTextView.getMeasuredHeight();
    }

    @Override // X.InterfaceC1327950kYI
    public void setUseScreenHeight(int i) {
        this.q = true;
        this.s = i;
        if (this.a != null) {
            if (this.n) {
                LIZJ();
            } else {
                LJ();
            }
        }
    }

    private void setButtonMargin(int i) {
        int i2 = this.j;
        if (i < i2) {
            LJI(i2, this.g);
            return;
        }
        int i3 = (int) ((this.b * 0.2f) + 0.5f);
        if (i3 < i2) {
            LJI(i, this.g);
            return;
        }
        int i4 = i - (i3 - i2);
        if (i4 > i2) {
            LJI(i4, this.g);
        } else {
            LJI(i2, this.g);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.sta92.AVDefaultView", "com_ss_android_ugc_tools_view_widget_statusview_AVDefaultView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1327910kYE(Context context) throws Resources.NotFoundException {
        super(context, null, 0);
        this.p = 1;
        LIZ();
        Resources resources = getContext().getResources();
        this.h = resources.getDimensionPixelSize(R.dimen.__res_0x7f070148);
        resources.getDimensionPixelSize(R.dimen.__res_0x7f070158);
        this.i = resources.getDimensionPixelSize(R.dimen.__res_0x7f070141);
        this.j = resources.getDimensionPixelSize(R.dimen.__res_0x7f070149);
        this.l = resources.getDimensionPixelSize(R.dimen.__res_0x7f07013f);
        this.k = resources.getDimensionPixelSize(R.dimen.__res_0x7f07012e);
        resources.getDimensionPixelSize(R.dimen.__res_0x7f07013d);
        this.f3189m = resources.getDimensionPixelSize(R.dimen.__res_0x7f07016f);
        resources.getDimensionPixelSize(R.dimen.__res_0x7f070145);
    }

    public void setStatus(C1327920kYF c1327920kYF) {
        if (c1327920kYF == null) {
            return;
        }
        this.a = c1327920kYF;
        if (!c1327920kYF.LJII || (c1327920kYF.LJFF && c1327920kYF.LJI)) {
            if (c1327920kYF.LJFF) {
                if (!TextUtils.isEmpty(c1327920kYF.LIZ)) {
                    if (!this.a.LJI) {
                        throw new IllegalArgumentException("title text must have a description!");
                    }
                } else {
                    throw new IllegalArgumentException("title text should not be empty String!");
                }
            } else if (c1327920kYF.LJI) {
                if (!TextUtils.isEmpty(c1327920kYF.LIZIZ)) {
                    this.a.getClass();
                } else {
                    throw new IllegalArgumentException("desc text should not be empty String!");
                }
            }
            this.n = false;
            if (this.b > 0) {
                LJ();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("button must with title and description!");
    }

    public static void LJI(int i, View view) {
        ((LinearLayout.LayoutParams) view.getLayoutParams()).topMargin = i;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.b != i2 || this.c != i) {
            this.c = i;
            this.b = i2;
            LinearLayout linearLayout = this.d;
            if (linearLayout == null) {
                if (this.a != null) {
                    if (this.n) {
                        LIZJ();
                        return;
                    } else {
                        LJ();
                        return;
                    }
                }
                return;
            }
            TimonTransmit.android_view_View_post(linearLayout, new ARunnableS364S0100000_28(this, 39));
        }
    }
}
