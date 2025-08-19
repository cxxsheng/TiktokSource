package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.dist.handoff.sdk.HandoffSession;
import com.xiaomi.dist.handoff.sdk.callback.HandoffCallback;
import java.lang.ref.WeakReference;
import java.util.Base64;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Supplier;

/* renamed from: X.1DiS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2267571DiS {
    public static final Set<Activity> LJFF = Collections.newSetFromMap(new WeakHashMap());
    public static C2267501DiL LJI = null;
    public static WeakReference<HandoffSession> LJII;
    public static HandoffCallback LJIIIIZZ;
    public final HandoffSession LIZ;
    public final TransmitHandler LIZIZ;
    public HandoffCallback LIZJ;
    public final int LIZLLL;
    public final C2267591DiU LJ = new AbstractC2267601DiV() { // from class: X.1DiU
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            C2215191BgA.LIZJ("RI", "on Act Destroyed %s", activity);
            this.a.LIZIZ.obtainMessage(2).sendToTarget();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            C2215191BgA.LIZJ("RI", "on Act Resumed %s", activity);
            C2267571DiS.LJII = new WeakReference<>(this.a.LIZ);
            C2267571DiS.LJIIIIZZ = this.a.LIZJ;
            C2267501DiL c2267501DiL = C2267571DiS.LJI;
            if (c2267501DiL != null) {
                c2267501DiL.LIZJ();
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1DiU] */
    public C2267571DiS(HandoffSession handoffSession, int i) {
        this.LIZLLL = i;
        this.LIZ = handoffSession;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("miui_relay");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        this.LIZIZ = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), new Handler.Callback() { // from class: X.1DiT
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                C2267501DiL c2267501DiL;
                C2267571DiS c2267571DiS = this.a;
                c2267571DiS.getClass();
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 != 2) {
                        return false;
                    }
                    C2215191BgA.LIZIZ("RI", "cancel", null);
                    c2267571DiS.LIZ.a.unregisterActivityLifecycleCallbacks(c2267571DiS.LJ);
                    Set<Activity> set = C2267571DiS.LJFF;
                    set.remove(c2267571DiS.LIZ.a);
                    synchronized (C2267501DiL.class) {
                        if (!set.isEmpty() || (c2267501DiL = C2267571DiS.LJI) == null) {
                            return true;
                        }
                        C2215191BgA.LIZJ("RH", "cancel", null);
                        try {
                            C2267521DiN c2267521DiN = C2267551DiQ.LIZ;
                            if (c2267521DiN.LIZ()) {
                                c2267521DiN.LIZJ.a((Context) c2267521DiN.LIZ);
                            }
                            Application application = c2267501DiL.LIZ;
                            if (c2267521DiN.LIZ()) {
                                c2267521DiN.LIZJ.mo28a((Context) application);
                            }
                        } catch (Throwable unused) {
                        }
                        C2267571DiS.LJII = null;
                        C2267571DiS.LJI = null;
                        C2267571DiS.LJIIIIZZ = null;
                        C2215191BgA.LIZJ("RI", "cancel done", null);
                        return true;
                    }
                }
                c2267571DiS.LIZIZ((HandoffCallback) message.obj);
                return true;
            }
        });
    }

    public final void LIZ(Intent intent) {
        C2215191BgA.LIZJ("RI", "onRestoreSessionState", null);
        Uri data = intent.getData();
        if (data != null && this.LIZ.d != null) {
            try {
                String queryParameter = data.getQueryParameter("uri_data_key");
                if (!TextUtils.isEmpty(queryParameter)) {
                    this.LIZ.d.onRestoreState(Base64.getDecoder().decode(queryParameter));
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.1DiR] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1DiP] */
    public final void LIZIZ(HandoffCallback handoffCallback) {
        C2215191BgA.LIZIZ("RI", "publish", null);
        this.LIZJ = handoffCallback;
        LJFF.add(this.LIZ.a);
        this.LIZ.a.registerActivityLifecycleCallbacks(this.LJ);
        synchronized (C2267501DiL.class) {
            LJII = new WeakReference<>(this.LIZ);
            LJIIIIZZ = handoffCallback;
            if (LJI != null) {
                return;
            }
            C2267501DiL c2267501DiL = new C2267501DiL(this.LIZ.a.getApplication(), new Supplier() { // from class: X.1DiR
                @Override // java.util.function.Supplier
                public final Object get() {
                    WeakReference<HandoffSession> weakReference = C2267571DiS.LJII;
                    if (weakReference == null) {
                        return null;
                    }
                    return weakReference.get();
                }
            }, this.LIZLLL);
            LJI = c2267501DiL;
            ?? r2 = new Supplier() { // from class: X.1DiP
                @Override // java.util.function.Supplier
                public final Object get() {
                    return C2267571DiS.LJIIIIZZ;
                }
            };
            C2215191BgA.LIZJ("RH", "publish", null);
            c2267501DiL.LIZJ = r2;
            C2267521DiN c2267521DiN = C2267551DiQ.LIZ;
            C2267511DiM c2267511DiM = c2267501DiL.LJ;
            if (c2267521DiN.LIZ()) {
                c2267521DiN.LIZJ.LIZ(c2267521DiN.LIZ, c2267511DiM);
            }
            c2267501DiL.LIZJ();
            LIZ(this.LIZ.a.getIntent());
        }
    }
}
