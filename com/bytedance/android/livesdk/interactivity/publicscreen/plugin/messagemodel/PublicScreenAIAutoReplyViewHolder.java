package com.bytedance.android.livesdk.interactivity.publicscreen.plugin.messagemodel;

import X.AbstractC1586930rI0;
import X.AbstractC1589150rLa;
import X.C04AJ;
import X.C1214250hau;
import X.C1414610mo4;
import X.C1578100r3l;
import X.C1587980rJh;
import X.C1588470rKU;
import X.C1592380rQn;
import X.InterfaceC1585630rFu;
import X.InterfaceC1588860rL7;
import X.InterfaceC1588880rL9;
import X.InterfaceC1589290rLo;
import X.InterfaceC1589330rLs;
import X.InterfaceC1702406ep;
import X.ViewOnLongClickListenerC1385205Nn;
import Y.ACListenerS40S0100000_2;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PublicScreenAIAutoReplyViewHolder extends AbstractC1589150rLa implements C04AJ {
    public final TextView b;
    public final LinearLayout c;
    public final InterfaceC1589330rLs d;
    public final NoMoreSpaceTextView e;
    public View.OnClickListener f;
    public final ViewOnLongClickListenerC1385205Nn g;
    public final C1587980rJh h;
    public InterfaceC1588860rL7<AbstractC1586930rI0> i;
    public final Function0<AbstractC1586930rI0> j;
    public final Function1<AbstractC1586930rI0, Unit> k;

    public final void j2(InterfaceC1588860rL7<AbstractC1586930rI0> renderTextProcessor) {
        Intrinsics.checkNotNullParameter(renderTextProcessor, "renderTextProcessor");
        this.i = renderTextProcessor;
        View.OnClickListener onClickListenerLIZJ = renderTextProcessor.LIZJ(this.h);
        this.f = onClickListenerLIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, onClickListenerLIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.e, this.g);
        this.e.setMovementMethod(new C1214250hau());
        this.e.setHighlightColor(0);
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
        AbstractC1586930rI0 abstractC1586930rI0Invoke = this.j.invoke();
        if (interfaceC1588880rL9LLJI != null && abstractC1586930rI0Invoke != null) {
            AbstractC1586930rI0 abstractC1586930rI0 = abstractC1586930rI0Invoke;
            int action = ev.getAction();
            if (action != 0) {
                if (action != 1 && action != 3) {
                    return;
                }
                i2(interfaceC1588880rL9LLJI, abstractC1586930rI0, false);
                return;
            }
            i2(interfaceC1588880rL9LLJI, abstractC1586930rI0, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0rJh] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.05Nn, android.view.View$OnLongClickListener] */
    public PublicScreenAIAutoReplyViewHolder(View itemView) {
        InterfaceC1589330rLs interfaceC1589330rLs;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vyy);
        this.b = textView;
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ao2);
        this.c = linearLayout;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cg);
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC1589330rLs) {
            interfaceC1589330rLs = (InterfaceC1589330rLs) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            interfaceC1589330rLs = null;
        }
        this.d = interfaceC1589330rLs;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        NoMoreSpaceTextView noMoreSpaceTextView = (NoMoreSpaceTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = noMoreSpaceTextView;
        this.j = new ALambdaS863S0100000_32(this, 298);
        this.k = new ALambdaS916S0100000_32(this, 845);
        ?? r3 = new View.OnLongClickListener() { // from class: X.05Nn
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1385205Nn.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1385205Nn viewOnLongClickListenerC1385205Nn, View view) {
                boolean zLJIILIIL;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1385205Nn.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.plu.mes56.PublicScreenAIAutoReplyViewHolder$1", "com_bytedance_android_livesdk_interactivity_publicscreen_plugin_messagemodel_PublicScreenAIAutoReplyViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC1385205Nn.getClass();
                Intrinsics.checkNotNullParameter(view, "view");
                AbstractC1586930rI0 abstractC1586930rI0Invoke = viewOnLongClickListenerC1385205Nn.a.j.invoke();
                if (abstractC1586930rI0Invoke != null) {
                    zLJIILIIL = abstractC1586930rI0Invoke.LJIILIIL(view);
                } else {
                    zLJIILIIL = false;
                }
                Boolean boolValueOf = Boolean.valueOf(zLJIILIIL);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.g = r3;
        this.f = new ACListenerS40S0100000_2(this, 767);
        this.h = new InterfaceC1589290rLo() { // from class: X.0rJh
            @Override // X.InterfaceC1589290rLo
            public final void onViewClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                AbstractC1586930rI0 abstractC1586930rI0Invoke = this.LIZ.j.invoke();
                if (abstractC1586930rI0Invoke != null) {
                    abstractC1586930rI0Invoke.LJIIL(view, null, null);
                }
            }

            @Override // X.InterfaceC1589290rLo
            public final boolean LIZ(View view, InterfaceC1581150r8g action, ClickableSpan span) {
                boolean zLJIILJJIL;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(span, "span");
                AbstractC1586930rI0 abstractC1586930rI0Invoke = this.LIZ.j.invoke();
                if (abstractC1586930rI0Invoke != null) {
                    zLJIILJJIL = abstractC1586930rI0Invoke.LJIILJJIL(view, action);
                    if (zLJIILJJIL) {
                        return zLJIILJJIL;
                    }
                } else {
                    zLJIILJJIL = false;
                }
                if (action instanceof InterfaceC1586860rHt) {
                    return C1590930rOS.LIZ((InterfaceC1586860rHt) action);
                }
                return zLJIILJJIL;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(linearLayout, r3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this.f);
        linearLayout.setAlpha(1.0f);
        C1592380rQn.LIZ(noMoreSpaceTextView);
        if (C1414610mo4.LIZ.getValue().booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setImportantForAccessibility(2);
            }
            noMoreSpaceTextView.setFocusable(true);
        }
        if (new SettingKey<Boolean>() { // from class: X.0820
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            textView.setSingleLine();
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public final void i2(InterfaceC1588880rL9 textMessageConfig, AbstractC1586930rI0 model, boolean z) {
        Intrinsics.checkNotNullParameter(textMessageConfig, "textMessageConfig");
        Intrinsics.checkNotNullParameter(model, "model");
        int iLIZ = C1588470rKU.LIZ(z, null, textMessageConfig);
        LinearLayout backgroundView = this.c;
        Intrinsics.checkNotNullExpressionValue(backgroundView, "backgroundView");
        C1588470rKU.LJFF(iLIZ, backgroundView);
    }
}
