package com.bytedance.alligator.tools.now.camera.ui;

import X.C0XNL;
import X.C1771850w6G;
import X.C1883090yzg;
import X.InterfaceC1773660w9B;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.ui.NotesMomentBubble;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class NotesMomentBubble extends LinearLayout {
    public final float a;
    public final float b;
    public final int c;
    public final FrameLayout d;
    public final EditText e;
    public final FrameLayout f;
    public C1883090yzg g;
    public final List<InterfaceC1773660w9B> h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1771850w6G.LIZ("NotesMoment", "NotesMomentBubble onDetachedFromWindow");
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.e.setOnFocusChangeListener(onFocusChangeListener);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, onClickListener);
    }

    public final void LIZ(int i) {
        C1883090yzg c1883090yzg = new C1883090yzg(i, new ALambdaS919S0100000_35(this, 84));
        this.g = c1883090yzg;
        this.e.setFilters(new C1883090yzg[]{c1883090yzg});
    }

    public final void setBubbleText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            C1883090yzg c1883090yzg = this.g;
            if (c1883090yzg == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filter");
                c1883090yzg = null;
            }
            c1883090yzg.c = 0;
        }
        this.e.setText(text);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ui.NotesMomentBubble", "com_bytedance_alligator_tools_now_camera_ui_NotesMomentBubble_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesMomentBubble(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float fDp2px = DuxUnitExtensionKt.dp2px(20.0f);
        float fDp2px2 = DuxUnitExtensionKt.dp2px(16.0f);
        this.a = 17.0f;
        this.b = 15.0f;
        int iDp2px = DuxUnitExtensionKt.dp2px(132);
        this.c = iDp2px;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061501);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061502);
        String string = context.getString(R.string.__res_0x7f116458);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.h = new ArrayList();
        LinearLayout.inflate(context, R.layout.__res_0x7f0d2034, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sfv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sfu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        final EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = editText;
        FrameLayout frameLayout2 = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
        frameLayout2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0829c2));
        this.f = frameLayout2;
        setOrientation(1);
        addView(frameLayout2);
        frameLayout2.setImportantForAccessibility(2);
        editText.setHint(string);
        editText.setTextSize(1, 17.0f);
        editText.setLineSpacing(7.0f, 1.4117647f);
        editText.setGravity(8388611);
        editText.setMinHeight(DuxUnitExtensionKt.dp2px(76));
        editText.setMinWidth(DuxUnitExtensionKt.dp2px(96));
        editText.setMaxWidth(DuxUnitExtensionKt.dp2px(BuildConfig.VERSION_CODE));
        editText.getLayoutParams().width = iDp2px;
        int i = (int) fDp2px;
        int i2 = (int) fDp2px2;
        editText.setPadding(i, i2, i, i2);
        editText.setMaxLines(4);
        editText.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        editText.addTextChangedListener(new TextWatcher() { // from class: X.0w9C
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                int i3;
                if (editable == null) {
                    EditText editText2 = editText;
                    NotesMomentBubble notesMomentBubble = this.a;
                    editText2.setTextSize(1, notesMomentBubble.a);
                    int i4 = notesMomentBubble.c;
                    ViewGroup.LayoutParams layoutParams2 = notesMomentBubble.e.getLayoutParams();
                    layoutParams2.width = i4;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(notesMomentBubble.e, layoutParams2);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NotesMomentBubble afterTextChanged filter.length -> ");
                C1883090yzg c1883090yzg = this.a.g;
                if (c1883090yzg == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filter");
                    c1883090yzg = null;
                }
                sb.append(c1883090yzg.c);
                C1771850w6G.LIZ("NotesMoment", StringBuilderCache.release(sb));
                C1883090yzg c1883090yzg2 = this.a.g;
                if (c1883090yzg2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filter");
                    c1883090yzg2 = null;
                }
                if (c1883090yzg2.c == 0) {
                    editText.setGravity(8388627);
                    editText.setTextSize(1, this.a.a);
                    i3 = this.a.c;
                } else {
                    C1883090yzg c1883090yzg3 = this.a.g;
                    if (c1883090yzg3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filter");
                        c1883090yzg3 = null;
                    }
                    if (c1883090yzg3.c < 17) {
                        editText.setGravity(17);
                        editText.setTextSize(1, this.a.a);
                    } else {
                        editText.setGravity(17);
                        editText.setTextSize(1, this.a.b);
                    }
                    i3 = -2;
                }
                NotesMomentBubble notesMomentBubble2 = this.a;
                ViewGroup.LayoutParams layoutParams3 = notesMomentBubble2.e.getLayoutParams();
                layoutParams3.width = i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(notesMomentBubble2.e, layoutParams3);
                final EditText editText3 = editText;
                TimonTransmit.android_view_View_post(editText3, new Runnable() { // from class: X.0BPe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (editText3.getLineCount() >= 2) {
                            editText3.setLineSpacing(6.0f, 1.0f);
                        } else {
                            editText3.setLineSpacing(7.0f, 1.0f);
                        }
                    }
                });
                NotesMomentBubble notesMomentBubble3 = this.a;
                Iterator it = ((ArrayList) notesMomentBubble3.h).iterator();
                while (it.hasNext()) {
                    InterfaceC1773660w9B interfaceC1773660w9B = (InterfaceC1773660w9B) it.next();
                    String string2 = editable.toString();
                    C1883090yzg c1883090yzg4 = notesMomentBubble3.g;
                    if (c1883090yzg4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filter");
                        c1883090yzg4 = null;
                    }
                    interfaceC1773660w9B.LIZIZ(c1883090yzg4.c, string2);
                }
            }
        });
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(16.0f));
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        frameLayout.setBackground(gradientDrawable);
        editText.setBackground(gradientDrawable);
    }
}
