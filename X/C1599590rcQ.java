package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.DisplayItem;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.TextItem;
import com.bytedance.android.live.commonui.LIVE_DISPLAY_TEXT_VIEW_INVALIDATE;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0rcQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599590rcQ extends AppCompatTextView implements InterfaceC1599800rcl {
    public DisplayItem a;
    public InterfaceC1599930rcy b;
    public boolean c;
    public final int d;
    public InterfaceC1599790rck e;
    public int f;
    public final String g;
    public final C1599700rcb h;

    public final InterfaceC1599930rcy getOnSchemaHandleListener() {
        return this.b;
    }

    public final void setOnSchemaHandleListener(InterfaceC1599930rcy interfaceC1599930rcy) {
        this.b = interfaceC1599930rcy;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.c && LIVE_DISPLAY_TEXT_VIEW_INVALIDATE.INSTANCE.getValue().booleanValue()) {
            postInvalidateDelayed(this.d);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.combinedtext.DisplayTextView", "com_bytedance_android_livesdk_interactivity_common_combinedtext_DisplayTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJ(Spannable spannable) {
        StyleSpan[] styleSpanArr;
        if (spannable.length() > 0 && (styleSpanArr = (StyleSpan[]) spannable.getSpans(spannable.length() - 1, spannable.length(), StyleSpan.class)) != null) {
            for (StyleSpan styleSpan : styleSpanArr) {
                if (styleSpan.getStyle() == 2 || styleSpan.getStyle() == 3) {
                    setText(new SpannableStringBuilder(spannable).append((CharSequence) this.g));
                    return;
                }
            }
        }
        setText(spannable);
    }

    @Override // X.InterfaceC1599800rcl
    public final void LIZLLL(DisplayItem displayItem, final InterfaceC1599790rck interfaceC1599790rck) {
        List<ITextPiece> pieces;
        IText text;
        IText text2;
        if (displayItem == null || interfaceC1599790rck == null) {
            return;
        }
        this.e = interfaceC1599790rck;
        if (this.f < 4) {
            TextItem textItem = displayItem.getTextItem();
            if (textItem != null && (text2 = textItem.getText()) != null) {
                pieces = text2.getPieces();
            } else {
                pieces = null;
            }
            if (pieces != null) {
                ITextPiece iTextPiece = pieces.get(0);
                String stringValue = pieces.get(0).getStringValue();
                Intrinsics.checkNotNullExpressionValue(stringValue, "<get-stringValue>(...)");
                iTextPiece.setStringValue(String.valueOf(Integer.parseInt(stringValue) + 1));
            }
            this.a = displayItem;
            if (this.f == 3) {
                TextItem textItem2 = displayItem.getTextItem();
                if (textItem2 != null && (text = textItem2.getText()) != null) {
                    this.a = displayItem;
                    C1589500rM9.LIZIZ(text, new InterfaceC1589520rMB() { // from class: X.0rcR
                        @Override // X.InterfaceC1589520rMB
                        public final void LIZ(IImageModel model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZIZ(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZLLL(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                            LJ(rendResult.LIZ);
                        }

                        /* JADX WARN: Type inference failed for: r5v0, types: [X.0rcg] */
                        public final void LJ(SpannableString spannableString) {
                            this.LIZ.LJIJJ(spannableString);
                            C1599590rcQ c1599590rcQ = this.LIZ;
                            final InterfaceC1599790rck interfaceC1599790rck2 = interfaceC1599790rck;
                            final ?? r5 = new InterfaceC1599780rcj() { // from class: X.0rcg
                                @Override // X.InterfaceC1599780rcj
                                public final void LIZ() {
                                    interfaceC1599790rck2.LIZ();
                                }

                                @Override // X.InterfaceC1599780rcj
                                public final void LIZIZ() {
                                    interfaceC1599790rck2.LIZIZ();
                                }
                            };
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1599590rcQ, "scaleX", 1.0f, 1.25f, 1.0f);
                            objectAnimatorOfFloat.setDuration(150L);
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1599590rcQ, "scaleY", 1.0f, 1.25f, 1.0f);
                            objectAnimatorOfFloat2.setDuration(150L);
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(C1599620rcT.LIZIZ(c1599590rcQ, null), objectAnimatorOfFloat, objectAnimatorOfFloat2);
                            animatorSet.setDuration(300L);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0rcY
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    InterfaceC1599780rcj interfaceC1599780rcj = r5;
                                    if (interfaceC1599780rcj != null) {
                                        interfaceC1599780rcj.LIZIZ();
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    InterfaceC1599780rcj interfaceC1599780rcj = r5;
                                    if (interfaceC1599780rcj != null) {
                                        interfaceC1599780rcj.LIZ();
                                    }
                                }
                            });
                            animatorSet.start();
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            LJ(spannable);
                        }
                    });
                    return;
                }
                return;
            }
            LJIIZILJ(displayItem, this.h, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0rcb] */
    public C1599590rcQ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 50;
        this.g = " ";
        setGravity(17);
        this.h = new InterfaceC1599790rck() { // from class: X.0rcb
            @Override // X.InterfaceC1599790rck
            public final void LIZ() {
            }

            @Override // X.InterfaceC1599790rck
            public final void LIZIZ() {
                C1599590rcQ c1599590rcQ = this.LIZ;
                c1599590rcQ.f++;
                c1599590rcQ.LIZLLL(c1599590rcQ.a, c1599590rcQ.e);
            }
        };
    }

    @Override // X.InterfaceC1599800rcl
    public final void LJIIZILJ(DisplayItem comboItem, final InterfaceC1599790rck comboListener, final boolean z) {
        IText text;
        Intrinsics.checkNotNullParameter(comboItem, "comboItem");
        Intrinsics.checkNotNullParameter(comboListener, "comboListener");
        TextItem textItem = comboItem.getTextItem();
        if (textItem == null || (text = textItem.getText()) == null) {
            return;
        }
        this.a = comboItem;
        C1589500rM9.LIZIZ(text, new InterfaceC1589520rMB() { // from class: X.0rcS
            @Override // X.InterfaceC1589520rMB
            public final void LIZ(IImageModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZIZ(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZLLL(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                LJ(rendResult.LIZ);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0rcf] */
            public final void LJ(SpannableString spannableString) {
                Animator animatorLIZIZ;
                this.LIZ.LJIJJ(spannableString);
                if (!z) {
                    C1599590rcQ c1599590rcQ = this.LIZ;
                    final InterfaceC1599790rck interfaceC1599790rck = comboListener;
                    animatorLIZIZ = C1599620rcT.LIZ(c1599590rcQ, new InterfaceC1599780rcj() { // from class: X.0rce
                        @Override // X.InterfaceC1599780rcj
                        public final void LIZ() {
                            interfaceC1599790rck.LIZ();
                        }

                        @Override // X.InterfaceC1599780rcj
                        public final void LIZIZ() {
                            interfaceC1599790rck.LIZIZ();
                        }
                    });
                } else {
                    C1599590rcQ c1599590rcQ2 = this.LIZ;
                    final InterfaceC1599790rck interfaceC1599790rck2 = comboListener;
                    animatorLIZIZ = C1599620rcT.LIZIZ(c1599590rcQ2, new InterfaceC1599780rcj() { // from class: X.0rcf
                        @Override // X.InterfaceC1599780rcj
                        public final void LIZ() {
                            interfaceC1599790rck2.LIZ();
                        }

                        @Override // X.InterfaceC1599780rcj
                        public final void LIZIZ() {
                            interfaceC1599790rck2.LIZIZ();
                        }
                    });
                }
                animatorLIZIZ.start();
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                LJ(spannable);
            }
        });
    }
}
