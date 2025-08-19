package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.views.statusview.ButtonStyle;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kY9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327860kY9 extends ScrollView {
    public C1327870kYA a;
    public int b;
    public int c;
    public LinearLayout d;
    public ImageView e;
    public TextView f;
    public TextView g;
    public View h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f3187m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3188t;
    public View.OnClickListener u;
    public boolean v;

    public final void LIZIZ() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            if (i >= 0) {
                this.b = i;
            } else {
                if (i != -2) {
                    return;
                }
                "DmtDefaultView doesn't support layout_height set to WRAP_CONTENT!".toString();
                throw new IllegalArgumentException("DmtDefaultView doesn't support layout_height set to WRAP_CONTENT!");
            }
        }
    }

    public final String getDescString() {
        TextView textView = this.g;
        if (textView == null) {
            return "";
        }
        CharSequence text = null;
        if (textView.getText() == null) {
            return "";
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            text = textView2.getText();
        }
        return String.valueOf(text);
    }

    public final void LIZLLL() {
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v93);
        C1327870kYA c1327870kYA = this.a;
        if (c1327870kYA == null) {
            Intrinsics.throwNpe();
        }
        if (c1327870kYA.LJIIIIZZ) {
            TextView textView = this.g;
            if (textView != null) {
                C1327870kYA c1327870kYA2 = this.a;
                if (c1327870kYA2 == null) {
                    Intrinsics.throwNpe();
                }
                textView.setText(c1327870kYA2.LIZJ);
            }
            C1327870kYA c1327870kYA3 = this.a;
            if (c1327870kYA3 == null) {
                Intrinsics.throwNpe();
            }
            c1327870kYA3.getClass();
        }
    }

    public final String getButtonString() {
        CharSequence text;
        View view = this.h;
        if (view != null) {
            if (view instanceof C1045103w6) {
                return ((C1045103w6) view).getTextString();
            }
            if (!(view instanceof TextView) || (text = ((TextView) view).getText()) == null) {
                return "";
            }
            return text.toString();
        }
        return "";
    }

    public final void LJ() {
        int i;
        LIZIZ();
        C1327870kYA c1327870kYA = this.a;
        if (c1327870kYA == null || (i = this.b) < this.i) {
            return;
        }
        if (c1327870kYA.LJI) {
            int i2 = (int) ((i * 0.2f) + 0.5f);
            LJII(i2, this.e);
            C1327870kYA c1327870kYA2 = this.a;
            if (c1327870kYA2 == null) {
                Intrinsics.throwNpe();
            }
            if (c1327870kYA2.LJIIIZ) {
                C1327870kYA c1327870kYA3 = this.a;
                if (c1327870kYA3 == null) {
                    Intrinsics.throwNpe();
                }
                c1327870kYA3.getClass();
                setButtonMargin((((((((this.b - i2) - this.r) - this.j) - LIZJ(this.f)) - this.k) - LIZJ(this.g)) - this.f3187m) - this.l);
            }
        } else if (c1327870kYA.LJII) {
            int i3 = (int) ((this.b * 0.3f) + 0.5f);
            LJII(i3, this.f);
            C1327870kYA c1327870kYA4 = this.a;
            if (c1327870kYA4 == null) {
                Intrinsics.throwNpe();
            }
            if (c1327870kYA4.LJIIIZ) {
                setButtonMargin((((((this.b - i3) - LIZJ(this.f)) - this.k) - LIZJ(this.g)) - this.f3187m) - this.l);
            }
        } else {
            LJII((int) ((this.b * 0.3f) + 0.5f), this.g);
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.requestLayout();
        }
    }

    public final void LJFF() {
        TextView textView;
        String str;
        TextView textView2;
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        C1327870kYA c1327870kYA = this.a;
        if (c1327870kYA == null) {
            Intrinsics.throwNpe();
        }
        if (c1327870kYA.LJII && (textView2 = this.f) != null) {
            C1327870kYA c1327870kYA2 = this.a;
            if (c1327870kYA2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setText(c1327870kYA2.LIZIZ);
        }
        C1327870kYA c1327870kYA3 = this.a;
        if (c1327870kYA3 == null) {
            Intrinsics.throwNpe();
        }
        if (c1327870kYA3.LJIIIZ) {
            C1327870kYA c1327870kYA4 = this.a;
            LinearLayout linearLayout = this.d;
            TextView textView3 = null;
            View.OnClickListener onClickListener = null;
            textView3 = null;
            if (c1327870kYA4 != null && c1327870kYA4.LJIIIZ) {
                if (c1327870kYA4.LIZLLL == ButtonStyle.SOLID) {
                    textView = new TextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f12071f));
                } else {
                    textView = new TextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f12071e));
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.n, this.f3187m);
                layoutParams.gravity = 1;
                if (linearLayout == null) {
                    Intrinsics.throwNpe();
                }
                linearLayout.addView(textView, layoutParams);
                if (c1327870kYA4 != null) {
                    str = c1327870kYA4.LJ;
                } else {
                    str = null;
                }
                textView.setText(str);
                if (c1327870kYA4 != null) {
                    onClickListener = c1327870kYA4.LJFF;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, onClickListener);
                textView3 = textView;
            }
            this.h = textView3;
        }
        LIZLLL();
    }

    public final void LJI() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        int i;
        LIZIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        setScrollY(0);
        C1327870kYA c1327870kYA = this.a;
        if (c1327870kYA != null && this.b >= this.i) {
            if (c1327870kYA.LJI) {
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                C1541080q63.LIZ(context, R.layout.__res_0x7f0d2ce9, this, true);
                this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.layout_parent);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v9t);
                this.e = imageView;
                if (imageView != null) {
                    Context context2 = getContext();
                    C1327870kYA c1327870kYA2 = this.a;
                    if (c1327870kYA2 != null) {
                        i = c1327870kYA2.LIZ;
                    } else {
                        i = 0;
                    }
                    imageView.setImageDrawable(ContextCompat.getDrawable(context2, i));
                }
                LJFF();
                C1327870kYA c1327870kYA3 = this.a;
                if (c1327870kYA3 != null) {
                    c1327870kYA3.getClass();
                }
                LIZ(this.d);
            } else if (c1327870kYA.LJII) {
                Context context3 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                C1541080q63.LIZ(context3, R.layout.__res_0x7f0d2ce8, this, true);
                this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.layout_parent);
                LJFF();
                LIZ(this.d);
            } else {
                Context context4 = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                C1541080q63.LIZ(context4, R.layout.__res_0x7f0d2ce7, this, true);
                this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.layout_parent);
                LIZLLL();
                LIZ(this.d);
            }
            View.OnClickListener onClickListener = this.u;
            if (onClickListener != null && (linearLayout2 = this.d) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, onClickListener);
            }
            this.s = true;
            if (this.v && (linearLayout = this.d) != null) {
                linearLayout.setVisibility(4);
            }
            boolean z = this.f3188t;
            this.f3188t = z;
            if (z) {
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(0);
                }
                TextView textView2 = this.g;
                if (textView2 != null) {
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06025c));
                }
                View view = this.h;
                if (view != null && (view instanceof TextView)) {
                    C1327870kYA c1327870kYA4 = this.a;
                    if (c1327870kYA4 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (c1327870kYA4.LIZLLL == ButtonStyle.SOLID) {
                        View view2 = this.h;
                        if (view2 == null) {
                            Intrinsics.throwNpe();
                        }
                        view2.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0852d3));
                    } else {
                        View view3 = this.h;
                        if (view3 == null) {
                            Intrinsics.throwNpe();
                        }
                        view3.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0852d2));
                    }
                    if (this.a != null) {
                        View view4 = this.h;
                        if (view4 != null) {
                            ((TextView) view4).setTextColor(0);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
                        }
                    }
                }
            }
            if (ViewCompat.getLayoutDirection(this) == 1) {
                setLayoutDirection(0);
                LinearLayout linearLayout3 = this.d;
                if (linearLayout3 == null) {
                    Intrinsics.throwNpe();
                }
                linearLayout3.setLayoutDirection(1);
            }
            LJ();
        }
    }

    public final void setSupportDelayVisible(boolean z) {
        this.v = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.u = onClickListener;
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this.u);
        }
    }

    public final void LIZ(LinearLayout linearLayout) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.l);
        Space space = new Space(getContext());
        if (linearLayout == null) {
            Intrinsics.throwNpe();
        }
        linearLayout.addView(space, layoutParams);
    }

    public final int LIZJ(TextView textView) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.c - (this.q * 2), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        if (textView == null) {
            return 0;
        }
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        return textView.getMeasuredHeight();
    }

    private final void setButtonMargin(int i) {
        int i2 = this.l;
        if (i < i2) {
            LJII(i2, this.h);
            return;
        }
        int i3 = (int) ((this.b * 0.2f) + 0.5f);
        if (i3 < i2) {
            LJII(i, this.h);
            return;
        }
        int i4 = i - (i3 - i2);
        if (i4 > i2) {
            LJII(i4, this.h);
        } else {
            LJII(i2, this.h);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.vie3.sta92.RifleDefaultView", "com_bytedance_ies_android_rifle_views_statusview_RifleDefaultView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1327860kY9(Context context) {
        super(context, null, 0);
        LIZIZ();
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        Resources resources = context2.getResources();
        this.i = resources.getDimensionPixelSize(R.dimen.__res_0x7f070341);
        this.j = resources.getDimensionPixelSize(R.dimen.__res_0x7f070344);
        this.k = resources.getDimensionPixelSize(R.dimen.__res_0x7f070338);
        this.l = resources.getDimensionPixelSize(R.dimen.__res_0x7f070342);
        this.n = resources.getDimensionPixelSize(R.dimen.__res_0x7f070336);
        this.f3187m = resources.getDimensionPixelSize(R.dimen.__res_0x7f070333);
        this.o = resources.getDimensionPixelSize(R.dimen.__res_0x7f070339);
        this.p = resources.getDimensionPixelSize(R.dimen.__res_0x7f070334);
        this.q = resources.getDimensionPixelSize(R.dimen.__res_0x7f070590);
        this.r = resources.getDimensionPixelSize(R.dimen.__res_0x7f07033c);
    }

    public void setStatus(C1327870kYA c1327870kYA) {
        this.a = c1327870kYA;
        if (c1327870kYA != null) {
            if (!c1327870kYA.LJIIIZ || (c1327870kYA.LJII && c1327870kYA.LJIIIIZZ)) {
                c1327870kYA.getClass();
            } else {
                "button must with title and description!".toString();
                throw new IllegalArgumentException("button must with title and description!");
            }
        }
        C1327870kYA c1327870kYA2 = this.a;
        if (c1327870kYA2 != null) {
            if (c1327870kYA2.LJII) {
                if (!(!TextUtils.isEmpty(c1327870kYA2.LIZIZ))) {
                    "title text should not be empty String!".toString();
                    throw new IllegalArgumentException("title text should not be empty String!");
                }
            } else if (c1327870kYA2.LJIIIIZZ) {
                if (!TextUtils.isEmpty(c1327870kYA2.LIZJ)) {
                    C1327870kYA c1327870kYA3 = this.a;
                    if (c1327870kYA3 == null || c1327870kYA3.LJI) {
                        "desc text should only have itself!".toString();
                        throw new IllegalArgumentException("desc text should only have itself!");
                    }
                } else {
                    "desc text should not be empty String!".toString();
                    throw new IllegalArgumentException("desc text should not be empty String!");
                }
            }
        }
        this.s = false;
        if (this.b > 0) {
            LJI();
        }
    }

    public static void LJII(int i, View view) {
        if (view == null) {
            Intrinsics.throwNpe();
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            ((LinearLayout.LayoutParams) layoutParams).topMargin = i;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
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
                    if (this.s) {
                        LJ();
                        return;
                    } else {
                        LJI();
                        return;
                    }
                }
                return;
            }
            TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.0kYB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1327860kY9 c1327860kY9 = this.a;
                    if (c1327860kY9.a != null) {
                        if (c1327860kY9.s) {
                            c1327860kY9.LJ();
                        } else {
                            c1327860kY9.LJI();
                        }
                    }
                }
            });
        }
    }
}
