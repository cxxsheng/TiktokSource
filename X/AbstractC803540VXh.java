package X;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC803540VXh {
    public final Application LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Lazy LJ;
    public WeakReference<Activity> LJFF;
    public final AtomicBoolean LJI;
    public final AtomicBoolean LJII;

    public abstract void LIZJ();

    public abstract void LIZLLL(String str, String str2);

    public abstract void LJ();

    public void LJFF() {
    }

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityMonitor, notifyActivityClosed >>> ");
        sb.append(this.LJFF.get());
        AccountLog.LIZIZ(StringBuilderCache.release(sb));
        if (this.LJFF.get() != null) {
            LJ();
            this.LJFF = new WeakReference<>(null);
        }
        this.LIZ.unregisterActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks) this.LJ.getValue());
    }

    public final void LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityMonitor, startActivity >>> isStartActivity=");
        sb.append(this.LJII.get());
        AccountLog.LIZIZ(StringBuilderCache.release(sb));
        if (!this.LJII.getAndSet(true)) {
            this.LIZ.registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks) this.LJ.getValue());
            LIZLLL(this.LIZLLL, this.LIZJ);
            if (this.LIZIZ > 0) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ActivityCreateAndDestroyMonitor_startActivity");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0VXj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC803540VXh abstractC803540VXh = this.a;
                        abstractC803540VXh.getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ActivityMonitor, notifyTimeout >>> isStartActivity=");
                        sb2.append(abstractC803540VXh.LJII.get());
                        sb2.append(", isGetTargetActivity=");
                        sb2.append(abstractC803540VXh.LJI.get());
                        AccountLog.LIZIZ(StringBuilderCache.release(sb2));
                        if (abstractC803540VXh.LJII.get() && !abstractC803540VXh.LJI.get()) {
                            abstractC803540VXh.LIZ.unregisterActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks) abstractC803540VXh.LJ.getValue());
                            abstractC803540VXh.LIZJ();
                        }
                    }
                }, this.LIZIZ);
            }
        }
    }

    public final boolean LIZ(Activity activity) {
        String string;
        Bundle extras;
        if (activity != this.LJFF.get()) {
            Intent intent = activity.getIntent();
            if (intent != null && (extras = intent.getExtras()) != null) {
                string = extras.getString(this.LIZLLL);
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, this.LIZJ)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public AbstractC803540VXh(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.LIZ = application;
        this.LIZIZ = 30000L;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZJ = string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_");
        sb.append(string);
        this.LIZLLL = StringBuilderCache.release(sb);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 388));
        this.LJFF = new WeakReference<>(null);
        this.LJI = new AtomicBoolean(false);
        this.LJII = new AtomicBoolean(false);
    }
}
