package com.alibaba.a.b;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alibaba.a.b.d.i;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ut.mini.UTAnalytics;
import com.ut.mini.core.appstatus.UTMCAppStatusRegHelper;
import com.ut.mini.core.sign.IUTRequestAuthentication;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.io.UnsupportedEncodingException;

/* loaded from: classes41.dex */
public class b {
    public static b a = new b();
    public Context b;
    public String c;
    public String d;
    public String e;
    public String f;
    public Application g;
    public String h;
    public IUTRequestAuthentication i;
    public boolean j;
    public boolean k;

    public static b a() {
        return a;
    }

    private void b(String str) {
        Context context;
        this.c = str;
        if (!TextUtils.isEmpty(str)) {
            this.d = str;
        }
        if (TextUtils.isEmpty(str) || (context = this.b) == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "UTCommon", 0).edit();
            editorEdit.putString("_lun", new String(com.alibaba.a.b.d.c.c(str.getBytes("UTF-8"), 2)));
            editorEdit.commit();
        } catch (UnsupportedEncodingException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void c(String str) {
        Context context;
        this.e = str;
        if (!TextUtils.isEmpty(str)) {
            this.f = str;
        }
        if (TextUtils.isEmpty(str) || (context = this.b) == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "UTCommon", 0).edit();
            editorEdit.putString("_luid", new String(com.alibaba.a.b.d.c.c(str.getBytes("UTF-8"), 2)));
            editorEdit.commit();
        } catch (UnsupportedEncodingException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void f() {
        if (this.j) {
            return;
        }
        try {
            if (a().e() != null) {
                UTMCAppStatusRegHelper.registeActivityLifecycleCallbacks(a().e());
            } else {
                UTMCAppStatusRegHelper.registeActivityLifecycleCallbacks((Application) a().d().getApplicationContext());
            }
            this.j = true;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void a(Application application) {
        this.g = application;
        f();
    }

    public void a(Context context) {
        if (context != null) {
            this.b = context;
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "UTCommon", 0);
            String string = sharedPreferences.getString("_lun", "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    this.d = new String(com.alibaba.a.b.d.c.a(string.getBytes(), 2), "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            String string2 = sharedPreferences.getString("_luid", "");
            if (!TextUtils.isEmpty(string2)) {
                try {
                    this.f = new String(com.alibaba.a.b.d.c.a(string2.getBytes(), 2), "UTF-8");
                } catch (UnsupportedEncodingException e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        f();
    }

    public void a(String str) {
        this.h = str;
    }

    public void a(String str, String str2) {
        b(str);
        c(str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("UT", 1007, str, str2, null, null).build());
    }

    public String b() {
        return this.h;
    }

    public void c() {
        i.a(true);
    }

    public Context d() {
        return this.b;
    }

    public Application e() {
        return this.g;
    }
}
