package com.bytedance.android.live.effect.sticker.ui;

import X.C0XNL;
import X.InterfaceC1280804t1;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class StickerSearchBox extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public InterfaceC1280804t1 d;

    private final View getEditCover() {
        return (View) this.c.getValue();
    }

    public final ImageView getBtnClear() {
        return (ImageView) this.b.getValue();
    }

    public final String getContent() {
        return getEditText().getText().toString();
    }

    public final EditText getEditText() {
        return (EditText) this.a.getValue();
    }

    public final void I1() {
        getEditText().setText(getEditText().getText());
        getEditText().setSelection(getEditText().getText().length());
    }

    public final void E1(boolean z) {
        getEditText().setCursorVisible(z);
    }

    public final void setOnChangeListener(InterfaceC1280804t1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    public final void H1(boolean z) {
        getEditCover().setVisibility(0);
    }

    public final void setEditTextOnKeyListener(View.OnKeyListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getEditText().setOnKeyListener(listener);
    }

    public final void setSearchHint(String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        getEditText().setHint(hint);
    }

    public final void D1(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        getEditText().setText(content);
        getEditText().setSelection(getEditText().getText().length());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.StickerSearchBox", "com_bytedance_android_live_effect_sticker_ui_StickerSearchBox_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerSearchBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerSearchBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 56));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 54));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 55));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d3b39, this);
        getEditText().addTextChangedListener(new TextWatcher() { // from class: X.04t3
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
            @Override // android.text.TextWatcher
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void afterTextChanged(android.text.Editable r5) {
                /*
                    r4 = this;
                    r3 = 0
                    if (r5 == 0) goto L2d
                    int r0 = r5.length()
                    r2 = 1
                    if (r0 != 0) goto L2d
                La:
                    com.bytedance.android.live.effect.sticker.ui.StickerSearchBox r0 = r4.a
                    android.widget.ImageView r1 = r0.getBtnClear()
                    if (r2 == 0) goto L2b
                    r0 = 8
                L14:
                    r1.setVisibility(r0)
                    com.bytedance.android.live.effect.sticker.ui.StickerSearchBox r0 = r4.a
                    X.04t1 r1 = r0.d
                    if (r1 == 0) goto L2a
                    if (r5 == 0) goto L25
                    java.lang.String r0 = r5.toString()
                    if (r0 != 0) goto L27
                L25:
                    java.lang.String r0 = ""
                L27:
                    r1.LIZJ(r0, r2, r3)
                L2a:
                    return
                L2b:
                    r0 = 0
                    goto L14
                L2d:
                    r2 = 0
                    goto La
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1281004t3.afterTextChanged(android.text.Editable):void");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getEditText(), new ACListenerS40S0100000_2(this, 332));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getEditCover(), new ACListenerS40S0100000_2(this, 333));
        getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.04t2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                InterfaceC1280804t1 interfaceC1280804t1 = this.a.d;
                if (interfaceC1280804t1 != null) {
                    interfaceC1280804t1.LIZ(z);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getBtnClear(), new ACListenerS40S0100000_2(this, 334));
    }
}
