package X;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zMS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897210zMS {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static boolean LIZIZ;

    @JvmStatic
    public static final boolean LIZ() {
        AccessibilityManager accessibilityManager;
        Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
            return accessibilityManager.isEnabled();
        }
        return false;
    }

    public static void LIZIZ(View view, String text) {
        AccessibilityManager accessibilityManager;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(text, "text");
        String packageName = null;
        if (!LIZIZ) {
            LIZIZ = true;
            LIZ.set(LIZ());
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("accessibility");
            if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
                accessibilityManager.addAccessibilityStateChangeListener(new AccessibilityManager.AccessibilityStateChangeListener() { // from class: X.0zMT
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z) {
                        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0zMU
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1897210zMS.LIZ.set(C1897210zMS.LIZ());
                            }
                        });
                    }
                });
            }
        }
        if (LIZ.get() && text.length() != 0) {
            try {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
                Context context = view.getContext();
                if (context != null) {
                    packageName = context.getPackageName();
                }
                accessibilityEventObtain.setPackageName(packageName);
                accessibilityEventObtain.setClassName(view.getClass().getName());
                accessibilityEventObtain.setSource(view);
                accessibilityEventObtain.getText().add(text);
                ViewParent parent = view.getParent();
                if (parent != null) {
                    parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.acc22", "reacce", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
