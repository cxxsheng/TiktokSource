package com.bytedance.android.livesdk.chatroom.ui;

import X.C1303204wd;
import X.C1483580obJ;
import X.InterfaceC1606690rns;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS69S0100000_32;
import Y.ARunnableS0S0102100_32;
import Y.ARunnableS368S0100000_32;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class SimpleInputDialogFragment extends DialogFragment implements SceneInterface {
    public View mConfirmBtn;
    public long mDelayTime;
    public EditText mEditText;
    public boolean mIsBroadcaster;
    public View mRootView;
    public final View.OnLayoutChangeListener mLayoutListener = new View.OnLayoutChangeListener() { // from class: X.054B
        public float a = -1.0f;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (this.b.mRootView == null) {
                return;
            }
            if (this.a < 0.0f) {
                this.a = r2.getResources().getDisplayMetrics().heightPixels * 0.75f;
            }
            if (i4 < this.a) {
                SimpleInputDialogFragment simpleInputDialogFragment = this.b;
                if (!simpleInputDialogFragment.mKeyboardShown) {
                    simpleInputDialogFragment.mKeyboardShown = true;
                    simpleInputDialogFragment.mRootView.setVisibility(0);
                    this.b.onKeyboardStateChange(true, i8 - i4);
                    return;
                }
                return;
            }
            SimpleInputDialogFragment simpleInputDialogFragment2 = this.b;
            if (!simpleInputDialogFragment2.mKeyboardShown) {
                return;
            }
            simpleInputDialogFragment2.mKeyboardShown = false;
            simpleInputDialogFragment2.mRootView.setVisibility(4);
            try {
                this.b.dismiss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.SimpleInputDialogFragment$1", "onLayoutChange", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
            this.b.onKeyboardStateChange(false, 0);
        }
    };
    public boolean mKeyboardShown = false;
    public InterfaceC1606690rns mInputListener = null;
    public boolean mRestoreKeyboardWhenResume = false;
    public String hint = null;
    public int maxLength = 0;
    public boolean touchModal = false;

    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/SimpleInputDialogFragment";
    }

    public String getSceneSimpleName() {
        return "SimpleInputDialogFragment";
    }

    public void clearInput() {
        if (!isAdded()) {
            return;
        }
        this.mEditText.setText("");
    }

    public void hideSoftKeyBoard() {
        if (this.mEditText == null) {
            return;
        }
        C1303204wd.LIZ(getContext(), this.mEditText);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mRootView.removeOnLayoutChangeListener(this.mLayoutListener);
    }

    public boolean needPenetrateTouchEvent() {
        boolean z;
        if (getArguments() != null) {
            z = getArguments().getBoolean("live.intent.extra.TOUCH_OUTSIDE_DISMISS");
        } else {
            z = false;
        }
        return !z;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.mRestoreKeyboardWhenResume) {
            this.mRestoreKeyboardWhenResume = false;
            tryRestoreSoftKeyboard(200L, 1, 5);
        } else {
            TimonTransmit.android_view_View_postDelayed(this.mEditText, new ARunnableS368S0100000_32(this, 2), this.mDelayTime);
        }
    }

    public void showSoftKeyBoard() {
        if (this.mEditText != null && getContext() != null) {
            C1303204wd.LIZIZ(getContext(), this.mEditText);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$2() {
        if (isAdded() && getContext() != null) {
            this.mEditText.setFocusableInTouchMode(true);
            if (this.mEditText.requestFocusFromTouch()) {
                C1303204wd.LIZIZ(getContext(), this.mEditText);
            }
        }
    }

    public void setInputListener(InterfaceC1606690rns interfaceC1606690rns) {
        this.mInputListener = interfaceC1606690rns;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.mRestoreKeyboardWhenResume = this.mKeyboardShown;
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

    public void updateInput(String str) {
        if (isAdded() && !TextUtils.isEmpty(str)) {
            this.mEditText.setText(str);
            EditText editText = this.mEditText;
            editText.setSelection(editText.getText().length());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(View view) {
        String strTrim;
        if (this.mInputListener != null) {
            if (this.mEditText.getText() == null) {
                strTrim = "";
            } else {
                strTrim = this.mEditText.getText().toString().trim();
            }
            this.mInputListener.onConfirm(strTrim);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        String strTrim;
        super.onDismiss(dialogInterface);
        if (this.mInputListener != null) {
            if (this.mEditText.getText() == null) {
                strTrim = "";
            } else {
                strTrim = this.mEditText.getText().toString().trim();
            }
            this.mInputListener.onDismiss(strTrim);
            this.mInputListener = null;
            this.mKeyboardShown = false;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.hint = getArguments().getString("live.intent.extra.HINT", null);
            this.maxLength = getArguments().getInt("live.intent.extra.MAX_LENGTH", 0);
            this.touchModal = getArguments().getBoolean("live.intent.extra.TOUCH_MODAL", false);
            this.mIsBroadcaster = getArguments().getBoolean("live.intent.extra.IS_BROADCASTER", false);
            this.mDelayTime = getArguments().getLong("live.intent.extra.DELAY_TIME", 100L);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(3);
            if (!this.mIsBroadcaster && !DigHoleScreenUtil.LIZIZ(getActivity(), true, false)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            }
            if (!this.touchModal) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            }
        }
        return dialogOnCreateDialog;
    }

    public void onKeyboardStateChange(boolean z, int i) {
        RxBus.LIZJ().LIZ(new C1483580obJ(i, z));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getArguments() != null) {
            updateInput(getArguments().getString("live.intent.extra.INPUT"));
        }
        this.mEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0rnr
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.a.lambda$onViewCreated$0(textView, i, keyEvent);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mConfirmBtn, new ACListenerS69S0100000_32(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onViewCreated$0(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 6) {
            if (this.mConfirmBtn.isEnabled()) {
                this.mConfirmBtn.performClick();
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryRestoreSoftKeyboard$3(long j, int i, int i2) {
        if (isResumed() && this.mKeyboardShown) {
            C1303204wd.LIZIZ(getContext(), this.mEditText);
            tryRestoreSoftKeyboard(j, i + 1, i2);
        }
    }

    private void tryRestoreSoftKeyboard(long j, int i, int i2) {
        EditText editText = this.mEditText;
        if (editText != null && i <= i2) {
            TimonTransmit.android_view_View_postDelayed(editText, new ARunnableS0S0102100_32(this, j, i, i2, 0), j);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        InputFilter[] inputFilterArr;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bec, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnLayoutChangeListener(this.mLayoutListener);
        this.mEditText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.fs__res_0x7f0a29b6);
        this.mConfirmBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.xr9);
        KeyboardShadowView keyboardShadowView = (KeyboardShadowView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._4qo_res_0x7f0ac748);
        if (needPenetrateTouchEvent()) {
            keyboardShadowView.setActivity(getActivity());
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(keyboardShadowView, new ACListenerS40S0100000_2(this, 613));
        }
        this.mEditText.setHint(this.hint);
        if (this.maxLength > 0) {
            InputFilter[] filters = this.mEditText.getFilters();
            if (filters != null && filters.length != 0) {
                inputFilterArr = new InputFilter[filters.length + 1];
                for (int i = 0; i < filters.length; i++) {
                    inputFilterArr[i] = filters[i];
                }
            } else {
                inputFilterArr = new InputFilter[1];
            }
            inputFilterArr[inputFilterArr.length - 1] = new InputFilter.LengthFilter(this.maxLength);
            this.mEditText.setFilters(inputFilterArr);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.fs_).getLayoutParams().width = getResources().getDisplayMetrics().widthPixels;
        return this.mRootView;
    }

    public static SimpleInputDialogFragment newInstance(String str, String str2, int i, boolean z, boolean z2) {
        return newInstance(str, str2, i, z, z2, 100L);
    }

    public static SimpleInputDialogFragment newInstance(String str, String str2, int i, boolean z, boolean z2, long j) {
        SimpleInputDialogFragment simpleInputDialogFragment = new SimpleInputDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("live.intent.extra.INPUT", str);
        bundle.putString("live.intent.extra.HINT", str2);
        bundle.putInt("live.intent.extra.MAX_LENGTH", i);
        bundle.putBoolean("live.intent.extra.TOUCH_MODAL", z);
        bundle.putBoolean("live.intent.extra.IS_BROADCASTER", z2);
        bundle.putLong("live.intent.extra.DELAY_TIME", j);
        simpleInputDialogFragment.setArguments(bundle);
        return simpleInputDialogFragment;
    }
}
