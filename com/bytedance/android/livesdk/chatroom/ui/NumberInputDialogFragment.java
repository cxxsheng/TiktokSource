package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.bytedance.android.livesdk.chatroom.ui.NumberInputDialogFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes27.dex */
public class NumberInputDialogFragment extends SimpleInputDialogFragment {
    public boolean mAutoShowInputMethod;
    public int min = Integer.MIN_VALUE;
    public int max = UserPublishActiveness.INVALID_VALUE;

    @Override // com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/NumberInputDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "NumberInputDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment
    public boolean needPenetrateTouchEvent() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment
    public void onKeyboardStateChange(boolean z, int i) {
    }

    public void setAutoShowInputMethod(boolean z) {
        this.mAutoShowInputMethod = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.min = getArguments().getInt("live.intent.extra.MIN", Integer.MIN_VALUE);
        this.max = getArguments().getInt("live.intent.extra.MAX", UserPublishActiveness.INVALID_VALUE);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mEditText.setInputType(2);
        this.mEditText.addTextChangedListener(new TextWatcher() { // from class: X.0rnq
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) throws NumberFormatException {
                if (TextUtils.isEmpty(editable)) {
                    this.a.mConfirmBtn.setEnabled(false);
                    return;
                }
                try {
                    int i = Integer.parseInt(editable.toString());
                    NumberInputDialogFragment numberInputDialogFragment = this.a;
                    int i2 = numberInputDialogFragment.min;
                    if (i < i2) {
                        numberInputDialogFragment.mEditText.setText(String.valueOf(i2));
                        EditText editText = this.a.mEditText;
                        editText.setSelection(editText.getText().length());
                    } else {
                        int i3 = numberInputDialogFragment.max;
                        if (i > i3) {
                            numberInputDialogFragment.mEditText.setText(String.valueOf(i3));
                            EditText editText2 = this.a.mEditText;
                            editText2.setSelection(editText2.getText().length());
                        }
                    }
                    this.a.mConfirmBtn.setEnabled(true);
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.NumberInputDialogFragment$1", "aftecha1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    this.a.mConfirmBtn.setEnabled(false);
                }
            }
        });
        this.mConfirmBtn.setEnabled(false);
        if (this.mAutoShowInputMethod) {
            this.mEditText.requestFocus();
            showSoftKeyBoard();
        }
    }

    public static NumberInputDialogFragment newInstance(String str, int i, int i2, boolean z) {
        NumberInputDialogFragment numberInputDialogFragment = new NumberInputDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("live.intent.extra.HINT", str);
        bundle.putBoolean("live.intent.extra.TOUCH_MODAL", true);
        bundle.putInt("live.intent.extra.MIN", i);
        bundle.putInt("live.intent.extra.MAX", i2);
        bundle.putBoolean("live.intent.extra.IS_BROADCASTER", z);
        numberInputDialogFragment.setArguments(bundle);
        return numberInputDialogFragment;
    }
}
