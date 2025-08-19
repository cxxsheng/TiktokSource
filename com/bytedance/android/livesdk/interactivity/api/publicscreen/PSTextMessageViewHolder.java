package com.bytedance.android.livesdk.interactivity.api.publicscreen;

import X.AbstractC1586930rI0;
import X.AbstractC1589150rLa;
import X.C04AJ;
import X.C1214250hau;
import X.C1414610mo4;
import X.C1578100r3l;
import X.C1586990rI6;
import X.C1587970rJg;
import X.C1588470rKU;
import X.C1588990rLK;
import X.C1589280rLn;
import X.C1589400rLz;
import X.C1592380rQn;
import X.C1592390rQo;
import X.C1592560rR5;
import X.InterfaceC1385405Np;
import X.InterfaceC1585630rFu;
import X.InterfaceC1586920rHz;
import X.InterfaceC1588860rL7;
import X.InterfaceC1588880rL9;
import X.InterfaceC1589170rLc;
import X.InterfaceC1589290rLo;
import X.InterfaceC1589330rLs;
import X.InterfaceC1702406ep;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PSTextMessageViewHolder;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class PSTextMessageViewHolder extends AbstractC1589150rLa implements C04AJ, InterfaceC1586920rHz {
    public final InterfaceC1589330rLs b;
    public final NoMoreSpaceTextView c;
    public final C1587970rJg d;
    public View.OnClickListener e;
    public InterfaceC1588860rL7<AbstractC1586930rI0> f;
    public final Function0<AbstractC1586930rI0> g;
    public final Function1<AbstractC1586930rI0, Unit> h;
    public boolean i;

    @Override // X.InterfaceC1586920rHz
    public final void updateBackground() {
        AbstractC1586930rI0 abstractC1586930rI0;
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ;
        InterfaceC1585630rFu value;
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI;
        Object obj = this.g;
        if ((obj instanceof AbstractC1586930rI0) && (abstractC1586930rI0 = (AbstractC1586930rI0) obj) != null && (interfaceC1702406epLIZ = C1578100r3l.LIZ(null)) != null && (value = interfaceC1702406epLIZ.getValue()) != null && (interfaceC1588880rL9LLJI = value.LLJI()) != null) {
            if (!this.i && !abstractC1586930rI0.LJIIIIZZ) {
                j2(interfaceC1588880rL9LLJI, abstractC1586930rI0, false);
            } else {
                j2(interfaceC1588880rL9LLJI, abstractC1586930rI0, true);
            }
        }
    }

    public final void k2(InterfaceC1588860rL7<AbstractC1586930rI0> renderTextProcessor) {
        Intrinsics.checkNotNullParameter(renderTextProcessor, "renderTextProcessor");
        this.f = renderTextProcessor;
        View.OnClickListener onClickListenerLIZJ = renderTextProcessor.LIZJ(this.d);
        this.e = onClickListenerLIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, onClickListenerLIZJ);
        this.c.setMovementMethod(new C1214250hau());
        this.c.setHighlightColor(0);
    }

    @Override // X.C04AJ
    public void onDispatchTouchEvent(MotionEvent ev) {
        InterfaceC1585630rFu value;
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI = null;
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ = C1578100r3l.LIZ(null);
        if (interfaceC1702406epLIZ != null && (value = interfaceC1702406epLIZ.getValue()) != null) {
            interfaceC1588880rL9LLJI = value.LLJI();
        }
        AbstractC1586930rI0 abstractC1586930rI0Invoke = this.g.invoke();
        if (interfaceC1588880rL9LLJI != null && abstractC1586930rI0Invoke != null) {
            int action = ev.getAction();
            if (action != 0) {
                if (action == 3) {
                    this.i = false;
                    updateBackground();
                    return;
                }
                return;
            }
            this.i = true;
            updateBackground();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0rJg] */
    public PSTextMessageViewHolder(View itemView, final InterfaceC1385405Np interfaceC1385405Np) {
        InterfaceC1589330rLs interfaceC1589330rLs;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cg);
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC1589330rLs) {
            interfaceC1589330rLs = (InterfaceC1589330rLs) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            interfaceC1589330rLs = null;
        }
        this.b = interfaceC1589330rLs;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        NoMoreSpaceTextView noMoreSpaceTextView = (NoMoreSpaceTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = noMoreSpaceTextView;
        this.g = new ALambdaS863S0100000_32(this, 210);
        this.h = new ALambdaS916S0100000_32(this, 491);
        this.d = new InterfaceC1589290rLo() { // from class: X.0rJg
            @Override // X.InterfaceC1589290rLo
            public final void onViewClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                AbstractC1586930rI0 abstractC1586930rI0Invoke = this.LIZ.g.invoke();
                if (abstractC1586930rI0Invoke != null) {
                    abstractC1586930rI0Invoke.LJIIL(view, this.LIZ, interfaceC1385405Np);
                }
                PSTextMessageViewHolder pSTextMessageViewHolder = this.LIZ;
                pSTextMessageViewHolder.i = false;
                pSTextMessageViewHolder.updateBackground();
            }

            @Override // X.InterfaceC1589290rLo
            public final boolean LIZ(View view, InterfaceC1581150r8g action, ClickableSpan span) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(span, "span");
                PSTextMessageViewHolder pSTextMessageViewHolder = this.LIZ;
                boolean zLJIILJJIL = false;
                pSTextMessageViewHolder.i = false;
                pSTextMessageViewHolder.updateBackground();
                AbstractC1586930rI0 abstractC1586930rI0Invoke = this.LIZ.g.invoke();
                if (abstractC1586930rI0Invoke == null || !(zLJIILJJIL = abstractC1586930rI0Invoke.LJIILJJIL(view, action))) {
                    if (action instanceof InterfaceC1586860rHt) {
                        return C1590930rOS.LIZ((InterfaceC1586860rHt) action);
                    }
                    return zLJIILJJIL;
                }
                return zLJIILJJIL;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(noMoreSpaceTextView, new View.OnLongClickListener() { // from class: X.05No
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1385305No.class.getName());
                return LIZ(this, view);
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static boolean LIZ(X.ViewOnLongClickListenerC1385305No r5, android.view.View r6) {
                /*
                    X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4f
                    boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4f
                    if (r0 == 0) goto L5b
                    X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4f
                    boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4f
                    if (r0 == 0) goto L5b
                    java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L4f
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4f
                    r2.<init>()     // Catch: java.lang.Exception -> L4f
                    long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L4f
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    java.lang.String r0 = ",3,"
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L4f
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    r1 = 44
                    r2.append(r1)     // Catch: java.lang.Exception -> L4f
                    if (r6 == 0) goto L32
                    goto L34
                L32:
                    r0 = 0
                    goto L3c
                L34:
                    java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L4f
                    java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L4f
                L3c:
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    r2.append(r1)     // Catch: java.lang.Exception -> L4f
                    r2.append(r3)     // Catch: java.lang.Exception -> L4f
                    java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L4f
                    X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L4f
                    r0.LIZ(r1)     // Catch: java.lang.Exception -> L4f
                    goto L5b
                L4f:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.li.int.api.pub.PSTextMessageViewHolder$2"
                    java.lang.String r2 = "com_bytedance_android_livesdk_interactivity_api_publicscreen_PSTextMessageViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                L5b:
                    r5.getClass()
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.bytedance.android.livesdk.interactivity.api.publicscreen.PSTextMessageViewHolder r0 = r5.a
                    kotlin.jvm.functions.Function0<X.0rI0> r0 = r0.g
                    java.lang.Object r0 = r0.invoke()
                    X.0rI0 r0 = (X.AbstractC1586930rI0) r0
                    r2 = 0
                    if (r0 == 0) goto L89
                    boolean r0 = r0.LJIILIIL(r6)
                    r1 = 1
                    if (r0 != r1) goto L89
                L77:
                    com.bytedance.android.livesdk.interactivity.api.publicscreen.PSTextMessageViewHolder r0 = r5.a
                    r0.i = r2
                    r0.updateBackground()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                    if (r0 == 0) goto L8b
                    boolean r0 = r0.booleanValue()
                    return r0
                L89:
                    r1 = 0
                    goto L77
                L8b:
                    java.lang.NullPointerException r1 = new java.lang.NullPointerException
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnLongClickListenerC1385305No.LIZ(X.05No, android.view.View):boolean");
            }
        });
        noMoreSpaceTextView.setAlpha(1.0f);
        C1592380rQn.LIZ(noMoreSpaceTextView);
        if (C1414610mo4.LIZ.getValue().booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setImportantForAccessibility(2);
            }
            noMoreSpaceTextView.setFocusable(true);
        }
    }

    public final void i2(AbstractC1586930rI0 model, C1588990rLK c1588990rLK) {
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI;
        C1589280rLn c1589280rLnLIZ;
        CharSequence charSequence;
        Spanned spanned;
        C1586990rI6 c1586990rI6;
        InterfaceC1585630rFu value;
        Intrinsics.checkNotNullParameter(model, "model");
        this.h.invoke(model);
        InterfaceC1589330rLs interfaceC1589330rLs = this.b;
        if (interfaceC1589330rLs != null) {
            interfaceC1589330rLs.setDispatchCallback(this);
        }
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ = C1578100r3l.LIZ(null);
        if (interfaceC1702406epLIZ != null && (value = interfaceC1702406epLIZ.getValue()) != null) {
            interfaceC1588880rL9LLJI = value.LLJI();
        } else {
            interfaceC1588880rL9LLJI = null;
        }
        boolean z = false;
        if (interfaceC1588880rL9LLJI != null) {
            model.LJIIJJI().LIZ.LIZIZ = C1588470rKU.LIZJ(interfaceC1588880rL9LLJI, model);
            j2(interfaceC1588880rL9LLJI, model, false);
        }
        InterfaceC1588860rL7<AbstractC1586930rI0> interfaceC1588860rL7 = this.f;
        if (interfaceC1588860rL7 != null) {
            c1589280rLnLIZ = interfaceC1588860rL7.LIZ(model, new C1589400rLz(false), new InterfaceC1589170rLc<AbstractC1586930rI0>() { // from class: X.0rL0
                @Override // X.InterfaceC1589170rLc
                public final void LIZ(AbstractC1586930rI0 message, C1589280rLn rendResult) {
                    Spanned spanned2;
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    C1592390rQo c1592390rQo = C1592380rQn.LIZ;
                    NoMoreSpaceTextView noMoreSpaceTextView = this.LIZ.c;
                    CharSequence charSequence2 = rendResult.LIZ;
                    if (charSequence2 == null) {
                        charSequence2 = "";
                    }
                    C1592380rQn.LIZIZ(noMoreSpaceTextView, charSequence2);
                    NoMoreSpaceTextView noMoreSpaceTextView2 = this.LIZ.c;
                    C1592560rR5 c1592560rR5 = C1592560rR5.LIZ;
                    CharSequence text = noMoreSpaceTextView2.getText();
                    if (text instanceof Spanned) {
                        spanned2 = (Spanned) text;
                    } else {
                        spanned2 = null;
                    }
                    c1592560rR5.getClass();
                    C1592560rR5.LIZ(spanned2, noMoreSpaceTextView2, null);
                }
            });
        } else {
            c1589280rLnLIZ = null;
        }
        NoMoreSpaceTextView noMoreSpaceTextView = this.c;
        if (c1589280rLnLIZ != null && (c1586990rI6 = c1589280rLnLIZ.LIZIZ) != null && c1586990rI6.LIZ) {
            z = true;
        }
        noMoreSpaceTextView.setAlwaysInvalidate(z);
        C1592390rQo c1592390rQo = C1592380rQn.LIZ;
        NoMoreSpaceTextView noMoreSpaceTextView2 = this.c;
        if (c1589280rLnLIZ == null || (charSequence = c1589280rLnLIZ.LIZ) == null) {
            charSequence = "";
        }
        C1592380rQn.LIZIZ(noMoreSpaceTextView2, charSequence);
        NoMoreSpaceTextView noMoreSpaceTextView3 = this.c;
        C1592560rR5 c1592560rR5 = C1592560rR5.LIZ;
        CharSequence text = noMoreSpaceTextView3.getText();
        if (text instanceof Spanned) {
            spanned = (Spanned) text;
        } else {
            spanned = null;
        }
        c1592560rR5.getClass();
        C1592560rR5.LIZ(spanned, noMoreSpaceTextView3, null);
        NoMoreSpaceTextView noMoreSpaceTextView4 = this.c;
        if (c1588990rLK != null) {
            c1588990rLK.LIZ(noMoreSpaceTextView4, true);
        }
        InterfaceC1588860rL7<AbstractC1586930rI0> interfaceC1588860rL72 = this.f;
        if (interfaceC1588860rL72 != null) {
            interfaceC1588860rL72.LIZIZ(model);
        }
        model.getClass();
    }

    public void j2(InterfaceC1588880rL9 textMessageConfig, AbstractC1586930rI0 model, boolean z) {
        Intrinsics.checkNotNullParameter(textMessageConfig, "textMessageConfig");
        Intrinsics.checkNotNullParameter(model, "model");
        C1588470rKU.LJFF(C1588470rKU.LIZ(z, null, textMessageConfig), this.c);
    }
}
