package X;

import Y.ARunnableS364S0100000_28;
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
import com.bytedance.android.sif.views.statusview.ButtonStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kY5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327820kY5 extends ScrollView {
    public C1327830kY6 a;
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
    public int f3185m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3186t;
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

    public final void LIZLLL() {
        CharSequence charSequence;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ybo);
        this.g = textView;
        C1327830kY6 c1327830kY6 = this.a;
        if (c1327830kY6 != null && c1327830kY6.LJIIIIZZ && textView != null) {
            if (c1327830kY6 != null) {
                charSequence = c1327830kY6.LIZJ;
            } else {
                charSequence = null;
            }
            textView.setText(charSequence);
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

    public final String getButtonString() {
        View view = this.h;
        if (view != null) {
            if (view instanceof C1045003w5) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.sif.views.statusview.SifIconButton");
                return ((C1045003w5) view).getTextString();
            }
            if (view instanceof TextView) {
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                CharSequence text = ((TextView) view).getText();
                if (text == null) {
                    return "";
                }
                return text.toString();
            }
        }
        return "";
    }

    public final void LJ() {
        int i;
        boolean z;
        boolean z2;
        LIZIZ();
        C1327830kY6 c1327830kY6 = this.a;
        if (c1327830kY6 == null || (i = this.b) < this.i) {
            return;
        }
        if (c1327830kY6.LJI) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = (int) ((i * 0.2f) + 0.5f);
            LJII(i2, this.e);
            C1327830kY6 c1327830kY62 = this.a;
            if (c1327830kY62 != null && c1327830kY62.LJIIIZ) {
                c1327830kY62.getClass();
                setButtonMargin((((((((this.b - i2) - this.r) - this.j) - LIZJ(this.f)) - this.k) - LIZJ(this.g)) - this.f3185m) - this.l);
            }
        } else {
            if (c1327830kY6.LJII) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                int i3 = (int) ((i * 0.3f) + 0.5f);
                LJII(i3, this.f);
                C1327830kY6 c1327830kY63 = this.a;
                if (c1327830kY63 != null && c1327830kY63.LJIIIZ) {
                    setButtonMargin((((((this.b - i3) - LIZJ(this.f)) - this.k) - LIZJ(this.g)) - this.f3185m) - this.l);
                }
            } else {
                LJII((int) ((i * 0.3f) + 0.5f), this.g);
            }
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.requestLayout();
        }
    }

    public final void LJFF() {
        boolean z;
        CharSequence charSequence;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        this.f = textView;
        C1327830kY6 c1327830kY6 = this.a;
        if (c1327830kY6 != null && c1327830kY6.LJII) {
            z = true;
        } else {
            z = false;
        }
        TextView textView2 = null;
        if (z && textView != null) {
            if (c1327830kY6 != null) {
                charSequence = c1327830kY6.LIZIZ;
            } else {
                charSequence = null;
            }
            textView.setText(charSequence);
        }
        C1327830kY6 c1327830kY62 = this.a;
        if (c1327830kY62 != null && c1327830kY62.LJIIIZ) {
            LinearLayout linearLayout = this.d;
            if (c1327830kY62 != null && c1327830kY62.LJIIIZ) {
                if (c1327830kY62.LIZLLL == ButtonStyle.SOLID) {
                    textView2 = new TextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f12071f));
                } else {
                    textView2 = new TextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f12071e));
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.n, this.f3185m);
                layoutParams.gravity = 1;
                textView2.setText(c1327830kY62.LJ);
                textView2.setGravity(17);
                textView2.setTextColor(-1);
                textView2.setBackgroundResource(R.drawable.__res_0x7f085ba5);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, c1327830kY62.LJFF);
                if (linearLayout != null) {
                    linearLayout.addView(textView2, layoutParams);
                }
            }
            this.h = textView2;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        LIZLLL();
    }

    public final void LJI() {
        boolean z;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        int i;
        LIZIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        setScrollY(0);
        C1327830kY6 c1327830kY6 = this.a;
        if (c1327830kY6 != null && this.b >= this.i) {
            if (c1327830kY6.LJI) {
                z = true;
            } else {
                z = false;
            }
            ButtonStyle buttonStyle = null;
            if (z) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                C1542350q86.LIZ(context, R.layout.__res_0x7f0d350a, this, true);
                this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.layout_parent);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ybe);
                this.e = imageView;
                if (imageView != null) {
                    Context context2 = getContext();
                    C1327830kY6 c1327830kY62 = this.a;
                    if (c1327830kY62 != null) {
                        i = c1327830kY62.LIZ;
                    } else {
                        i = 0;
                    }
                    imageView.setImageDrawable(ContextCompat.getDrawable(context2, i));
                }
                LJFF();
                C1327830kY6 c1327830kY63 = this.a;
                if (c1327830kY63 != null) {
                    c1327830kY63.getClass();
                }
                LIZ(this.d);
            } else if (c1327830kY6.LJII) {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                C1542350q86.LIZ(context3, R.layout.__res_0x7f0d3509, this, true);
                this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.layout_parent);
                LJFF();
                LIZ(this.d);
            } else {
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "context");
                C1542350q86.LIZ(context4, R.layout.__res_0x7f0d3508, this, true);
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
            boolean z2 = this.f3186t;
            this.f3186t = z2;
            if (z2) {
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(0);
                }
                TextView textView2 = this.g;
                if (textView2 != null) {
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06026a));
                }
                View view = this.h;
                if (view != null && (view instanceof TextView)) {
                    C1327830kY6 c1327830kY64 = this.a;
                    if (c1327830kY64 != null) {
                        buttonStyle = c1327830kY64.LIZLLL;
                    }
                    if (buttonStyle == ButtonStyle.SOLID) {
                        view.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f085ba5));
                    } else {
                        view.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f085ba4));
                    }
                    if (this.a != null) {
                        View view2 = this.h;
                        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
                        ((TextView) view2).setTextColor(0);
                    }
                }
            }
            if (ViewCompat.getLayoutDirection(this) == 1) {
                setLayoutDirection(0);
                LinearLayout linearLayout3 = this.d;
                if (linearLayout3 != null) {
                    linearLayout3.setLayoutDirection(1);
                }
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, onClickListener);
        }
    }

    public final void LIZ(LinearLayout linearLayout) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.l);
        Space space = new Space(getContext());
        if (linearLayout != null) {
            linearLayout.addView(space, layoutParams);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sif.vie3.sta92.SifDefaultView", "com_bytedance_android_sif_views_statusview_SifDefaultView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1327820kY5(Context context) {
        new LinkedHashMap();
        super(context, null, 0);
        LIZIZ();
        Resources resources = getContext().getResources();
        this.i = resources.getDimensionPixelSize(R.dimen.__res_0x7f070341);
        this.j = resources.getDimensionPixelSize(R.dimen.__res_0x7f070344);
        this.k = resources.getDimensionPixelSize(R.dimen.__res_0x7f070338);
        this.l = resources.getDimensionPixelSize(R.dimen.__res_0x7f070342);
        this.n = resources.getDimensionPixelSize(R.dimen.__res_0x7f070336);
        this.f3185m = resources.getDimensionPixelSize(R.dimen.__res_0x7f070333);
        this.o = resources.getDimensionPixelSize(R.dimen.__res_0x7f070339);
        this.p = resources.getDimensionPixelSize(R.dimen.__res_0x7f070334);
        this.q = resources.getDimensionPixelSize(R.dimen.__res_0x7f070590);
        this.r = resources.getDimensionPixelSize(R.dimen.__res_0x7f07033c);
    }

    public void setStatus(C1327830kY6 status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.a = status;
        if (status.LJIIIZ && (!status.LJII || !status.LJIIIIZZ)) {
            "button must with title and description!".toString();
            throw new IllegalArgumentException("button must with title and description!");
        }
        status.getClass();
        C1327830kY6 c1327830kY6 = this.a;
        if (c1327830kY6 != null) {
            if (c1327830kY6.LJII) {
                if (!(!TextUtils.isEmpty(c1327830kY6.LIZIZ))) {
                    "title text should not be empty String!".toString();
                    throw new IllegalArgumentException("title text should not be empty String!");
                }
            } else if (c1327830kY6.LJIIIIZZ) {
                if (!TextUtils.isEmpty(c1327830kY6.LIZJ)) {
                    C1327830kY6 c1327830kY62 = this.a;
                    if (c1327830kY62 == null || c1327830kY62.LJI) {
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
        ViewGroup.LayoutParams layoutParams;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = i;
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
            TimonTransmit.android_view_View_post(linearLayout, new ARunnableS364S0100000_28(this, 40));
        }
    }
}
