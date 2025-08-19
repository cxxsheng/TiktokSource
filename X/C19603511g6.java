package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.11g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19603511g6 implements C11SJ {
    public final View LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;
    public final TextView LIZLLL;
    public final SimpleDraweeView LJ;
    public final ProgressBar LJFF;
    public final View LJI;
    public final View LJII;
    public final TextView LJIIIIZZ;
    public final SimpleDraweeView LJIIIZ;
    public C19603611g7 LJIIJ;
    public C19546111Sm LJIIJJI;
    public C19603811g9 LJIIL;
    public GradientDrawable LJIILIIL;
    public Drawable LJIILJJIL;
    public GradientDrawable LJIILL;
    public GradientDrawable LJIILLIIL;
    public boolean LJIIZILJ;
    public C11TV LJIJ;
    public final Map<SimpleDraweeView, String> LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public RunnableC1356530lIO LJIL;
    public ObjectAnimator LJJ;
    public AnimatorSet LJJI;

    public final boolean LJFF() {
        Integer numValueOf;
        C19603611g7 c19603611g7 = this.LJIIJ;
        Integer numValueOf2 = null;
        if (c19603611g7 != null) {
            numValueOf = Integer.valueOf(c19603611g7.LJFF);
        } else {
            numValueOf = null;
        }
        C19603611g7 c19603611g72 = this.LJIIJ;
        if (c19603611g72 != null) {
            numValueOf2 = Integer.valueOf(c19603611g72.LJI);
        }
        return !Intrinsics.areEqual(numValueOf, numValueOf2);
    }

    public final void LJII() {
        C19603611g7 c19603611g7 = this.LJIIJ;
        if (c19603611g7 != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(this.LJFF);
            this.LIZJ.setTextColor(c19603611g7.LIZ);
            this.LIZLLL.setTextColor(c19603611g7.LIZIZ);
            LJIIJ(this.LIZIZ, c19603611g7, c19603611g7.LIZJ);
        }
    }

    public final void LJIIIIZZ() {
        C11TV c11tv;
        C19546111Sm c19546111Sm = this.LJIIJJI;
        if (c19546111Sm != null) {
            this.LIZJ.setText(c19546111Sm.LIZ);
        }
        LJII();
        TextView textView = this.LIZJ;
        TextView textView2 = this.LIZLLL;
        SimpleDraweeView simpleDraweeView = this.LJ;
        C19603811g9 c19603811g9 = this.LJIIL;
        if (c19603811g9 != null) {
            c11tv = c19603811g9.LIZ;
        } else {
            c11tv = null;
        }
        LJIIJJI(textView, textView2, simpleDraweeView, c11tv);
    }

    public final void LJ() {
        C19603611g7 c19603611g7 = this.LJIIJ;
        if (c19603611g7 != null) {
            if (LJFF()) {
                UtilityKotlinExtentionsKt.LJIIJ(this.LJFF);
                this.LIZIZ.setBackground(null);
            } else {
                UtilityKotlinExtentionsKt.LJIIIIZZ(this.LJFF);
                LJIIJ(this.LIZIZ, c19603611g7, c19603611g7.LJFF);
            }
            this.LIZJ.setTextColor(c19603611g7.LIZLLL);
            this.LIZLLL.setTextColor(c19603611g7.LJ);
        }
    }

    public final void LJIIIZ() {
        this.LJI.setTranslationY(0.0f);
        this.LJI.setAlpha(1.0f);
        this.LJI.setVisibility(0);
        this.LJII.setTranslationY(0.0f);
        this.LJII.setAlpha(1.0f);
        this.LJII.setVisibility(8);
    }

    @Override // X.C11SJ
    public final void LIZLLL(C19546111Sm downloadText) {
        Intrinsics.checkNotNullParameter(downloadText, "downloadText");
        this.LJIIJJI = downloadText;
    }

    public static void LJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxDownloadRender ");
        sb.append(str);
        C1296290jjE.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.C11SJ
    public final void LIZJ(C19603811g9 buttonConfig) {
        Intrinsics.checkNotNullParameter(buttonConfig, "buttonConfig");
        this.LJIIL = buttonConfig;
        C11TU c11tu = buttonConfig.LJIIJJI;
        if (c11tu != null) {
            LJIILIIL(this.LJIIIIZZ, c11tu.LIZ);
            LJIIL(this.LJIIIZ, c11tu.LIZIZ);
            this.LJIJJ = true;
        }
    }

    public C19603511g6(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d13fc, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gdw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gd0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gdx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJ = simpleDraweeView;
        C1618880s7X.LJFF(simpleDraweeView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gdz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJFF = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gdy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gds);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gdt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIIIIZZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gdv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.LJIIIZ = simpleDraweeView2;
        C1618880s7X.LJFF(simpleDraweeView2);
        this.LJIJI = new LinkedHashMap();
    }

    @Override // X.C11SJ
    public final void LIZIZ(C19603611g7 uiStyle) {
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        this.LJIIJ = uiStyle;
        LJI("initBasisUIStyle");
        this.LIZJ.setTextSize(uiStyle.LJIIZILJ, uiStyle.LJIILLIIL);
        int i = uiStyle.LJIJ;
        if (i != 0) {
            C2199608cp.LIZ(i, this.LIZJ);
        }
        this.LIZLLL.setTextSize(uiStyle.LJIJJ, uiStyle.LJIJI);
        int i2 = uiStyle.LJIJJLI;
        if (i2 != 0) {
            C2199608cp.LIZ(i2, this.LIZLLL);
        }
        C19670511qu.LJFF(this.LIZLLL, uiStyle.LJIL);
        if (this.LJIILJJIL == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(uiStyle.LJIIJ);
            gradientDrawable.setColor(uiStyle.LJI);
            this.LJIILL = gradientDrawable;
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(uiStyle.LJIIJ);
            gradientDrawable2.setColor(uiStyle.LJFF);
            this.LJIILLIIL = gradientDrawable2;
            LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{this.LJIILLIIL, new ClipDrawable(this.LJIILL, 8388611, 1)}).toArray(new Drawable[0]));
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.progress);
            this.LJIILJJIL = layerDrawable;
            this.LJFF.setProgressDrawable(layerDrawable);
        }
        String str = uiStyle.LJIIJJI;
        if (UtilsKt.LIZIZ(str)) {
            LJI("loadIcon start");
            this.LJIIZILJ = true;
            UtilityKotlinExtentionsKt.LJIIJ(this.LJ);
            ViewGroup.LayoutParams layoutParams = this.LJ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.width = uiStyle.LJIIL;
            marginLayoutParams.height = uiStyle.LJIILIIL;
            marginLayoutParams.rightMargin = uiStyle.LJIILL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJ, marginLayoutParams);
            C1618880s7X.LJ(this.LJ, str);
            LJI("loadIcon bindImage");
        }
    }

    public static void LJIILIIL(TextView textView, C19603711g8 c19603711g8) {
        if (c19603711g8 == null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(textView);
            return;
        }
        textView.setText(c19603711g8.LIZ);
        Integer num = c19603711g8.LJ;
        if (num != null) {
            textView.setTextColor(num.intValue());
        }
        int i = c19603711g8.LIZLLL;
        if (i != 0) {
            C2199608cp.LIZ(i, textView);
        }
        textView.setTextSize(c19603711g8.LIZJ, c19603711g8.LIZIZ);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = c19603711g8.LJFF;
        marginLayoutParams.rightMargin = c19603711g8.LJI;
        marginLayoutParams.topMargin = c19603711g8.LJII;
        marginLayoutParams.bottomMargin = c19603711g8.LJIIIIZZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        UtilityKotlinExtentionsKt.LJIIJ(textView);
    }

    public final void LJIIL(SimpleDraweeView simpleDraweeView, C11TW c11tw) {
        if (c11tw == null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(simpleDraweeView);
            return;
        }
        if (!Intrinsics.areEqual(((LinkedHashMap) this.LJIJI).get(simpleDraweeView), c11tw.LIZ)) {
            C1618880s7X.LJ(simpleDraweeView, c11tw.LIZ);
            this.LJIJI.put(simpleDraweeView, c11tw.LIZ);
        }
        ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = c11tw.LIZIZ;
        marginLayoutParams.height = c11tw.LIZJ;
        marginLayoutParams.leftMargin = c11tw.LJ;
        marginLayoutParams.rightMargin = c11tw.LIZLLL;
        marginLayoutParams.topMargin = c11tw.LJFF;
        marginLayoutParams.bottomMargin = c11tw.LJI;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, marginLayoutParams);
        UtilityKotlinExtentionsKt.LJIIJ(simpleDraweeView);
    }

    public final void LJIIJ(View view, C19603611g7 c19603611g7, int i) {
        if (this.LJIILIIL == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(c19603611g7.LJIIJ);
            this.LJIILIIL = gradientDrawable;
        }
        GradientDrawable gradientDrawable2 = this.LJIILIIL;
        Intrinsics.checkNotNull(gradientDrawable2);
        gradientDrawable2.setColor(i);
        view.setBackground(this.LJIILIIL);
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [X.0lIO, java.lang.Runnable] */
    @Override // X.C11SJ
    public final void LIZ(int i, ProgressData progressData, Integer num) {
        C11TV c11tv;
        C19603611g7 c19603611g7;
        if (this.LJIIZILJ && (c19603611g7 = this.LJIIJ) != null) {
            if ((c19603611g7.LJIILJJIL.size() == 1 && c19603611g7.LJIILJJIL.get(0).intValue() == -11) || c19603611g7.LJIILJJIL.contains(Integer.valueOf(i))) {
                UtilityKotlinExtentionsKt.LJIIJ(this.LJ);
            } else {
                UtilityKotlinExtentionsKt.LJIIIIZZ(this.LJ);
            }
        }
        if (i != -3) {
            UtilityKotlinExtentionsKt.LJIIJ(this.LIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchUIState currentState=");
        sb.append(i);
        LJI(StringBuilderCache.release(sb));
        C11TV c11tv2 = null;
        switch (i) {
            case -3:
                C19546111Sm c19546111Sm = this.LJIIJJI;
                if (c19546111Sm != null) {
                    this.LIZJ.setText(c19546111Sm.LIZJ);
                }
                LJII();
                C19603611g7 c19603611g72 = this.LJIIJ;
                if (c19603611g72 != null && c19603611g72.LJJ) {
                    UtilityKotlinExtentionsKt.LJIIIZ(this.LIZ);
                } else {
                    UtilityKotlinExtentionsKt.LJIIJ(this.LIZ);
                }
                TextView textView = this.LIZJ;
                TextView textView2 = this.LIZLLL;
                SimpleDraweeView simpleDraweeView = this.LJ;
                C19603811g9 c19603811g9 = this.LJIIL;
                if (c19603811g9 != null) {
                    c11tv2 = c19603811g9.LIZJ;
                }
                LJIIJJI(textView, textView2, simpleDraweeView, c11tv2);
                break;
            case -2:
                C19546111Sm c19546111Sm2 = this.LJIIJJI;
                if (c19546111Sm2 != null) {
                    this.LIZJ.setText(c19546111Sm2.LJIIIZ);
                }
                C19603611g7 c19603611g73 = this.LJIIJ;
                if (c19603611g73 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(this.LJFF);
                    this.LIZJ.setTextColor(c19603611g73.LJIIIIZZ);
                    this.LIZLLL.setTextColor(c19603611g73.LJIIIZ);
                    LJIIJ(this.LIZIZ, c19603611g73, c19603611g73.LJII);
                }
                TextView textView3 = this.LIZJ;
                TextView textView4 = this.LIZLLL;
                SimpleDraweeView simpleDraweeView2 = this.LJ;
                C19603811g9 c19603811g92 = this.LJIIL;
                if (c19603811g92 != null) {
                    c11tv2 = c19603811g92.LJIIIZ;
                }
                LJIIJJI(textView3, textView4, simpleDraweeView2, c11tv2);
                break;
            case -1:
                C19546111Sm c19546111Sm3 = this.LJIIJJI;
                if (c19546111Sm3 != null) {
                    this.LIZJ.setText(c19546111Sm3.LIZIZ);
                }
                LJII();
                TextView textView5 = this.LIZJ;
                TextView textView6 = this.LIZLLL;
                SimpleDraweeView simpleDraweeView3 = this.LJ;
                C19603811g9 c19603811g93 = this.LJIIL;
                if (c19603811g93 != null) {
                    c11tv2 = c19603811g93.LIZIZ;
                }
                LJIIJJI(textView5, textView6, simpleDraweeView3, c11tv2);
                break;
            case 0:
                LJIIIIZZ();
                this.LJIJJLI = true;
                break;
            case 1:
                if (progressData != null) {
                    int iLJI = C11U6.LJI(progressData);
                    if (LJFF()) {
                        this.LJFF.setProgress(iLJI);
                    }
                    LJ();
                    TextView textView7 = this.LIZJ;
                    TextView textView8 = this.LIZLLL;
                    SimpleDraweeView simpleDraweeView4 = this.LJ;
                    C19603811g9 c19603811g94 = this.LJIIL;
                    if (c19603811g94 != null) {
                        c11tv = c19603811g94.LJIIJ;
                    } else {
                        c11tv = null;
                    }
                    LJIIJJI(textView7, textView8, simpleDraweeView4, c11tv);
                    C19546111Sm c19546111Sm4 = this.LJIIJJI;
                    if (c19546111Sm4 != null) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) c19546111Sm4.LJIIJ, (CharSequence) "%s", false, 2, (Object) null)) {
                            TextView textView9 = this.LIZJ;
                            String str = String.format(c19546111Sm4.LJIIJ, Arrays.copyOf(new Object[]{String.valueOf(iLJI)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            textView9.setText(str);
                        } else {
                            this.LIZJ.setText(c19546111Sm4.LJIIJ);
                        }
                    }
                    if (this.LJIJJ && this.LJIJJLI) {
                        this.LJIJJLI = false;
                        this.LJII.setAlpha(0.3f);
                        UtilityKotlinExtentionsKt.LJIIJ(this.LJII);
                        UtilityKotlinExtentionsKt.LJIIIIZZ(this.LJI);
                        ObjectAnimator objectAnimator = this.LJJ;
                        if (objectAnimator != null && objectAnimator.isRunning()) {
                            ObjectAnimator objectAnimator2 = this.LJJ;
                            Intrinsics.checkNotNull(objectAnimator2);
                            objectAnimator2.cancel();
                            LJIIIZ();
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJII, "alpha", 0.3f, 1.0f);
                        this.LJJ = objectAnimatorOfFloat;
                        objectAnimatorOfFloat.setDuration(250L);
                        objectAnimatorOfFloat.start();
                        ?? r3 = new Runnable() { // from class: X.0lIO
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final C19603511g6 c19603511g6 = this.a;
                                c19603511g6.LJIL = null;
                                AnimatorSet animatorSet = c19603511g6.LJJI;
                                if (animatorSet != null && animatorSet.isRunning()) {
                                    AnimatorSet animatorSet2 = c19603511g6.LJJI;
                                    Intrinsics.checkNotNull(animatorSet2);
                                    animatorSet2.cancel();
                                }
                                float height = c19603511g6.LJII.getHeight();
                                if (height <= 0.0f) {
                                    c19603511g6.LJIIIZ();
                                    return;
                                }
                                c19603511g6.LJII.setTranslationY(0.0f);
                                c19603511g6.LJII.setAlpha(1.0f);
                                c19603511g6.LJII.setVisibility(0);
                                c19603511g6.LJI.setTranslationY(height);
                                c19603511g6.LJI.setAlpha(0.0f);
                                c19603511g6.LJI.setVisibility(0);
                                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c19603511g6.LJII, "translationY", 0.0f, -height);
                                objectAnimatorOfFloat2.setDuration(600L);
                                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c19603511g6.LJI, "translationY", height, 0.0f);
                                objectAnimatorOfFloat3.setDuration(600L);
                                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(c19603511g6.LJII, "alpha", 1.0f, 0.0f);
                                objectAnimatorOfFloat4.setDuration(300L);
                                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(c19603511g6.LJI, "alpha", 0.0f, 1.0f);
                                objectAnimatorOfFloat5.setDuration(400L);
                                objectAnimatorOfFloat5.setStartDelay(200L);
                                AnimatorSet animatorSet3 = new AnimatorSet();
                                c19603511g6.LJJI = animatorSet3;
                                animatorSet3.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
                                TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0lIP
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        C19603511g6 c19603511g62 = c19603511g6;
                                        c19603511g62.LJJI = null;
                                        c19603511g62.LJIIIZ();
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        C19603511g6 c19603511g62 = c19603511g6;
                                        c19603511g62.LJJI = null;
                                        c19603511g62.LJIIIZ();
                                    }
                                });
                                animatorSet3.start();
                            }
                        };
                        this.LJIL = r3;
                        TimonTransmit.android_view_View_postDelayed(this.LJII, r3, 2000L);
                        break;
                    }
                }
                break;
            case 2:
                if (progressData != null) {
                    int iLJI2 = C11U6.LJI(progressData);
                    C19546111Sm c19546111Sm5 = this.LJIIJJI;
                    if (c19546111Sm5 != null) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) c19546111Sm5.LIZLLL, (CharSequence) "%s", false, 2, (Object) null)) {
                            TextView textView10 = this.LIZJ;
                            String str2 = String.format(c19546111Sm5.LIZLLL, Arrays.copyOf(new Object[]{String.valueOf(iLJI2)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                            textView10.setText(str2);
                        } else {
                            this.LIZJ.setText(c19546111Sm5.LIZLLL);
                        }
                    }
                    if (LJFF()) {
                        this.LJFF.setProgress(iLJI2);
                    }
                    LJ();
                    TextView textView11 = this.LIZJ;
                    TextView textView12 = this.LIZLLL;
                    SimpleDraweeView simpleDraweeView5 = this.LJ;
                    C19603811g9 c19603811g95 = this.LJIIL;
                    if (c19603811g95 != null) {
                        c11tv2 = c19603811g95.LIZLLL;
                    }
                    LJIIJJI(textView11, textView12, simpleDraweeView5, c11tv2);
                    if (this.LJIJJ && this.LJIJJLI) {
                        this.LJIJJLI = false;
                        ObjectAnimator objectAnimator3 = this.LJJ;
                        if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                            ObjectAnimator objectAnimator4 = this.LJJ;
                            Intrinsics.checkNotNull(objectAnimator4);
                            objectAnimator4.cancel();
                        }
                        RunnableC1356530lIO runnableC1356530lIO = this.LJIL;
                        if (runnableC1356530lIO != null) {
                            TimonTransmit.android_view_View_removeCallbacks(this.LJII, runnableC1356530lIO);
                            RunnableC1356530lIO runnableC1356530lIO2 = this.LJIL;
                            if (runnableC1356530lIO2 != null) {
                                runnableC1356530lIO2.run();
                            }
                        } else {
                            AnimatorSet animatorSet = this.LJJI;
                            if (animatorSet == null || !animatorSet.isRunning()) {
                                LJIIIZ();
                            }
                        }
                    }
                }
                this.LJIJJLI = false;
                break;
            case 3:
                C19546111Sm c19546111Sm6 = this.LJIIJJI;
                if (c19546111Sm6 != null) {
                    this.LIZJ.setText(c19546111Sm6.LJ);
                }
                LJII();
                TextView textView13 = this.LIZJ;
                TextView textView14 = this.LIZLLL;
                SimpleDraweeView simpleDraweeView6 = this.LJ;
                C19603811g9 c19603811g96 = this.LJIIL;
                if (c19603811g96 != null) {
                    c11tv2 = c19603811g96.LJ;
                }
                LJIIJJI(textView13, textView14, simpleDraweeView6, c11tv2);
                this.LJIJJLI = false;
                break;
            case 4:
                LJIIIIZZ();
                this.LJIJJLI = true;
                break;
            case 5:
                if (num != null && (num.intValue() == 1013 || num.intValue() == 1049)) {
                    C19546111Sm c19546111Sm7 = this.LJIIJJI;
                    if (c19546111Sm7 != null) {
                        this.LIZJ.setText(c19546111Sm7.LJII);
                    }
                    LJ();
                    TextView textView15 = this.LIZJ;
                    TextView textView16 = this.LIZLLL;
                    SimpleDraweeView simpleDraweeView7 = this.LJ;
                    C19603811g9 c19603811g97 = this.LJIIL;
                    if (c19603811g97 != null) {
                        c11tv2 = c19603811g97.LJII;
                    }
                    LJIIJJI(textView15, textView16, simpleDraweeView7, c11tv2);
                } else {
                    C19546111Sm c19546111Sm8 = this.LJIIJJI;
                    if (c19546111Sm8 != null) {
                        this.LIZJ.setText(c19546111Sm8.LJI);
                    }
                    LJII();
                    TextView textView17 = this.LIZJ;
                    TextView textView18 = this.LIZLLL;
                    SimpleDraweeView simpleDraweeView8 = this.LJ;
                    C19603811g9 c19603811g98 = this.LJIIL;
                    if (c19603811g98 != null) {
                        c11tv2 = c19603811g98.LJI;
                    }
                    LJIIJJI(textView17, textView18, simpleDraweeView8, c11tv2);
                }
                this.LJIJJLI = false;
                break;
            case 6:
                C19546111Sm c19546111Sm9 = this.LJIIJJI;
                if (c19546111Sm9 != null) {
                    this.LIZJ.setText(c19546111Sm9.LJFF);
                }
                LJII();
                TextView textView19 = this.LIZJ;
                TextView textView20 = this.LIZLLL;
                SimpleDraweeView simpleDraweeView9 = this.LJ;
                C19603811g9 c19603811g99 = this.LJIIL;
                if (c19603811g99 != null) {
                    c11tv2 = c19603811g99.LJFF;
                }
                LJIIJJI(textView19, textView20, simpleDraweeView9, c11tv2);
                this.LJIJJLI = false;
                break;
            case 7:
                C19546111Sm c19546111Sm10 = this.LJIIJJI;
                if (c19546111Sm10 != null) {
                    this.LIZJ.setText(c19546111Sm10.LJIIIIZZ);
                }
                LJII();
                TextView textView21 = this.LIZJ;
                TextView textView22 = this.LIZLLL;
                SimpleDraweeView simpleDraweeView10 = this.LJ;
                C19603811g9 c19603811g910 = this.LJIIL;
                if (c19603811g910 != null) {
                    c11tv2 = c19603811g910.LJIIIIZZ;
                }
                LJIIJJI(textView21, textView22, simpleDraweeView10, c11tv2);
                this.LJIJJLI = true;
                break;
        }
    }

    public final void LJIIJJI(TextView textView, TextView textView2, SimpleDraweeView simpleDraweeView, C11TV c11tv) {
        GradientDrawable gradientDrawable;
        if (c11tv != null) {
            try {
                if (!Intrinsics.areEqual(this.LJIJ, c11tv)) {
                    this.LJIJ = c11tv;
                    LJIILIIL(textView, c11tv.LIZIZ);
                    LJIILIIL(textView2, c11tv.LIZJ);
                    LJIIL(simpleDraweeView, c11tv.LIZLLL);
                    if (c11tv.LJ != null || c11tv.LJFF != null) {
                        Drawable background = this.LIZIZ.getBackground();
                        if (background instanceof GradientDrawable) {
                            gradientDrawable = (GradientDrawable) background;
                        } else {
                            gradientDrawable = null;
                        }
                        Integer num = c11tv.LJ;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            if (gradientDrawable != null) {
                                gradientDrawable.setColor(iIntValue);
                            }
                        }
                        Integer num2 = c11tv.LJFF;
                        if (num2 != null) {
                            int iIntValue2 = num2.intValue();
                            if (gradientDrawable != null) {
                                gradientDrawable.setCornerRadius(iIntValue2);
                            }
                        }
                    }
                    if (c11tv.LJI != null || c11tv.LJII != null || c11tv.LJIIIIZZ != null) {
                        Integer num3 = c11tv.LJII;
                        if (num3 != null) {
                            int iIntValue3 = num3.intValue();
                            GradientDrawable gradientDrawable2 = this.LJIILL;
                            if (gradientDrawable2 != null) {
                                gradientDrawable2.setColor(iIntValue3);
                            }
                        }
                        Integer num4 = c11tv.LJI;
                        if (num4 != null) {
                            int iIntValue4 = num4.intValue();
                            GradientDrawable gradientDrawable3 = this.LJIILLIIL;
                            if (gradientDrawable3 != null) {
                                gradientDrawable3.setColor(iIntValue4);
                            }
                        }
                        Integer num5 = c11tv.LJIIIIZZ;
                        if (num5 != null) {
                            int iIntValue5 = num5.intValue();
                            GradientDrawable gradientDrawable4 = this.LJIILLIIL;
                            if (gradientDrawable4 != null) {
                                gradientDrawable4.setCornerRadius(iIntValue5);
                            }
                            GradientDrawable gradientDrawable5 = this.LJIILL;
                            if (gradientDrawable5 != null) {
                                gradientDrawable5.setCornerRadius(iIntValue5);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.dow4.LynxDownloadRender", "updateButtonUI", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }
}
