package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.forms.DuxBoxInputView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841060WsH extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public String e;
    public Function1<? super String, Unit> f;
    public Function1<? super String, Unit> g;
    public boolean h;

    public final boolean getHasInputText() {
        return this.h;
    }

    private final LinearLayout getButtonLayout() {
        return (LinearLayout) this.c.getValue();
    }

    private final LinearLayout getTextButton() {
        return (LinearLayout) this.a.getValue();
    }

    private final LinearLayout getVideoButton() {
        return (LinearLayout) this.b.getValue();
    }

    public final DuxBoxInputView getInputArea() {
        return (DuxBoxInputView) this.d.getValue();
    }

    public final void LIZ() {
        getInputArea().getEditText().clearFocus();
        KeyboardUtils.dismissKeyboard(getInputArea().getEditText());
    }

    public final void setHasInputText(boolean z) {
        this.h = z;
    }

    public final void setTextQuestionClickCallback(Function1<? super String, Unit> textQuestionClick) {
        Intrinsics.checkNotNullParameter(textQuestionClick, "textQuestionClick");
        this.f = textQuestionClick;
    }

    public final void setVideoQuestionClickCallback(Function1<? super String, Unit> videoQuestionClick) {
        Intrinsics.checkNotNullParameter(videoQuestionClick, "videoQuestionClick");
        this.g = videoQuestionClick;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.qa.ask.QuestionAskBottomView", "com_ss_android_ugc_aweme_following_qa_ask_QuestionAskBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C841060WsH(Context context) throws Resources.NotFoundException {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 417));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 418));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 415));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 416));
        this.e = "";
        setOrientation(1);
        final int max = C841080WsJ.LIZ.getMax();
        DuxBoxInputView inputArea = getInputArea();
        C841050WsG c841050WsG = new C841050WsG(0);
        String string = context.getString(R.string.__res_0x7f11324a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c841050WsG.LJ = string;
        c841050WsG.LIZLLL = Integer.valueOf(max);
        c841050WsG.LJI = new TextWatcher() { // from class: X.0WsI
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                int length;
                Editable text = this.a.getInputArea().getEditText().getText();
                if (text != null) {
                    length = text.length();
                } else {
                    length = 0;
                }
                if (length > max) {
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f113249);
                    int selectionEnd = Selection.getSelectionEnd(text);
                    String strSubstring = String.valueOf(text).substring(0, max);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    this.a.getInputArea().getEditText().setText(strSubstring);
                    text = this.a.getInputArea().getEditText().getText();
                    if (text != null) {
                        if (selectionEnd > text.length()) {
                            selectionEnd = text.length();
                        }
                        Selection.setSelection(text, selectionEnd);
                    }
                }
                this.a.e = String.valueOf(text);
                this.a.setHasInputText(true);
            }
        };
        inputArea.updateConfig(c841050WsG.LIZ());
        inputArea.getEditText().setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
        inputArea.getEditText().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        inputArea.setMinHeight(UnitUtils.dp2px(42.0d));
        ViewGroup inputContainer = inputArea.getInputContainer();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGReverse));
        inputContainer.setBackground(gradientDrawable);
        inputArea.getInputContainer().setPadding(0, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = UnitUtils.dp2px(8.0d);
        layoutParams.bottomMargin = UnitUtils.dp2px(8.0d);
        layoutParams.leftMargin = UnitUtils.dp2px(16.0d);
        layoutParams.rightMargin = UnitUtils.dp2px(16.0d);
        addView(inputArea, layoutParams);
        View view = new View(context);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2));
        view.setBackground(gradientDrawable2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = UnitUtils.dp2px(8.0d);
        layoutParams2.height = UnitUtils.dp2px(0.5d);
        addView(view, layoutParams2);
        LinearLayout buttonLayout = getButtonLayout();
        LinearLayout textButton = getTextButton();
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.setGravity(17);
        dmtTextView.setTextSize(13.0f);
        dmtTextView.getPaint().setFakeBoldText(true);
        dmtTextView.setText(R.string.__res_0x7f11323e);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
        textButton.addView(dmtTextView);
        textButton.setGravity(17);
        textButton.setPadding(UnitUtils.dp2px(12.0d), 0, UnitUtils.dp2px(12.0d), 0);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        float f = 8;
        gradientDrawable3.setCornerRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInputReverse));
        textButton.setBackground(gradientDrawable3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textButton, new ACListenerS16S0200000_2(textButton, this, 572));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, UnitUtils.dp2px(36.0d));
        layoutParams3.weight = 1.0f;
        layoutParams3.gravity = 81;
        layoutParams3.setMarginStart(UnitUtils.dp2px(8.0d));
        layoutParams3.bottomMargin = UnitUtils.dp2px(12.0d);
        buttonLayout.addView(textButton, layoutParams3);
        LinearLayout buttonLayout2 = getButtonLayout();
        LinearLayout videoButton = getVideoButton();
        DmtTextView dmtTextView2 = new DmtTextView(context);
        dmtTextView2.setGravity(17);
        dmtTextView2.setTextSize(13.0f);
        dmtTextView2.getPaint().setFakeBoldText(true);
        dmtTextView2.setText(R.string.__res_0x7f11323f);
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        videoButton.addView(dmtTextView2);
        videoButton.setGravity(17);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setCornerRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
        videoButton.setBackground(gradientDrawable4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoButton, new ACListenerS16S0200000_2(videoButton, this, 571));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, UnitUtils.dp2px(36.0d));
        layoutParams4.weight = 3.0f;
        layoutParams4.gravity = 81;
        layoutParams4.setMarginStart(UnitUtils.dp2px(8.0d));
        layoutParams4.setMarginEnd(UnitUtils.dp2px(8.0d));
        layoutParams4.bottomMargin = UnitUtils.dp2px(12.0d);
        buttonLayout2.addView(videoButton, layoutParams4);
        LinearLayout buttonLayout3 = getButtonLayout();
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.setMarginStart(UnitUtils.dp2px(8.0d));
        layoutParams5.setMarginEnd(UnitUtils.dp2px(8.0d));
        layoutParams5.topMargin = UnitUtils.dp2px(12.0d);
        layoutParams5.bottomMargin = UnitUtils.dp2px(12.0d);
        addView(buttonLayout3, layoutParams5);
    }
}
