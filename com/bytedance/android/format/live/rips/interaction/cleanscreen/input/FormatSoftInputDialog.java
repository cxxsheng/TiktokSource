package com.bytedance.android.format.live.rips.interaction.cleanscreen.input;

import X.C0P9F;
import X.C1484260ocP;
import X.C1594520rUF;
import X.C1621630sBy;
import X.C1E1A;
import X.C1E1U;
import X.C2277311DyA;
import X.C2277931DzA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS59S0100000_22;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.live.rips.api.IFormatLiveInputApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveInputUIApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.EmojiEditText;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.input.FormatSoftInputDialog;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.common.keyboard.KeyBoardObservable;
import com.bytedance.android.live.common.keyboard.KeyBoardObserver;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.text.ILiveSpan;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.Character;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class FormatSoftInputDialog extends DialogFragment implements KeyBoardObserver {
    public FrameLayout bottomPanel;
    public SimpleDraweeView changeModeButton;
    public int constKeyBoardHeight;
    public View contentView;
    public PanelType currentShowType = PanelType.SoftKeyBoard;
    public ConstraintLayout editContainer;
    public EmojiEditText etSoftInput;
    public ConstraintLayout etSoftInputBg;
    public IFormatLiveInputApi formatLiveInputApi;
    public IFormatLiveInputUIApi formatLiveInputUIApi;
    public ConstraintLayout inputRootView;
    public int inputRootViewHeight;
    public int keyboardHeight;
    public FormatLiveServiceLogic liveServiceLogic;
    public FormatLiveLogServiceLogic logServiceLogic;
    public CompositeDisposable mParentCd;
    public int oldInputBlockHeight;
    public MeasureLinearLayout rootView;
    public TextView sendButton;
    public View shadowView;
    public static final C1E1U Companion = new Object() { // from class: X.1E1U
    };
    public static final int SEND_BTN_MARGIN_BOTTOM_FOR_MULTI_LINES = UtilityKotlinExtentionsKt.LJIIJ(24);
    public static final int CHANGE_BTN_MARGIN_BOTTOM_FOR_MULTI_LINES = UtilityKotlinExtentionsKt.LJIIJ(24);

    public final IFormatLiveInputApi getFormatLiveInputApi() {
        return this.formatLiveInputApi;
    }

    public final IFormatLiveInputUIApi getFormatLiveInputUIApi() {
        return this.formatLiveInputUIApi;
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return this.liveServiceLogic;
    }

    public final FormatLiveLogServiceLogic getLogServiceLogic() {
        return this.logServiceLogic;
    }

    public final void switchToVoice() {
        IFormatLiveInputUIApi iFormatLiveInputUIApi = this.formatLiveInputUIApi;
        if (iFormatLiveInputUIApi != null) {
            iFormatLiveInputUIApi.changeToVoice();
        }
        if (getFragmentManager() != null) {
            dismissAllowingStateLoss();
        }
    }

    private final void hideSoftKeyboard() {
        Object systemService;
        InputMethodManager inputMethodManager;
        Context context = getContext();
        EmojiEditText emojiEditText = null;
        if (context != null) {
            systemService = context.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            EmojiEditText emojiEditText2 = this.etSoftInput;
            if (emojiEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            } else {
                emojiEditText = emojiEditText2;
            }
            inputMethodManager.hideSoftInputFromWindow(emojiEditText.getWindowToken(), 0);
        }
    }

    private final void initWindow() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            window.setLayout(-1, -1);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }

    private final void showSoftKeyboard() {
        Object systemService;
        InputMethodManager inputMethodManager;
        Context context = getContext();
        EmojiEditText emojiEditText = null;
        if (context != null) {
            systemService = context.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            EmojiEditText emojiEditText2 = this.etSoftInput;
            if (emojiEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            } else {
                emojiEditText = emojiEditText2;
            }
            inputMethodManager.showSoftInput(emojiEditText, 1);
        }
    }

    private final void registerListeners() {
        EmojiEditText emojiEditText = this.etSoftInput;
        ConstraintLayout constraintLayout = null;
        if (emojiEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            emojiEditText = null;
        }
        emojiEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0aSQ
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (4 != i) {
                    return false;
                }
                EmojiEditText emojiEditText2 = this.a.etSoftInput;
                EmojiEditText emojiEditText3 = null;
                if (emojiEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                    emojiEditText2 = null;
                }
                if (DoubleClickUtil.isDoubleClick(emojiEditText2.getId())) {
                    return true;
                }
                EmojiEditText emojiEditText4 = this.a.etSoftInput;
                if (emojiEditText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                    emojiEditText4 = null;
                }
                Editable text = emojiEditText4.getText();
                Intrinsics.checkNotNull(text);
                if (text.length() == 0) {
                    return true;
                }
                if (StringsKt__StringsKt.trim(text).length() == 0) {
                    EmojiEditText emojiEditText5 = this.a.etSoftInput;
                    if (emojiEditText5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                    } else {
                        emojiEditText3 = emojiEditText5;
                    }
                    emojiEditText3.setText(Editable.Factory.getInstance().newEditable(""));
                    ToastUtil.centerToast(C1621630sBy.LJJIII(com.ss.android.ugc.aweme.R.string.__res_0x7f119771), 0);
                    return true;
                }
                this.a.send(new SpannableString(text));
                return true;
            }
        });
        EmojiEditText emojiEditText2 = this.etSoftInput;
        if (emojiEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            emojiEditText2 = null;
        }
        emojiEditText2.addTextChangedListener(new TextWatcher() { // from class: X.1E1V
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                boolean z;
                EmojiEditText emojiEditText3 = this.a.etSoftInput;
                SimpleDraweeView simpleDraweeView = null;
                if (emojiEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                    emojiEditText3 = null;
                }
                Editable text = emojiEditText3.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    TextView textView = this.a.sendButton;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                        textView = null;
                    }
                    if (textView.getVisibility() == 8) {
                        TextView textView2 = this.a.sendButton;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                            textView2 = null;
                        }
                        UtilityKotlinExtentionsKt.LJIL(textView2);
                        ConstraintLayout constraintLayout2 = this.a.etSoftInputBg;
                        if (constraintLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("etSoftInputBg");
                            constraintLayout2 = null;
                        }
                        constraintLayout2.requestLayout();
                    }
                    SimpleDraweeView simpleDraweeView2 = this.a.changeModeButton;
                    if (simpleDraweeView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("changeModeButton");
                    } else {
                        simpleDraweeView = simpleDraweeView2;
                    }
                    UtilityKotlinExtentionsKt.LJIJI(simpleDraweeView);
                } else {
                    TextView textView3 = this.a.sendButton;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                        textView3 = null;
                    }
                    if (textView3.getVisibility() == 0) {
                        TextView textView4 = this.a.sendButton;
                        if (textView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                            textView4 = null;
                        }
                        UtilityKotlinExtentionsKt.LJIJI(textView4);
                    }
                    SimpleDraweeView simpleDraweeView3 = this.a.changeModeButton;
                    if (simpleDraweeView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("changeModeButton");
                    } else {
                        simpleDraweeView = simpleDraweeView3;
                    }
                    UtilityKotlinExtentionsKt.LJIL(simpleDraweeView);
                }
                this.a.adjustLayoutBaseLineCount();
            }
        });
        TextView textView = this.sendButton;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS59S0100000_22(this, 2));
        SimpleDraweeView simpleDraweeView = this.changeModeButton;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changeModeButton");
            simpleDraweeView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS40S0100000_2(this, 64));
        ConstraintLayout constraintLayout2 = this.inputRootView;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputRootView");
        } else {
            constraintLayout = constraintLayout2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(constraintLayout.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1E1Y
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.updateInputBlockHeight("addOnGlobalLayoutListener");
            }
        });
    }

    public final void adjustLayoutBaseLineCount() {
        EmojiEditText emojiEditText = this.etSoftInput;
        TextView textView = null;
        if (emojiEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            emojiEditText = null;
        }
        int lineCount = 3;
        if (emojiEditText.getLineCount() < 3) {
            EmojiEditText emojiEditText2 = this.etSoftInput;
            if (emojiEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                emojiEditText2 = null;
            }
            lineCount = emojiEditText2.getLineCount();
        }
        EmojiEditText emojiEditText3 = this.etSoftInput;
        if (emojiEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            emojiEditText3 = null;
        }
        emojiEditText3.setHeight(lineCount * C1621630sBy.LIZJ(20.0f));
        SimpleDraweeView simpleDraweeView = this.changeModeButton;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changeModeButton");
            simpleDraweeView = null;
        }
        adjustViewConstraintRule(simpleDraweeView, CHANGE_BTN_MARGIN_BOTTOM_FOR_MULTI_LINES);
        TextView textView2 = this.sendButton;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
        } else {
            textView = textView2;
        }
        adjustViewConstraintRule(textView, SEND_BTN_MARGIN_BOTTOM_FOR_MULTI_LINES);
    }

    private final void initView() {
        CharSequence softInputBufferContent;
        View view = this.contentView;
        SimpleDraweeView simpleDraweeView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.heb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.etSoftInput = (EmojiEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.contentView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, com.ss.android.ugc.aweme.R.id.nh4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.sendButton = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.contentView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, com.ss.android.ugc.aweme.R.id.dso);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.etSoftInputBg = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view4 = this.contentView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, com.ss.android.ugc.aweme.R.id.yok);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.inputRootView = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view5 = this.contentView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, com.ss.android.ugc.aweme.R.id.fnr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.editContainer = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View view6 = this.contentView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, com.ss.android.ugc.aweme.R.id.a_x_res_0x7f0a0c61);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.bottomPanel = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View view7 = this.contentView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, com.ss.android.ugc.aweme.R.id.dbf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.changeModeButton = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View view8 = this.contentView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view8 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, com.ss.android.ugc.aweme.R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        MeasureLinearLayout measureLinearLayout = (MeasureLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.rootView = measureLinearLayout;
        if (measureLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            measureLinearLayout = null;
        }
        KeyBoardObservable keyBoardObservable = measureLinearLayout.getKeyBoardObservable();
        if (keyBoardObservable != null) {
            keyBoardObservable.register(this);
        }
        View view9 = this.contentView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view9 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, com.ss.android.ugc.aweme.R.id.ly4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.shadowView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, new ACListenerS40S0100000_2(this, 63));
        if (getContext() != null) {
            SimpleDraweeView simpleDraweeView2 = this.changeModeButton;
            if (simpleDraweeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("changeModeButton");
                simpleDraweeView2 = null;
            }
            simpleDraweeView2.setActualImageResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f08204d);
            EmojiEditText emojiEditText = this.etSoftInput;
            if (emojiEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                emojiEditText = null;
            }
            TimonTransmit.android_view_View_postDelayed(emojiEditText, new Runnable() { // from class: X.1E1W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object systemService;
                    final InputMethodManager inputMethodManager;
                    Context context = this.a.getContext();
                    EmojiEditText emojiEditText2 = null;
                    if (context != null) {
                        systemService = context.getSystemService("input_method");
                    } else {
                        systemService = null;
                    }
                    if (systemService instanceof InputMethodManager) {
                        inputMethodManager = (InputMethodManager) systemService;
                    } else {
                        inputMethodManager = null;
                    }
                    if (inputMethodManager != null) {
                        EmojiEditText emojiEditText3 = this.a.etSoftInput;
                        if (emojiEditText3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                            emojiEditText3 = null;
                        }
                        if (!inputMethodManager.showSoftInput(emojiEditText3, 1)) {
                            EmojiEditText emojiEditText4 = this.a.etSoftInput;
                            if (emojiEditText4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                            } else {
                                emojiEditText2 = emojiEditText4;
                            }
                            final FormatSoftInputDialog formatSoftInputDialog = this.a;
                            TimonTransmit.android_view_View_postDelayed(emojiEditText2, new Runnable() { // from class: X.1E1X
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InputMethodManager inputMethodManager2 = inputMethodManager;
                                    EmojiEditText emojiEditText5 = formatSoftInputDialog.etSoftInput;
                                    if (emojiEditText5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                                        emojiEditText5 = null;
                                    }
                                    inputMethodManager2.showSoftInput(emojiEditText5, 1);
                                    formatSoftInputDialog.adjustLayoutBaseLineCount();
                                }
                            }, 100L);
                            return;
                        }
                    }
                    this.a.adjustLayoutBaseLineCount();
                }
            }, 150L);
        }
        EmojiEditText emojiEditText2 = this.etSoftInput;
        if (emojiEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            emojiEditText2 = null;
        }
        emojiEditText2.setFocusable(true);
        EmojiEditText emojiEditText3 = this.etSoftInput;
        if (emojiEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            emojiEditText3 = null;
        }
        emojiEditText3.requestFocus();
        EmojiEditText emojiEditText4 = this.etSoftInput;
        if (emojiEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            emojiEditText4 = null;
        }
        emojiEditText4.setHorizontallyScrolling(false);
        EmojiEditText emojiEditText5 = this.etSoftInput;
        if (emojiEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            emojiEditText5 = null;
        }
        emojiEditText5.setFilters(new C1594520rUF[]{new InputFilter() { // from class: X.0rUF
            public static int LIZIZ(char c) {
                Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(c);
                if (unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A && unicodeBlockOf != Character.UnicodeBlock.GENERAL_PUNCTUATION && unicodeBlockOf != Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION && unicodeBlockOf != Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS) {
                    return 1;
                }
                return 2;
            }

            public static int LIZ(CharSequence charSequence) {
                int iLIZIZ;
                if (charSequence instanceof Spanned) {
                    ILiveSpan[] iLiveSpanArr = (ILiveSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ILiveSpan.class);
                    iLIZIZ = iLiveSpanArr.length * 2;
                    for (int i = 0; i < charSequence.length(); i++) {
                        int length = iLiveSpanArr.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                ILiveSpan iLiveSpan = iLiveSpanArr[i2];
                                Spanned spanned = (Spanned) charSequence;
                                if (spanned.getSpanStart(iLiveSpan) > i || spanned.getSpanEnd(iLiveSpan) <= i) {
                                    i2++;
                                }
                            } else {
                                iLIZIZ += LIZIZ(charSequence.charAt(i));
                                break;
                            }
                        }
                    }
                } else {
                    iLIZIZ = 0;
                    for (int i3 = 0; i3 < charSequence.length(); i3++) {
                        iLIZIZ += LIZIZ(charSequence.charAt(i3));
                    }
                }
                return iLIZIZ;
            }

            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                try {
                    int iLIZ = LIZ(spanned);
                    if (LIZ(charSequence) + iLIZ <= 100) {
                        return charSequence;
                    }
                    int i5 = 100 - iLIZ;
                    StringBuilder sb = new StringBuilder();
                    int iLIZIZ = 0;
                    for (int i6 = 0; i6 < charSequence.length(); i6++) {
                        char cCharAt = charSequence.charAt(i6);
                        iLIZIZ += LIZIZ(cCharAt);
                        if (iLIZIZ > i5) {
                            break;
                        }
                        sb.append(cCharAt);
                    }
                    ToastUtil.centerToast(C1621630sBy.LJJIII(com.ss.android.ugc.aweme.R.string.__res_0x7f119772), 0);
                    if (sb.length() > 0) {
                        int length = sb.length() - 1;
                        if (sb.charAt(length) == '[') {
                            sb.deleteCharAt(length);
                        }
                    }
                    return sb.toString();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.for.ut.FormatToastLengthFilter", "fil", "java/lang/Exception", ProfileManager.VERSION);
                    return charSequence;
                }
            }
        }});
        IFormatLiveInputUIApi iFormatLiveInputUIApi = this.formatLiveInputUIApi;
        if (iFormatLiveInputUIApi != null && (softInputBufferContent = iFormatLiveInputUIApi.getSoftInputBufferContent()) != null && softInputBufferContent.length() > 0) {
            EmojiEditText emojiEditText6 = this.etSoftInput;
            if (emojiEditText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
                emojiEditText6 = null;
            }
            Editable text = emojiEditText6.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            text.insert(0, softInputBufferContent);
        }
        EmojiEditText emojiEditText7 = this.etSoftInput;
        if (emojiEditText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            emojiEditText7 = null;
        }
        Editable text2 = emojiEditText7.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        if (text2.length() > 0) {
            TextView textView = this.sendButton;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                textView = null;
            }
            UtilityKotlinExtentionsKt.LJIL(textView);
            SimpleDraweeView simpleDraweeView3 = this.changeModeButton;
            if (simpleDraweeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("changeModeButton");
            } else {
                simpleDraweeView = simpleDraweeView3;
            }
            UtilityKotlinExtentionsKt.LJIJI(simpleDraweeView);
        }
    }

    public final void setFormatLiveInputApi(IFormatLiveInputApi iFormatLiveInputApi) {
        this.formatLiveInputApi = iFormatLiveInputApi;
    }

    public final void setFormatLiveInputUIApi(IFormatLiveInputUIApi iFormatLiveInputUIApi) {
        this.formatLiveInputUIApi = iFormatLiveInputUIApi;
    }

    public final void setLiveServiceLogic(FormatLiveServiceLogic formatLiveServiceLogic) {
        this.liveServiceLogic = formatLiveServiceLogic;
    }

    public final void setLogServiceLogic(FormatLiveLogServiceLogic formatLiveLogServiceLogic) {
        this.logServiceLogic = formatLiveLogServiceLogic;
    }

    public final void setParentCompositeDisposable(CompositeDisposable compositeDisposable) {
        this.mParentCd = compositeDisposable;
    }

    private final boolean checkKeyboardHeightValid(int i) {
        if (i < (C1621630sBy.LJIL() / 3) * 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, com.ss.android.ugc.aweme.R.style.__res_0x7f120bd6);
    }

    @JvmStatic
    public static final FormatSoftInputDialog newInstance(Bundle bundle) {
        Companion.getClass();
        FormatSoftInputDialog formatSoftInputDialog = new FormatSoftInputDialog();
        if (bundle == null) {
            bundle = new Bundle();
        }
        formatSoftInputDialog.setArguments(bundle);
        return formatSoftInputDialog;
    }

    public final void send(final SpannableString spannableString) {
        FormatLiveLogServiceLogic formatLiveLogServiceLogic = this.logServiceLogic;
        if (formatLiveLogServiceLogic != null) {
            KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
            formatLiveLogServiceLogic.LJIJ("format_live_tech_send_message", null);
        }
        IFormatLiveInputApi iFormatLiveInputApi = this.formatLiveInputApi;
        if (iFormatLiveInputApi != null) {
            String string = spannableString.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            iFormatLiveInputApi.sendMessage(string, new C0P9F() { // from class: X.1E1D
                @Override // X.C0P9F
                public final void onSuccess(long j) {
                    this.LIZ.messageOnScreen(spannableString);
                    FormatLiveLogServiceLogic logServiceLogic = this.LIZ.getLogServiceLogic();
                    if (logServiceLogic != null) {
                        KProperty<Object>[] kPropertyArr2 = FormatLiveLogServiceLogic.f;
                        logServiceLogic.LJIJ("format_live_tech_send_message_success", null);
                    }
                    FormatLiveLogServiceLogic logServiceLogic2 = this.LIZ.getLogServiceLogic();
                    if (logServiceLogic2 != null) {
                        FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.SEND_MESSAGE;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        SpannableString spannableString2 = spannableString;
                        linkedHashMap.put("status", ProfileManager.VERSION);
                        String string2 = spannableString2.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        linkedHashMap.put(MiPushMessage.KEY_CONTENT, string2);
                        logServiceLogic2.LJIL(formatLiveMonitorData, linkedHashMap, 0, "");
                    }
                }

                @Override // X.C0P9F
                public final void LIZ(int i, long j, String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("message send ");
                    sb.append(j);
                    sb.append(" failed: ");
                    sb.append(i);
                    sb.append(' ');
                    sb.append(str);
                    C1484260ocP.LIZLLL("FormatSoftInputDialog", StringBuilderCache.release(sb), false);
                    TransmitHandler transmitHandler = FormatUtil.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("chat消息发送失败: ");
                    sb2.append(i);
                    FormatUtil.LJIIZILJ(StringBuilderCache.release(sb2));
                    ToastUtil.centerToast(C1621630sBy.LJJIII(com.ss.android.ugc.aweme.R.string.__res_0x7f119773), 0);
                    FormatLiveLogServiceLogic logServiceLogic = this.LIZ.getLogServiceLogic();
                    if (logServiceLogic != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("error_code", String.valueOf(i));
                        linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, str);
                        logServiceLogic.LJIJ("format_live_tech_send_message_fail", linkedHashMap);
                    }
                    FormatLiveLogServiceLogic logServiceLogic2 = this.LIZ.getLogServiceLogic();
                    if (logServiceLogic2 != null) {
                        FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.SEND_MESSAGE;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        SpannableString spannableString2 = spannableString;
                        linkedHashMap2.put("status", "0");
                        String string2 = spannableString2.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        linkedHashMap2.put(MiPushMessage.KEY_CONTENT, string2);
                        linkedHashMap2.put("error_code", String.valueOf(i));
                        linkedHashMap2.put(PushMessageHelper.ERROR_MESSAGE, str);
                        logServiceLogic2.LJIL(formatLiveMonitorData, linkedHashMap2, 0, "");
                    }
                }
            });
        }
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        C2277931DzA c2277931DzA;
        InterfaceC1162204Zt<String> interfaceC1162204ZtTl1;
        C2277931DzA c2277931DzA2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtTl12;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        EmojiEditText emojiEditText = null;
        this.currentShowType = null;
        updateInputBlockHeight("onDismiss");
        EmojiEditText emojiEditText2 = this.etSoftInput;
        if (emojiEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
        } else {
            emojiEditText = emojiEditText2;
        }
        Editable text = emojiEditText.getText();
        Intrinsics.checkNotNull(text);
        if (text.length() > 0) {
            IFormatLiveInputUIApi iFormatLiveInputUIApi = this.formatLiveInputUIApi;
            if (iFormatLiveInputUIApi != null) {
                iFormatLiveInputUIApi.setSoftInputBufferContent(text);
            }
            FormatLiveServiceLogic formatLiveServiceLogic = this.liveServiceLogic;
            if (formatLiveServiceLogic != null && (c2277931DzA2 = formatLiveServiceLogic.c) != null && (interfaceC1162204ZtTl12 = c2277931DzA2.tl1()) != null) {
                interfaceC1162204ZtTl12.setValue(text.toString());
                return;
            }
            return;
        }
        IFormatLiveInputUIApi iFormatLiveInputUIApi2 = this.formatLiveInputUIApi;
        if (iFormatLiveInputUIApi2 != null) {
            iFormatLiveInputUIApi2.setSoftInputBufferContent("");
        }
        FormatLiveServiceLogic formatLiveServiceLogic2 = this.liveServiceLogic;
        if (formatLiveServiceLogic2 == null || (c2277931DzA = formatLiveServiceLogic2.c) == null || (interfaceC1162204ZtTl1 = c2277931DzA.tl1()) == null) {
            return;
        }
        interfaceC1162204ZtTl1.setValue("");
    }

    public final void messageOnScreen(SpannableString spannableString) {
        C2277931DzA c2277931DzA;
        InterfaceC1162204Zt<String> interfaceC1162204ZtTl1;
        String nickName;
        long jLongValue;
        C2277931DzA c2277931DzA2;
        InterfaceC1702306eo<User> interfaceC1702306eoMl1;
        User value;
        String userId;
        Long longOrNull;
        C2277931DzA c2277931DzA3;
        InterfaceC1702306eo<User> interfaceC1702306eoMl12;
        User value2;
        IFormatLiveInputApi iFormatLiveInputApi = this.formatLiveInputApi;
        if (iFormatLiveInputApi != null) {
            C1E1A c1e1a = new C1E1A();
            c1e1a.LIZ = spannableString;
            FormatLiveServiceLogic formatLiveServiceLogic = this.liveServiceLogic;
            if (formatLiveServiceLogic == null || (c2277931DzA3 = formatLiveServiceLogic.c) == null || (interfaceC1702306eoMl12 = c2277931DzA3.Ml1()) == null || (value2 = interfaceC1702306eoMl12.getValue()) == null || (nickName = value2.getNickName()) == null) {
                nickName = "";
            }
            c1e1a.LIZJ = nickName;
            FormatLiveServiceLogic formatLiveServiceLogic2 = this.liveServiceLogic;
            if (formatLiveServiceLogic2 != null && (c2277931DzA2 = formatLiveServiceLogic2.c) != null && (interfaceC1702306eoMl1 = c2277931DzA2.Ml1()) != null && (value = interfaceC1702306eoMl1.getValue()) != null && (userId = value.getUserId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(userId)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            c1e1a.LJFF = jLongValue;
            c1e1a.LJ = true;
            c1e1a.LJI = true;
            iFormatLiveInputApi.onMessageSendSuccess(c1e1a);
        }
        EmojiEditText emojiEditText = this.etSoftInput;
        if (emojiEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            emojiEditText = null;
        }
        emojiEditText.getText().clear();
        IFormatLiveInputUIApi iFormatLiveInputUIApi = this.formatLiveInputUIApi;
        if (iFormatLiveInputUIApi != null) {
            iFormatLiveInputUIApi.setSoftInputBufferContent("");
        }
        FormatLiveServiceLogic formatLiveServiceLogic3 = this.liveServiceLogic;
        if (formatLiveServiceLogic3 != null && (c2277931DzA = formatLiveServiceLogic3.c) != null && (interfaceC1162204ZtTl1 = c2277931DzA.tl1()) != null) {
            interfaceC1162204ZtTl1.setValue("");
        }
    }

    public final void updateInputBlockHeight(String str) {
        int height;
        int i;
        ConstraintLayout constraintLayout = this.inputRootView;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inputRootView");
            constraintLayout = null;
        }
        int height2 = constraintLayout.getHeight();
        this.inputRootViewHeight = height2;
        int i2 = this.keyboardHeight;
        if (i2 > 0 && height2 > i2) {
            return;
        }
        if (this.currentShowType != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateInputBlockHeight, keyboardHeight");
            sb.append(this.keyboardHeight);
            sb.append(", inputRootViewHeight");
            sb.append(this.inputRootViewHeight);
            C1484260ocP.LIZLLL("FormatSoftInputDialog", StringBuilderCache.release(sb), false);
            int i3 = this.keyboardHeight + this.inputRootViewHeight;
            ConstraintLayout constraintLayout3 = this.editContainer;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editContainer");
            } else {
                constraintLayout2 = constraintLayout3;
            }
            height = (i3 - constraintLayout2.getHeight()) - ((int) C1621630sBy.LIZIZ(33.0f));
            i = this.keyboardHeight + this.inputRootViewHeight;
        } else {
            height = -1;
            i = -1;
        }
        if (i != this.oldInputBlockHeight) {
            EventBusWrapper.post(new C2277311DyA(i, height));
            this.oldInputBlockHeight = i;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dispatch, newHeight");
            sb2.append(i);
            sb2.append(", source:");
            sb2.append(str);
            C1484260ocP.LIZLLL("FormatSoftInputDialog", StringBuilderCache.release(sb2), false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initWindow();
        initView();
        registerListeners();
    }

    private final void adjustViewConstraintRule(View view, int i) {
        ConstraintLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        EmojiEditText emojiEditText = null;
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            EmojiEditText emojiEditText2 = this.etSoftInput;
            if (emojiEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSoftInput");
            } else {
                emojiEditText = emojiEditText2;
            }
            if (emojiEditText.getLineCount() > 1) {
                layoutParams.topToTop = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i;
                layoutParams.bottomToBottom = 0;
            } else {
                layoutParams.topToTop = 0;
                layoutParams.bottomToBottom = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    @Override // com.bytedance.android.live.common.keyboard.KeyBoardObserver
    public void updateSoftKeyboardState(boolean z, int i) {
        this.keyboardHeight = i;
        if (z) {
            if (checkKeyboardHeightValid(i)) {
                this.constKeyBoardHeight = i;
            }
            FrameLayout frameLayout = this.bottomPanel;
            FrameLayout frameLayout2 = null;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomPanel");
                frameLayout = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(frameLayout);
            FrameLayout frameLayout3 = this.bottomPanel;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomPanel");
            } else {
                frameLayout2 = frameLayout3;
            }
            ViewParent parent = frameLayout2.getParent();
            if (parent != null) {
                parent.requestLayout();
            }
            updateInputBlockHeight("updateSoftKeyboardState");
            return;
        }
        if (getFragmentManager() == null) {
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d397d, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
