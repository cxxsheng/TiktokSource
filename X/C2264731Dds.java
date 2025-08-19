package X;

import android.view.accessibility.AccessibilityManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1Dds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264731Dds {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static boolean LIZIZ;

    @JvmStatic
    public static final boolean LIZ() {
        AccessibilityManager accessibilityManager;
        Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
            return accessibilityManager.isTouchExplorationEnabled();
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        AccessibilityManager accessibilityManager;
        Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
            return accessibilityManager.isEnabled();
        }
        return false;
    }

    public static boolean LIZJ() {
        AccessibilityManager accessibilityManager;
        if (!LIZIZ) {
            LIZIZ = true;
            LIZ.set(LIZIZ());
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("accessibility");
            if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
                accessibilityManager.addAccessibilityStateChangeListener(new AccessibilityManager.AccessibilityStateChangeListener() { // from class: X.1Ddt
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z) {
                        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.1Ddu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AtomicBoolean atomicBoolean = C2264731Dds.LIZ;
                                if (atomicBoolean != null) {
                                    atomicBoolean.set(C2264731Dds.LIZIZ());
                                }
                            }
                        });
                    }
                });
            }
        }
        return LIZ.get();
    }
}
