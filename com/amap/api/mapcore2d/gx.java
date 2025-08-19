package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;

/* loaded from: classes41.dex */
public final class gx {
    public static int a(Context context, String str, String str2) {
        int i = CameraPositionSearchWaitTime.DEFAULT;
        try {
            i = KevaSpAopHook.getSharedPreferences(context, str, 0).getInt(str2, CameraPositionSearchWaitTime.DEFAULT);
            return i;
        } catch (Throwable th) {
            gu.a(th, "SpUtil", "getPrefsInt");
            return i;
        }
    }

    public static String a(Context context) {
        return context == null ? "00:00:00:00:00:00" : b(context, "pref", "smac", "00:00:00:00:00:00");
    }

    public static void a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        a(context, "pref", "smac", str);
    }

    public static void a(Context context, String str, String str2, String str3) {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, str, 0).edit();
            editorEdit.putString(str2, str3);
            a(editorEdit);
        } catch (Throwable th) {
            gu.a(th, "SpUtil", "setPrefsStr");
        }
    }

    public static void a(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        editor.apply();
    }

    public static String b(Context context, String str, String str2, String str3) {
        try {
            str3 = KevaSpAopHook.getSharedPreferences(context, str, 0).getString(str2, str3);
            return str3;
        } catch (Throwable th) {
            gu.a(th, "SpUtil", "getPrefsInt");
            return str3;
        }
    }

    public static void b(final SharedPreferences.Editor editor) {
        try {
            AsyncTaskHook.execute(new PthreadAsyncTask<Void, Void, Void>() { // from class: com.amap.api.mapcore2d.gx.1
                private Void a() {
                    try {
                        SharedPreferences.Editor editor2 = editor;
                        if (editor2 == null) {
                            return null;
                        }
                        editor2.commit();
                        return null;
                    } catch (Throwable th) {
                        gu.a(th, "SpUtil", "commit");
                        return null;
                    }
                }

                @Override // android.os.AsyncTask
                public final /* synthetic */ Object doInBackground(Object[] objArr) {
                    return a();
                }
            }, null, null, null);
        } catch (Throwable th) {
            gu.a(th, "SpUtil", "commit1");
        }
    }

    public static boolean b(Context context, String str, String str2) {
        boolean z = true;
        try {
            z = KevaSpAopHook.getSharedPreferences(context, str, 0).getBoolean(str2, true);
            return z;
        } catch (Throwable th) {
            gu.a(th, "SpUtil", "getPrefsBoolean");
            return z;
        }
    }
}
