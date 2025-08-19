package X;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1542, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1542 implements Application.ActivityLifecycleCallbacks {
    public static final AnonymousClass1542 c = new AnonymousClass1542();
    public static final LinkedList<AnonymousClass1546> a = new LinkedList<>();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            Iterator<AnonymousClass1546> it = a.iterator();
            while (it.hasNext()) {
                AnonymousClass1546 next = it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("className = ");
                ComponentName componentName = activity.getComponentName();
                Intrinsics.checkExpressionValueIsNotNull(componentName, "activity.componentName");
                sb.append(componentName.getClassName());
                LuckyDogLogger.d("LuckyRouteMonitor", StringBuilderCache.release(sb));
                next.LJIILL(activity);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.rou1.LuckyRouteMonitor", "dispatchActivityCreate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        try {
            Iterator<AnonymousClass1546> it = a.iterator();
            while (it.hasNext()) {
                AnonymousClass1546 next = it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("className = ");
                ComponentName componentName = activity.getComponentName();
                Intrinsics.checkExpressionValueIsNotNull(componentName, "activity.componentName");
                sb.append(componentName.getClassName());
                LuckyDogLogger.d("LuckyRouteMonitor", StringBuilderCache.release(sb));
                next.LJIIJJI(activity);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.rou1.LuckyRouteMonitor", "dispatchActivityPreCreate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
