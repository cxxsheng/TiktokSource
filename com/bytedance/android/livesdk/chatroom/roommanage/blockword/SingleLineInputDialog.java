package com.bytedance.android.livesdk.chatroom.roommanage.blockword;

import X.C1303204wd;
import X.C1368105Gy;
import X.C1460950o0o;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.common.keyboard.KeyBoardObserver;
import com.bytedance.android.live.common.keyboard.LiveKeyBoardObservable;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.livesdk.chatroom.roommanage.blockword.SingleLineInputDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class SingleLineInputDialog extends DialogFragment implements KeyBoardObserver {
    public int customMaxLength;
    public EditText etSingleLineInput;
    public boolean hasSend;
    public Function1<? super Boolean, Unit> onDismiss;
    public Function1<? super String, Unit> onInput;
    public MeasureLinearLayout rootView;
    public TextView tvInputLimit;
    public String customHint = "";
    public final TextView.OnEditorActionListener editorActionListener = new TextView.OnEditorActionListener() { // from class: X.0o0k
        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 4) {
                return false;
            }
            EditText editText = this.a.etSingleLineInput;
            EditText editText2 = null;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                editText = null;
            }
            Editable text = editText.getText();
            if (text == null || StringsKt__StringsKt.isBlank(text)) {
                return false;
            }
            EditText editText3 = this.a.etSingleLineInput;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            } else {
                editText2 = editText3;
            }
            String string = StringsKt__StringsKt.trim((CharSequence) editText2.getText().toString()).toString();
            Function1<String, Unit> onInput = this.a.getOnInput();
            if (onInput != null) {
                onInput.invoke(string);
            }
            SingleLineInputDialog singleLineInputDialog = this.a;
            singleLineInputDialog.hasSend = true;
            singleLineInputDialog.dismissDialog();
            return true;
        }
    };
    public final C1460950o0o inputWatcher = new TextWatcherAdapter() { // from class: X.0o0o
        @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.a.updateInputLimit(charSequence);
        }
    };

    public final String getCustomHint() {
        return this.customHint;
    }

    public final int getCustomMaxLength() {
        return this.customMaxLength;
    }

    public final Function1<Boolean, Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final Function1<String, Unit> getOnInput() {
        return this.onInput;
    }

    private final int getMaxLength() {
        int i = this.customMaxLength;
        if (i <= 0) {
            return 10;
        }
        return i;
    }

    public final void dismissDialog() {
        Context context = getContext();
        EditText editText = this.etSingleLineInput;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            editText = null;
        }
        C1303204wd.LIZ(context, editText);
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        MeasureLinearLayout measureLinearLayout = this.rootView;
        if (measureLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            measureLinearLayout = null;
        }
        measureLinearLayout.getKeyBoardObservable().unRegister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        MeasureLinearLayout measureLinearLayout = this.rootView;
        EditText editText = null;
        if (measureLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            measureLinearLayout = null;
        }
        measureLinearLayout.getKeyBoardObservable().register(this);
        EditText editText2 = this.etSingleLineInput;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            editText2 = null;
        }
        TimonTransmit.android_view_View_post(editText2, new Runnable() { // from class: X.0o0n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EditText editText3 = this.a.etSingleLineInput;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                    editText3 = null;
                }
                editText3.requestFocus();
            }
        });
        EditText editText3 = this.etSingleLineInput;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
        } else {
            editText = editText3;
        }
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0o0l
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                final SingleLineInputDialog singleLineInputDialog = this.a;
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0o0m
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!singleLineInputDialog.isAdded()) {
                            return;
                        }
                        if (singleLineInputDialog.getActivity() != null) {
                            FragmentActivity activity = singleLineInputDialog.getActivity();
                            Intrinsics.checkNotNull(activity);
                            activity.getWindow().setSoftInputMode(48);
                        }
                        Context context = singleLineInputDialog.getContext();
                        EditText editText4 = singleLineInputDialog.etSingleLineInput;
                        if (editText4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                            editText4 = null;
                        }
                        C1303204wd.LIZIZ(context, editText4);
                    }
                }, 100L);
                EditText editText4 = this.a.etSingleLineInput;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                    editText4 = null;
                }
                editText4.setOnFocusChangeListener(null);
            }
        });
    }

    public final void setCustomMaxLength(int i) {
        this.customMaxLength = i;
    }

    public final void setOnDismiss(Function1<? super Boolean, Unit> function1) {
        this.onDismiss = function1;
    }

    public final void setOnInput(Function1<? super String, Unit> function1) {
        this.onInput = function1;
    }

    public final void setCustomHint(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.customHint = str;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bd1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function1<? super Boolean, Unit> function1 = this.onDismiss;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this.hasSend));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
        return dialogOnCreateDialog;
    }

    public final void updateInputLimit(CharSequence charSequence) {
        int length;
        if (charSequence != null) {
            length = charSequence.length();
        } else {
            length = 0;
        }
        TextView textView = this.tvInputLimit;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvInputLimit");
            textView = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(length);
        sb.append('/');
        sb.append(getMaxLength());
        sb.append(')');
        textView.setText(StringBuilderCache.release(sb));
        if (length == getMaxLength()) {
            TextView textView3 = this.tvInputLimit;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvInputLimit");
            } else {
                textView2 = textView3;
            }
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            return;
        }
        TextView textView4 = this.tvInputLimit;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvInputLimit");
        } else {
            textView2 = textView4;
        }
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#3D000000"));
    }

    @Override // com.bytedance.android.live.common.keyboard.KeyBoardObserver
    public void updateSoftKeyboardState(boolean z, int i) {
        if (!z) {
            dismissDialog();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3ab4, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hye);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.etSingleLineInput = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2hd_res_0x7f0ab932);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.tvInputLimit = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        EditText editText = this.etSingleLineInput;
        MeasureLinearLayout measureLinearLayout = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            editText = null;
        }
        editText.addTextChangedListener(this.inputWatcher);
        EditText editText2 = this.etSingleLineInput;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            editText2 = null;
        }
        editText2.setOnEditorActionListener(this.editorActionListener);
        EditText editText3 = this.etSingleLineInput;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            editText3 = null;
        }
        editText3.setFilters(new C1368105Gy[]{new C1368105Gy(getMaxLength(), getResources().getString(R.string.__res_0x7f11916d))});
        EditText editText4 = this.etSingleLineInput;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            editText4 = null;
        }
        editText4.setImeOptions(268435460);
        EditText editText5 = this.etSingleLineInput;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
            editText5 = null;
        }
        editText5.setInputType(1);
        if (this.customHint.length() > 0) {
            EditText editText6 = this.etSingleLineInput;
            if (editText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSingleLineInput");
                editText6 = null;
            }
            editText6.setHint(this.customHint);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.rootView = (MeasureLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (new SettingKey<Boolean>() { // from class: X.080L
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            MeasureLinearLayout measureLinearLayout2 = this.rootView;
            if (measureLinearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                measureLinearLayout2 = null;
            }
            measureLinearLayout2.setKeyBoardObservable(new LiveKeyBoardObservable(CameraPositionSearchWaitTime.DEFAULT, measureLinearLayout2, false, false));
        }
        MeasureLinearLayout measureLinearLayout3 = this.rootView;
        if (measureLinearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            measureLinearLayout = measureLinearLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(measureLinearLayout, new ACListenerS40S0100000_2(this, 589));
        updateInputLimit("");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
