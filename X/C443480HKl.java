package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HKl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443480HKl {
    public static final C443480HKl LIZ = new C443480HKl();
    public static final List<Intent> LIZIZ = new ArrayList();

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static boolean LIZJ(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (ContextCompat.checkSelfPermission(context, permission) == 0) {
            return true;
        }
        return false;
    }

    public static void LIZ(AtomicInteger lock, Function0 block) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(block, "block");
        while (lock.get() < 2) {
            if (lock.compareAndSet(0, 1)) {
                block.invoke();
                lock.compareAndSet(1, 2);
                return;
            } else if (lock.get() > 1) {
                return;
            }
        }
    }

    public static boolean LIZIZ(Context context, Intent intent) {
        boolean z = false;
        if (context != null && intent != null) {
            try {
                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 1);
                if (resolveInfoResolveActivity == null) {
                    return false;
                }
                ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                if (activityInfo != null) {
                    z = activityInfo.exported;
                    return z;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ez.uti.ezp4", "isacexi1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return z;
    }
}
