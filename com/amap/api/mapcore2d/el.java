package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes41.dex */
public class el {
    public String a;

    private void a(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        editor.apply();
    }

    public el(String str) {
        this.a = cx.b(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    public boolean b(Context context, String str, boolean z) {
        if (context == null) {
            return z;
        }
        try {
            return KevaSpAopHook.getSharedPreferences(context, this.a, 0).getBoolean(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }

    public void a(Context context, String str, boolean z) {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, this.a, 0).edit();
            editorEdit.putBoolean(str, z);
            a(editorEdit);
        } catch (Throwable unused) {
        }
    }
}
