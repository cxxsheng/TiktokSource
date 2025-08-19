package com.android.ttcjpaysdk.ttcjpayapi;

import android.app.Activity;

/* loaded from: classes35.dex */
public interface IBlockDialog {

    public interface IDialogCallback {
        void onClose();
    }

    void showBlockDialog(Activity activity, boolean z, IDialogCallback iDialogCallback);
}
