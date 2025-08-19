package com.alipay.sdk.m.b0;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;

/* loaded from: classes52.dex */
public final class e {
    public static String a(Context context, String str, String str2, String str3) {
        return KevaSpAopHook.getSharedPreferences(context, str, 0).getString(str2, str3);
    }

    public static void a(Context context, String str, Map<String, String> map) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, str, 0).edit();
        if (editorEdit != null) {
            for (String str2 : map.keySet()) {
                editorEdit.putString(str2, map.get(str2));
            }
            editorEdit.commit();
        }
    }
}
