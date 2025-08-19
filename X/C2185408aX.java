package X;

import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.transition.AutoTransition;
import android.transition.Transition;
import android.transition.TransitionListenerAdapter;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS29S0301000_1;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS993S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08aX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2185408aX {
    public final TextView LIZ;
    public final CharSequence LIZIZ;
    public CharSequence LIZJ;
    public final boolean LIZLLL;
    public int LJ;
    public final ViewGroup LJFF;
    public final Function3<String, CharSequence, Integer, CharSequence> LJI;
    public final Lazy LJII;

    public final void LIZ() {
        final Transition transition = null;
        if (this.LIZLLL && this.LIZ.getMaxLines() < this.LJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("textView.maxLines(");
            sb.append(this.LIZ.getMaxLines());
            sb.append(") < targetLineCount(");
            sb.append(this.LJ);
            sb.append(')');
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        final CharSequence charSequence = this.LIZJ;
        if (charSequence == null) {
            LIZIZ(this, null);
            return;
        }
        final TextView textView = this.LIZ;
        final CharSequence mainContent = this.LIZIZ;
        Intrinsics.checkNotNull(charSequence);
        final int i = this.LJ;
        final ViewGroup sceneRoot = this.LJFF;
        final ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(this, 782);
        ALambdaS477S0200000_4 aLambdaS477S0200000_4 = new ALambdaS477S0200000_4(this, (Transition) null, 123);
        final Function3<String, CharSequence, Integer, CharSequence> function3 = this.LJI;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(mainContent, "mainContent");
        Intrinsics.checkNotNullParameter(sceneRoot, "sceneRoot");
        final CharSequence text = textView.getText();
        final Function1<CharSequence, Unit> function1 = new Function1<CharSequence, Unit>() { // from class: com.ss.android.ugc.aweme.trends.utils.TextViewSuffixWrapperKt$collapse$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence2) {
                final CharSequence result = charSequence2;
                Intrinsics.checkNotNullParameter(result, "result");
                if (transition == null) {
                    Function1<CharSequence, Unit> function12 = aLambdaS888S0100000_4;
                    if (function12 != null) {
                        function12.invoke(result);
                    }
                } else {
                    final CharSequence text2 = textView.getText();
                    int height = textView.getLayout().getHeight() + textView.getPaddingTop() + textView.getPaddingBottom();
                    textView.setText(text);
                    textView.getLayoutParams().height = height;
                    TextView textView2 = textView;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, textView2.getLayoutParams());
                    if (Build.VERSION.SDK_INT >= 26) {
                        Transition transition2 = transition;
                        final TextView textView3 = textView;
                        final Function1<CharSequence, Unit> function13 = aLambdaS888S0100000_4;
                        transition2.addListener(new TransitionListenerAdapter() { // from class: X.08aZ
                            @Override // android.transition.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                            public final void onTransitionCancel(Transition transition3) {
                                Intrinsics.checkNotNullParameter(transition3, "transition");
                                transition3.removeListener(this);
                            }

                            @Override // android.transition.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                            public final void onTransitionEnd(Transition transition3) {
                                Intrinsics.checkNotNullParameter(transition3, "transition");
                                transition3.removeListener(this);
                                textView3.getLayoutParams().height = -2;
                                TextView textView4 = textView3;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, textView4.getLayoutParams());
                                textView3.setText(text2);
                                Function1<CharSequence, Unit> function14 = function13;
                                if (function14 != null) {
                                    function14.invoke(result);
                                }
                            }
                        });
                    }
                    TransitionManager.beginDelayedTransition(sceneRoot, transition);
                }
                return Unit.INSTANCE;
            }
        };
        final ALambdaS29S0301000_1 aLambdaS29S0301000_1 = new ALambdaS29S0301000_1(textView, (TextView) mainContent, (CharSequence) i, (int) aLambdaS477S0200000_4, (Function1<? super CharSequence, Unit>) 2);
        final CharSequence text2 = textView.getText();
        if (textView.getLayout() == null) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0470
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    textView.removeOnLayoutChangeListener(this);
                    if (textView.getLayout() == null) {
                        Function1<CharSequence, Unit> function12 = aLambdaS29S0301000_1;
                        CharSequence text3 = textView.getText();
                        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                        function12.invoke(text3);
                        return;
                    }
                    final TextView textView2 = textView;
                    final CharSequence charSequence2 = mainContent;
                    final CharSequence charSequence3 = charSequence;
                    final int i10 = i;
                    final Function3<String, CharSequence, Integer, CharSequence> function32 = function3;
                    final Function1<CharSequence, Unit> function13 = aLambdaS29S0301000_1;
                    final CharSequence charSequence4 = text2;
                    final Function1<CharSequence, Unit> function14 = function1;
                    TimonTransmit.android_view_View_post(textView2, new Runnable() { // from class: X.046z
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            System.currentTimeMillis();
                            Function1<CharSequence, Unit> function15 = function13;
                            CharSequence charSequence5 = charSequence4;
                            TextView textView3 = textView2;
                            CharSequence charSequence6 = charSequence2;
                            CharSequence charSequence7 = charSequence3;
                            Function3<String, CharSequence, Integer, CharSequence> function33 = function32;
                            C10873046y.LIZJ(C10873046y.LIZ(textView3, charSequence6, charSequence7, i10, function33), textView3, charSequence5, charSequence6, charSequence7, function15, function14, function33);
                            System.currentTimeMillis();
                        }
                    });
                }
            });
            textView.requestLayout();
        } else {
            C10873046y.LIZJ(C10873046y.LIZ(textView, mainContent, charSequence, i, function3), textView, text2, mainContent, charSequence, aLambdaS29S0301000_1, function1, function3);
        }
    }

    public C2185408aX(DmtTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.LIZ = textView;
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        this.LIZIZ = text;
        this.LIZLLL = true;
        this.LJ = 2;
        new AutoTransition();
        ViewParent parent = textView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        this.LJFF = (ViewGroup) parent;
        this.LJI = new ALambdaS993S0100000_4(this, 9);
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(976));
        if (textView.getLayoutParams().width != -2) {
        } else {
            throw new RuntimeException("textView's width can't be wrap_content. Only support match_parent or specified size");
        }
    }

    public static final void LIZIZ(final C2185408aX c2185408aX, Transition transition) {
        c2185408aX.LIZ.setMaxLines(c2185408aX.LJ);
        c2185408aX.LIZ.setEllipsize(TextUtils.TruncateAt.END);
        CharSequence text = c2185408aX.LIZ.getText();
        c2185408aX.LIZ.setText(c2185408aX.LIZIZ);
        if (transition != null) {
            final TextView textView = c2185408aX.LIZ;
            Layout layout = textView.getLayout();
            if (layout != null) {
                int height = layout.getHeight() + textView.getPaddingTop() + textView.getPaddingBottom();
                textView.setText(text);
                textView.setMaxLines(UserPublishActiveness.INVALID_VALUE);
                textView.getLayoutParams().height = height;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, textView.getLayoutParams());
                if (Build.VERSION.SDK_INT >= 26) {
                    transition.addListener(new TransitionListenerAdapter() { // from class: X.08aY
                        @Override // android.transition.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                        public final void onTransitionCancel(Transition transition2) {
                            Intrinsics.checkNotNullParameter(transition2, "transition");
                            transition2.removeListener(this);
                        }

                        @Override // android.transition.TransitionListenerAdapter, android.transition.Transition.TransitionListener
                        public final void onTransitionEnd(Transition transition2) {
                            Intrinsics.checkNotNullParameter(transition2, "transition");
                            transition2.removeListener(this);
                            textView.getLayoutParams().height = -2;
                            TextView textView2 = textView;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, textView2.getLayoutParams());
                            textView.setMaxLines(c2185408aX.LJ);
                            textView.setText(c2185408aX.LIZIZ);
                        }
                    });
                }
            }
            TransitionManager.beginDelayedTransition(c2185408aX.LJFF, transition);
        }
    }
}
