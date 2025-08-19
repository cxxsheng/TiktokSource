package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.GlobalProxyLancet;
import com.bytedance.dux.push.DuxPush;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0X1P, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X1P {
    public static final int LJIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIILIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIILJJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final Context LIZ;
    public CharSequence LIZIZ;
    public CharSequence LIZJ;
    public View LIZLLL;
    public Drawable LJ;
    public int LJFF;
    public String LJI;
    public ACListenerS40S0100000_2 LJII;
    public ACListenerS40S0100000_2 LJIIIIZZ;
    public boolean LJIIIZ;
    public final int LJIIJ;
    public boolean LJIIJJI;

    public final DuxPush LIZ() {
        DuxPush duxPush = new DuxPush(this.LIZ);
        View view = LIZIZ(false);
        Intrinsics.checkNotNullParameter(view, "view");
        duxPush.LIZIZ.addView(view, new FrameLayout.LayoutParams(-1, -2));
        duxPush.LJFF = this.LJII;
        duxPush.LJI = this.LJIIIZ;
        duxPush.LJII = this.LJIIJ;
        duxPush.LJIIIIZZ = this.LJIIJJI;
        return duxPush;
    }

    public final void LIZJ(Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LJIIIIZZ = new ACListenerS40S0100000_2(block, (Function1<? super View, Unit>) 1051);
    }

    public final void LIZLLL(Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LJII = new ACListenerS40S0100000_2(block, (Function1<? super View, Unit>) 1052);
    }

    public C0X1P(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LJI = "";
        this.LJIIIZ = true;
        this.LJIIJ = 1;
        this.LJIIJJI = true;
    }

    public final View LIZIZ(boolean z) {
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        final int i;
        final View viewInflate = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d0c1b, (ViewGroup) null);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fka);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u95);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u93);
        final TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1lv_res_0x7f0ab39c);
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.miq);
        final Guideline guideline = (Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gop);
        View view = this.LIZLLL;
        if (view != null) {
            viewGroup.addView(view, new ViewGroup.LayoutParams(-2, -1));
            View view2 = this.LIZLLL;
            if (view2 != null) {
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0X1Q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int width;
                        View view3 = this.a.LIZLLL;
                        if (view3 != null) {
                            width = view3.getWidth();
                        } else {
                            width = C0X1P.LJIIL;
                        }
                        if (width == 0) {
                            View view4 = this.a.LIZLLL;
                            if (view4 != null) {
                                view4.requestLayout();
                            }
                            final C0X1P c0x1p = this.a;
                            View view5 = c0x1p.LIZLLL;
                            if (view5 != null) {
                                final Guideline guideline2 = guideline;
                                TimonTransmit.android_view_View_post(view5, new Runnable() { // from class: X.0X1R
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int width2;
                                        View view6 = c0x1p.LIZLLL;
                                        if (view6 != null) {
                                            width2 = view6.getWidth();
                                        } else {
                                            width2 = C0X1P.LJIIL;
                                        }
                                        guideline2.setGuidelineBegin(width2);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        guideline.setGuidelineBegin(width);
                    }
                });
            }
        } else if (this.LJ != null) {
            CharSequence charSequence2 = this.LIZIZ;
            if (charSequence2 != null && charSequence2.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            CharSequence charSequence3 = this.LIZJ;
            if (charSequence3 != null && charSequence3.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z2 ^ z3) {
                i = LJIILIIL;
            } else {
                CharSequence charSequence4 = this.LIZIZ;
                if (charSequence4 != null && charSequence4.length() != 0 && (charSequence = this.LIZJ) != null && charSequence.length() != 0) {
                    i = LJIILJJIL;
                } else {
                    throw new IllegalArgumentException("Push标题为null");
                }
            }
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.LIZ);
            appCompatImageView.setImageDrawable(this.LJ);
            appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            viewGroup.addView(appCompatImageView, new FrameLayout.LayoutParams(i, i, 17));
            View view3 = this.LIZLLL;
            if (view3 != null) {
                TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0X1S
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        guideline.setGuidelineBegin(C0X1P.LJIIL + (i * 2));
                    }
                });
            }
        } else {
            guideline.setGuidelineBegin(LJIIL);
        }
        CharSequence charSequence5 = this.LIZIZ;
        if (charSequence5 != null) {
            textView.setText(charSequence5);
        }
        CharSequence charSequence6 = this.LIZJ;
        if (charSequence6 != null) {
            textView2.setText(charSequence6);
        } else {
            textView2.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.bottomToBottom = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        }
        int i2 = this.LJFF;
        if (i2 != 1) {
            if (i2 != 2) {
                textView3.setVisibility(8);
                imageView.setVisibility(8);
                ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams.rightMargin = LJIIL;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
            } else {
                imageView.setVisibility(8);
                ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
                layoutParams5.endToStart = R.id._1lv_res_0x7f0ab39c;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams5);
                ViewGroup.LayoutParams layoutParams6 = textView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) layoutParams6;
                layoutParams7.endToStart = R.id._1lv_res_0x7f0ab39c;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams7);
                textView3.setText(this.LJI);
                ACListenerS40S0100000_2 aCListenerS40S0100000_2 = this.LJIIIIZZ;
                if (aCListenerS40S0100000_2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, aCListenerS40S0100000_2);
                }
            }
        } else {
            textView3.setVisibility(8);
            ACListenerS40S0100000_2 aCListenerS40S0100000_22 = this.LJIIIIZZ;
            if (aCListenerS40S0100000_22 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, aCListenerS40S0100000_22);
            }
        }
        viewInflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.05bs
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                View view4 = viewInflate;
                Intrinsics.checkNotNull(view4);
                float f = 80;
                ViewExtensionsKt.increaseHitAreaForViews(view4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView3, imageView);
            }
        });
        if (z) {
            CardView cardView = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d0c19, (ViewGroup) null), R.id.u8j);
            cardView.setCardBackgroundColor(-1);
            cardView.addView(viewInflate);
            viewInflate = cardView;
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public static void LJFF(C0X1P c0x1p, CharSequence title) {
        c0x1p.getClass();
        Intrinsics.checkNotNullParameter(title, "title");
        c0x1p.LIZIZ = title;
        c0x1p.LIZJ = null;
    }

    public final void LJ(CharSequence title, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = title;
        this.LIZJ = charSequence;
    }
}
