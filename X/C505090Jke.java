package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505090Jke implements Application.ActivityLifecycleCallbacks {
    public final ConcurrentHashMap<String, List<String>> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, List<String>> b = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Boolean> c = new ConcurrentHashMap<>();
    public int d;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void LIZ(String stackId) {
        Intrinsics.checkNotNullParameter(stackId, "stackId");
        this.a.remove(stackId);
        this.b.remove(stackId);
        this.c.put(stackId, Boolean.TRUE);
        int i = this.d;
        if (i > 0) {
            this.d = i - 1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanupStack stackId:");
        sb.append(stackId);
        sb.append(", remaining active stacks:");
        sb.append(this.d);
        CrashlyticsWrapper.log("PublishNoLandingStack", StringBuilderCache.release(sb));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String localClassName = activity.getLocalClassName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityDestroyed ");
        sb.append(localClassName);
        CrashlyticsWrapper.log("PublishNoLandingStack", StringBuilderCache.release(sb));
        Collection<List<String>> collectionValues = this.a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((List) it.next()).remove(localClassName);
        }
        Collection<List<String>> collectionValues2 = this.b.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        Iterator<T> it2 = collectionValues2.iterator();
        while (it2.hasNext()) {
            ((List) it2.next()).remove(localClassName);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String localClassName = activity.getLocalClassName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityCreated ");
        sb.append(localClassName);
        CrashlyticsWrapper.log("PublishNoLandingStack", StringBuilderCache.release(sb));
        for (Map.Entry<String, List<String>> entry : this.a.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (!Intrinsics.areEqual(this.c.get(key), Boolean.TRUE)) {
                Intrinsics.checkNotNull(localClassName);
                value.add(localClassName);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        String localClassName = activity.getLocalClassName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivitySaveInstanceState ");
        sb.append(localClassName);
        CrashlyticsWrapper.log("PublishNoLandingStack", StringBuilderCache.release(sb));
        for (Map.Entry<String, List<String>> entry : this.b.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (!Intrinsics.areEqual(this.c.get(key), Boolean.TRUE)) {
                Intrinsics.checkNotNull(localClassName);
                value.add(localClassName);
            }
        }
    }
}
