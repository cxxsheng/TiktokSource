package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1D2R, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D2R implements C1D2D, C1D2U {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final Context LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;
    public final FrameLayout LIZLLL;
    public Boolean LJ;
    public final C1D2U LJFF;
    public String LJI;
    public final C1D2J LJII;

    @Override // X.C1D2U
    public final void LIZ(int i) {
        this.LJFF.LIZ(i);
    }

    @Override // X.C1D2U
    public final void LIZIZ(boolean z) {
        this.LJFF.LIZIZ(z);
    }

    @Override // X.C1D2U
    public final int LJFF() {
        return this.LJFF.LJFF();
    }

    @Override // X.C1D2D
    public final C1D2J LLJI() {
        return this.LJII;
    }

    @Override // X.C1D2U
    public final View asView() {
        return this.LIZIZ;
    }

    @Override // X.C1D2U
    public final int LIZJ() {
        int paddingRight;
        int iLIZJ = this.LJFF.LIZJ();
        TextView textView = this.LIZJ;
        int paddingLeft = 0;
        if (textView != null) {
            paddingRight = textView.getPaddingRight();
        } else {
            paddingRight = 0;
        }
        int i = iLIZJ - paddingRight;
        TextView textView2 = this.LIZJ;
        if (textView2 != null) {
            paddingLeft = textView2.getPaddingLeft();
        }
        return i - paddingLeft;
    }

    @Override // X.C1D2D
    public final void LJIIJ(String textContent) {
        TextPaint paint;
        boolean z;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        if (Intrinsics.areEqual(this.LJI, textContent)) {
            return;
        }
        this.LJI = textContent;
        TextView textView = this.LIZJ;
        if (textView != null) {
            Integer num = this.LJII.LJI;
            if (num != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = num.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.TextPrimary);
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
        TextView textView2 = this.LIZJ;
        if (textView2 != null) {
            textView2.setGravity(this.LJII.LJIIIIZZ);
        }
        if (this.LJI == null) {
            this.LJ = Boolean.FALSE;
            return;
        }
        TextView textView3 = this.LIZJ;
        if (textView3 != null) {
            textView3.setTextSize(0, this.LJII.LIZ);
            if (Build.VERSION.SDK_INT >= 28) {
                textView3.setLineHeight(this.LJII.LIZIZ);
            }
        }
        TextView textView4 = this.LIZJ;
        String str = this.LJI;
        int iLIZJ = LIZJ();
        if (textView4 != null) {
            paint = textView4.getPaint();
        } else {
            paint = null;
        }
        if (paint != null && ((str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\n", false, 2, (Object) null)) || paint.measureText(str) > iLIZJ)) {
            z = false;
            TextView textView5 = this.LIZJ;
            if (textView5 != null) {
                textView5.setTextSize(0, this.LJII.LIZJ);
                if (Build.VERSION.SDK_INT >= 28) {
                    textView5.setLineHeight(this.LJII.LIZLLL);
                }
                if (this.LJII.LJIIIZ) {
                    textView5.setMovementMethod(new ScrollingMovementMethod());
                }
            }
            this.LJFF.LIZIZ(false);
        } else {
            z = true;
            this.LJFF.LIZIZ(true);
        }
        this.LJ = Boolean.valueOf(!z);
    }

    @Override // X.C1D2D
    public final void setContent(String textContent) {
        Intrinsics.checkNotNullParameter(textContent, "textContent");
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBubbleContent and textContent = ");
        sb.append(textContent);
        socialLog.LIZLLL("NoteBubbleTextView", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.LJI, textContent)) {
            return;
        }
        LJIIJ(textContent);
        if (!Intrinsics.areEqual(this.LJ, Boolean.TRUE)) {
            TextView textView = this.LIZJ;
            if (textView != null) {
                textView.setText(textContent);
                return;
            }
            return;
        }
        TextView textView2 = this.LIZJ;
        if (textView2 == null) {
            return;
        }
        int iLIZJ = LIZJ();
        int i = this.LJII.LJ;
        String strValueOf = "";
        if (i <= 0) {
            textView2.setText((CharSequence) null);
        } else if (textContent.length() != 0) {
            TextPaint paint = textView2.getPaint();
            Intrinsics.checkNotNull(paint);
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(textContent, 0, textContent.length(), paint, iLIZJ);
            Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(...)");
            builderObtain.setMaxLines(i);
            builderObtain.setAlignment(Layout.Alignment.ALIGN_NORMAL);
            builderObtain.setEllipsize(TextUtils.TruncateAt.END);
            StaticLayout staticLayoutBuild = builderObtain.build();
            Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
            strValueOf = String.valueOf(staticLayoutBuild.getText().toString());
        }
        textView2.setText(strValueOf);
    }

    public C1D2R(final Context context, final View originView, final C1D2H c1d2h, C1D2J c1d2j, final TypedArray noteTypedArray, TypedArray textTypedArray, TextView textView, final FrameLayout frameLayout, final ImageView imageView) {
        C1D2U c1d2u = new C1D2U(context, originView, c1d2h, noteTypedArray, frameLayout, imageView) { // from class: X.1D2I
            public static final /* synthetic */ int LJFF = 0;
            public final Context LIZ;
            public final View LIZIZ;
            public final FrameLayout LIZJ;
            public final ImageView LIZLLL;
            public final C1D2H LJ;

            @Override // X.C1D2U
            public final View asView() {
                throw null;
            }

            @Override // X.C1D2U
            public final int LIZJ() {
                C1D2H c1d2h2 = this.LJ;
                return (c1d2h2.LJFF - c1d2h2.LIZIZ) - c1d2h2.LIZJ;
            }

            @Override // X.C1D2U
            public final int LJFF() {
                C1D2H c1d2h2 = this.LJ;
                return (c1d2h2.LJI - c1d2h2.LIZLLL) - c1d2h2.LJ;
            }

            @Override // X.C1D2U
            public final void LIZ(int i) {
                this.LIZIZ.setVisibility(i);
            }

            @Override // X.C1D2U
            public final void LIZIZ(boolean z) {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.LayoutParams layoutParams2;
                if (z && !this.LJ.LJIIIZ) {
                    FrameLayout frameLayout2 = this.LIZJ;
                    if (frameLayout2 != null && (layoutParams2 = frameLayout2.getLayoutParams()) != null) {
                        layoutParams2.width = -2;
                    }
                } else {
                    FrameLayout frameLayout3 = this.LIZJ;
                    if (frameLayout3 != null && (layoutParams = frameLayout3.getLayoutParams()) != null) {
                        layoutParams.width = this.LJ.LJFF;
                    }
                }
                FrameLayout frameLayout4 = this.LIZJ;
                if (frameLayout4 != null) {
                    frameLayout4.requestLayout();
                }
                this.LIZIZ.requestLayout();
            }

            {
                int iLIZIZ;
                int iLIZIZ2;
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.LayoutParams layoutParams2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(originView, "originView");
                Intrinsics.checkNotNullParameter(noteTypedArray, "typedArray");
                this.LIZ = context;
                this.LIZIZ = originView;
                this.LIZJ = frameLayout;
                this.LIZLLL = imageView;
                if (c1d2h == null) {
                    c1d2h = new C1D2H(0);
                    c1d2h.LIZ = noteTypedArray.getDimensionPixelSize(12, C1501905na.LIZIZ(12));
                    c1d2h.LIZIZ = noteTypedArray.getDimensionPixelSize(9, C1501905na.LIZIZ(8));
                    c1d2h.LIZJ = noteTypedArray.getDimensionPixelSize(10, C1501905na.LIZIZ(8));
                    c1d2h.LIZLLL = noteTypedArray.getDimensionPixelSize(11, C1501905na.LIZIZ(6));
                    c1d2h.LJ = noteTypedArray.getDimensionPixelSize(8, C1501905na.LIZIZ(6));
                    c1d2h.LJFF = noteTypedArray.getDimensionPixelSize(5, C1501905na.LIZIZ(78));
                    c1d2h.LJII = noteTypedArray.getDimensionPixelSize(7, C1501905na.LIZIZ(62));
                    c1d2h.LJIIIIZZ = noteTypedArray.getBoolean(4, true);
                    c1d2h.LJIIJ = noteTypedArray.getDimensionPixelSize(3, C1501905na.LIZIZ(44));
                    c1d2h.LJIIJJI = noteTypedArray.getDimensionPixelSize(6, C1501905na.LIZIZ(76));
                    c1d2h.LJIILL = noteTypedArray.getDimensionPixelSize(2, C1501905na.LIZIZ(6));
                    c1d2h.LJIIL = noteTypedArray.getDimensionPixelSize(1, C1501905na.LIZIZ(26));
                    c1d2h.LJIILIIL = noteTypedArray.getDimensionPixelSize(0, C1501905na.LIZIZ(16));
                    c1d2h.LJIIZILJ = noteTypedArray.getBoolean(14, false);
                    c1d2h.LJIJ = noteTypedArray.getColor(13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0607fb));
                }
                this.LJ = c1d2h;
                if (frameLayout != null) {
                    frameLayout.setPadding(c1d2h.LIZIZ, c1d2h.LIZLLL, c1d2h.LIZJ, c1d2h.LJ);
                }
                int i = c1d2h.LIZ;
                try {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(context.getColorStateList(R.color.__res_0x7f06012a));
                    gradientDrawable.setCornerRadius(i);
                    FrameLayout frameLayout2 = this.LIZJ;
                    if (frameLayout2 != null) {
                        frameLayout2.setBackground(gradientDrawable);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.notebubble.NoteBubbleUtils", "crec24dra1", "java/lang/Exception", ProfileManager.VERSION);
                    FrameLayout frameLayout3 = this.LIZJ;
                    if (frameLayout3 != null) {
                        frameLayout3.setBackground(ContextCompat.getDrawable(this.LIZ, R.drawable.__res_0x7f081d38));
                    }
                }
                C1D2H c1d2h2 = this.LJ;
                if (c1d2h2.LJIIIIZZ) {
                    FrameLayout frameLayout4 = this.LIZJ;
                    if (frameLayout4 != null && (layoutParams2 = frameLayout4.getLayoutParams()) != null) {
                        layoutParams2.height = this.LJ.LJIIJ;
                    }
                } else {
                    FrameLayout frameLayout5 = this.LIZJ;
                    if (frameLayout5 != null) {
                        frameLayout5.setMinimumHeight(c1d2h2.LJIIJJI);
                    }
                }
                FrameLayout frameLayout6 = this.LIZJ;
                if (frameLayout6 != null) {
                    frameLayout6.setMinimumWidth(this.LJ.LJII);
                }
                ImageView imageView2 = this.LIZLLL;
                if (imageView2 != null && (layoutParams = imageView2.getLayoutParams()) != null) {
                    C1D2H c1d2h3 = this.LJ;
                    layoutParams.width = c1d2h3.LJIIL;
                    layoutParams.height = c1d2h3.LJIILIIL;
                }
                FrameLayout frameLayout7 = this.LIZJ;
                if (frameLayout7 != null) {
                    frameLayout7.setElevation(this.LJ.LJIILL);
                    LayoutParamExtensionsKt.LJII(this.LJ.LJIILL - C1501905na.LIZIZ(2), frameLayout7);
                    C1D2H c1d2h4 = this.LJ;
                    if (c1d2h4.LJIIZILJ) {
                        iLIZIZ = c1d2h4.LJIILL + C1501905na.LIZIZ(4);
                    } else {
                        iLIZIZ = c1d2h4.LJIILL;
                    }
                    LayoutParamExtensionsKt.LJI(iLIZIZ, frameLayout7);
                    C1D2H c1d2h5 = this.LJ;
                    if (c1d2h5.LJIIZILJ) {
                        iLIZIZ2 = c1d2h5.LJIILL + C1501905na.LIZIZ(4);
                    } else {
                        iLIZIZ2 = c1d2h5.LJIILL;
                    }
                    LayoutParamExtensionsKt.LJ(frameLayout7, iLIZIZ2);
                }
                ImageView imageView3 = this.LIZLLL;
                if (imageView3 != null) {
                    imageView3.setElevation(this.LJ.LJIILL);
                    LayoutParamExtensionsKt.setLayoutMarginBottom(imageView3, this.LJ.LJIILLIIL);
                    if (this.LJ.LJIILJJIL != 0) {
                        imageView3.setBackground(ContextCompat.getDrawable(imageView3.getContext(), this.LJ.LJIILJJIL));
                    }
                    imageView3.setTranslationY(-1.0f);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    FrameLayout frameLayout8 = this.LIZJ;
                    if (frameLayout8 != null) {
                        frameLayout8.setOutlineAmbientShadowColor(this.LJ.LJIJ);
                    }
                    FrameLayout frameLayout9 = this.LIZJ;
                    if (frameLayout9 != null) {
                        frameLayout9.setOutlineSpotShadowColor(this.LJ.LJIJ);
                    }
                    ImageView imageView4 = this.LIZLLL;
                    if (imageView4 != null) {
                        imageView4.setOutlineAmbientShadowColor(this.LJ.LJIJ);
                    }
                    ImageView imageView5 = this.LIZLLL;
                    if (imageView5 != null) {
                        imageView5.setOutlineSpotShadowColor(this.LJ.LJIJ);
                    }
                }
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originView, "originView");
        Intrinsics.checkNotNullParameter(noteTypedArray, "noteTypedArray");
        Intrinsics.checkNotNullParameter(textTypedArray, "textTypedArray");
        this.LIZ = context;
        this.LIZIZ = originView;
        this.LIZJ = textView;
        this.LIZLLL = frameLayout;
        Unit unit = null;
        this.LJ = null;
        this.LJFF = c1d2u;
        if (c1d2j == null) {
            c1d2j = new C1D2J(0);
            c1d2j.LIZ = textTypedArray.getDimensionPixelSize(3, C1501905na.LIZIZ(13));
            c1d2j.LIZIZ = textTypedArray.getDimensionPixelSize(4, C1501905na.LIZIZ(18));
            c1d2j.LIZJ = textTypedArray.getDimensionPixelSize(1, C1501905na.LIZIZ(12));
            c1d2j.LIZLLL = textTypedArray.getDimensionPixelSize(2, C1501905na.LIZIZ(14));
            c1d2j.LJ = textTypedArray.getInt(0, UserPublishActiveness.INVALID_VALUE);
        }
        this.LJII = c1d2j;
        setContent(c1d2j.LJII);
        if (textView != null) {
            textView.setMaxHeight(LJFF());
        }
        if (textView != null) {
            try {
                textView.setFallbackLineSpacing(false);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.notebubble.NoteBubbleTextController", "inv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(unit);
        TextView textView2 = this.LIZJ;
        if (textView2 != null) {
            textView2.setCursorVisible(true);
        }
    }
}
