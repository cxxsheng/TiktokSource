package com.bytedance.android.ec.core.bullet.views;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.inputmethod.InputMethodManager;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;

/* loaded from: classes32.dex */
public class KeyboardUtils$1 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        Context applicationContext;
        InputMethodManager inputMethodManager;
        if ((i == 1 || i == 3) && (applicationContext = ECAppInfoService.INSTANCE.getApplicationContext()) != null && (inputMethodManager = (InputMethodManager) applicationContext.getSystemService("input_method")) != null) {
            inputMethodManager.toggleSoftInput(0, 0);
        }
    }
}
