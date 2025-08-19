package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19k9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21667019k9 implements Application.ActivityLifecycleCallbacks {
    public int a;
    public C21666419k3 b;
    public long c;
    public String d;
    public final C21664919jo f;
    public final HashSet<Integer> e = new HashSet<>(8);
    public boolean g = false;
    public volatile boolean h = false;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.a++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.e.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        LIZ(activity.getClass().getName(), activity.hashCode());
    }

    public C21667019k9(C21664919jo c21664919jo) {
        this.f = c21664919jo;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (this.d != null) {
            int i = this.a - 1;
            this.a = i;
            if (i <= 0) {
                this.d = null;
                this.c = 0L;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C21651119ha c21651119ha = this.f.LJJLL;
        c21651119ha.getClass();
        String name = "";
        c21651119ha.LIZLLL = "";
        long jCurrentTimeMillis = System.currentTimeMillis();
        C21668519kO c21668519kO = this.f.LJJLIL;
        Object[] objArr = new Object[1];
        if (activity != null) {
            name = activity.getClass().getName();
        }
        objArr[0] = name;
        c21668519kO.LJ("onActivityPaused:{}", objArr);
        C21666419k3 c21666419k3 = this.b;
        if (c21666419k3 != null) {
            this.d = c21666419k3.z;
            this.c = jCurrentTimeMillis;
            C21666419k3 c21666419k32 = (C21666419k3) c21666419k3.clone();
            c21666419k32.LJIJJLI(jCurrentTimeMillis);
            long j = jCurrentTimeMillis - c21666419k3.b;
            if (j <= 0) {
                j = 1000;
            }
            c21666419k32.x = j;
            this.f.LLJJIII(c21666419k32);
            this.b = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.e.add(Integer.valueOf(activity.hashCode()));
    }

    public final void LIZ(String str, int i) {
        C21651119ha c21651119ha = this.f.LJJLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("___");
        sb.append(i);
        String id = StringBuilderCache.release(sb);
        c21651119ha.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        c21651119ha.LIZLLL = id;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        this.f.LJJLIL.LJ("onActivityResumed: {}", str);
        if (this.b == null && this.c > 0) {
            z = true;
        }
        String str2 = this.d;
        C21666419k3 c21666419k3 = new C21666419k3();
        if (!TextUtils.isEmpty("")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append("");
            c21666419k3.z = StringBuilderCache.release(sb2);
        } else {
            c21666419k3.z = str;
        }
        c21666419k3.LJIJJLI(jCurrentTimeMillis);
        c21666419k3.x = -1L;
        if (str2 == null) {
            str2 = "";
        }
        c21666419k3.y = str2;
        this.f.LLJJIII(c21666419k3);
        this.b = c21666419k3;
        c21666419k3.A = !this.e.remove(Integer.valueOf(i)) ? 1 : 0;
        if (this.h) {
            if (!this.g) {
                this.f.LJJIJL("applog_activity_resume", "{\"v\":1}");
            } else if (z) {
                long j = this.c;
                if (j < jCurrentTimeMillis - PageSessionHandleDelay.DEFAULT && j > jCurrentTimeMillis - 30000) {
                    this.f.LJJIJL("applog_activity_resume", "{\"v\":2}");
                } else if (this.c < jCurrentTimeMillis - 30000) {
                    this.f.LJJIJL("applog_activity_resume", "{\"v\":3}");
                }
            }
        }
        this.g = true;
    }
}
