package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity;
import com.bytedance.android.shopping.anchorv4.containers.ProductDetailActivity;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337370D4i {
    public static boolean LIZ;
    public static final Queue<Activity> LIZIZ = new LinkedList();

    public static void LIZ() {
        Application application;
        if (LIZ) {
            return;
        }
        LIZ = true;
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        Context applicationContext2 = null;
        if (applicationContext != null) {
            applicationContext2 = applicationContext.getApplicationContext();
        }
        if ((applicationContext2 instanceof Application) && (application = (Application) applicationContext2) != null) {
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0D4j
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if ((activity instanceof AnchorV4Activity) || (activity instanceof ProductDetailActivity)) {
                        ((LinkedList) C337370D4i.LIZIZ).remove(activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Activity activity2;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if ((activity instanceof AnchorV4Activity) || (activity instanceof ProductDetailActivity)) {
                        LinkedList linkedList = (LinkedList) C337370D4i.LIZIZ;
                        if (linkedList.size() >= 3 && (activity2 = (Activity) linkedList.poll()) != null) {
                            activity2.finish();
                        }
                        linkedList.offer(activity);
                    }
                }
            });
        }
    }
}
