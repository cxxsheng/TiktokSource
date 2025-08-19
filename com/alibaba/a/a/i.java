package com.alibaba.a.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.a.b.d.s;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes41.dex */
public class i implements Runnable {
    public static boolean a;
    public static boolean d;
    public CallbackRunnable _d_p;
    public Application b;
    public boolean c = true;

    public class a implements Application.ActivityLifecycleCallbacks {
        public Runnable b;

        public a(Runnable runnable) {
            this.b = runnable;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            s.a().a(4);
            s.a().a(4, this.b, 60000L);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            s.a().a(4);
            s.a().a(4, this.b, 60000L);
        }
    }

    public i(Application application) {
        this.b = application;
    }

    public static void a(Application application) {
        if (a) {
            return;
        }
        com.alibaba.a.b.d.i.a("BackgroundTrigger", "init BackgroundTrigger");
        d = a(application.getApplicationContext());
        i iVar = new i(application);
        if (d) {
            s.a().a(4, iVar, 60000L);
        } else {
            application.registerActivityLifecycleCallbacks(iVar.new a(iVar));
        }
        a = true;
    }

    public static boolean a(Context context) {
        String strB = com.alibaba.a.b.d.b.b(context);
        com.alibaba.a.b.d.i.a("BackgroundTrigger", "[checkRuningProcess]:", strB);
        return (TextUtils.isEmpty(strB) || strB.indexOf(Constants.COLON_SEPARATOR) == -1) ? false : true;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = 0;
        com.alibaba.a.b.d.i.a("BackgroundTrigger", "[bg check]");
        boolean zA = com.alibaba.a.b.d.b.a(this.b.getApplicationContext());
        if (this.c != zA) {
            this.c = zA;
            if (zA) {
                com.alibaba.a.a.d.j.a().b();
                com.alibaba.a.a.a.f[] fVarArrValues = com.alibaba.a.a.a.f.values();
                int length = fVarArrValues.length;
                while (i < length) {
                    com.alibaba.a.a.a.f fVar = fVarArrValues[i];
                    b.a(fVar, fVar.e());
                    i++;
                }
                com.alibaba.a.b.a.b();
            } else {
                com.alibaba.a.a.a.f[] fVarArrValues2 = com.alibaba.a.a.a.f.values();
                int length2 = fVarArrValues2.length;
                while (i < length2) {
                    com.alibaba.a.a.a.f fVar2 = fVarArrValues2[i];
                    b.a(fVar2, fVar2.f());
                    i++;
                }
                b.b();
                com.alibaba.a.b.a.a();
            }
        }
        if (d) {
            s.a().a(4, this, 60000L);
        }
    }
}
