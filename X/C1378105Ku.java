package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CustomTagLengthLimit;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.view.style.StyleEditText;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05Ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1378105Ku {
    public final StyleEditText LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final LinearLayout LJI;
    public final /* synthetic */ C1G45 LJII;

    public final void LIZIZ() {
        ViewPager viewPager = this.LJII.k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setVisibility(0);
        this.LJ.setVisibility(8);
        this.LJII.d.LIZLLL();
    }

    public final void LIZ() {
        AnimatorSet animatorSet = new AnimatorSet();
        final C1G45 c1g45 = this.LJII;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJI, "scaleX", 1.0f, 0.8f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJI, "scaleY", 1.0f, 0.8f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJI, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LJFF, "alpha", 1.0f, 0.0f);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.04we
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZIZ();
                this.a.LIZ.setText("");
                c1g45.d.LIZLLL();
            }
        });
        animatorSet.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.start();
    }

    public C1378105Ku(final C1G45 c1g45) {
        this.LJII = c1g45;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1g45.b, R.id.zxw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        StyleEditText styleEditText = (StyleEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZ = styleEditText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1g45.b, R.id.cg0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1g45.b, R.id.zxn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1g45.b, R.id._6l_res_0x7f0a056c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1g45.b, R.id.fj7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1g45.b, R.id._39n_res_0x7f0ac3fa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1g45.b, R.id.ly9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJI = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS16S0200000_2(this, c1g45, 1168));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 4299));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS16S0200000_2(this, c1g45, 1169));
        styleEditText.addTextChangedListener(new TextWatcher(this) { // from class: X.05LY
            public final /* synthetic */ C1378105Ku b;

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String strSubstring;
                Intrinsics.checkNotNull(editable);
                int iCodePointCount = Character.codePointCount(editable, 0, editable.length());
                int i = CustomTagLengthLimit.get();
                if (iCodePointCount > i) {
                    CreativeStyleToastFactory.LIZJ(c1g45.a, "字数超过限制");
                    int selectionEnd = Selection.getSelectionEnd(editable);
                    String string = editable.toString();
                    String strSubstring2 = "";
                    if (selectionEnd == 0) {
                        strSubstring = "";
                    } else {
                        strSubstring = string.substring(0, selectionEnd);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    if (selectionEnd != string.length()) {
                        strSubstring2 = string.substring(selectionEnd);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    }
                    int iCodePointCount2 = Character.codePointCount(strSubstring2, 0, strSubstring2.length());
                    StringBuilder sb = new StringBuilder();
                    int i2 = i - iCodePointCount2;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(Character.toChars(Character.codePointAt(strSubstring, sb.length())));
                    }
                    sb.append(strSubstring2);
                    this.b.LIZ.setText(sb.toString());
                    Selection.setSelection(this.b.LIZ.getText(), Math.min(this.b.LIZ.length() - strSubstring2.length(), this.b.LIZ.length()));
                }
                C1378105Ku c1378105Ku = this.b;
                String string2 = editable.toString();
                c1378105Ku.getClass();
                if (TextUtils.isEmpty(string2)) {
                    c1378105Ku.LIZIZ.setVisibility(8);
                    c1378105Ku.LIZLLL.setAlpha(0.5f);
                } else {
                    c1378105Ku.LIZIZ.setVisibility(0);
                    c1378105Ku.LIZLLL.setAlpha(1.0f);
                }
            }

            {
                this.b = this;
            }
        });
    }

    public final void LIZJ(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        ViewPager viewPager = this.LJII.k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setVisibility(4);
        this.LJ.setVisibility(0);
        this.LJII.d.LJIIJJI(this.LIZ, keyword);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJI, "scaleX", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJI, "scaleY", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJI, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LJFF, "alpha", 0.0f, 1.0f);
        animatorSet.setDuration(300L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.start();
    }
}
