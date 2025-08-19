package X;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0zMV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897240zMV {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static boolean LIZIZ;

    public static boolean LIZ() {
        boolean zIsEnabled;
        AccessibilityManager accessibilityManager;
        AccessibilityManager accessibilityManager2;
        if (!LIZIZ) {
            LIZIZ = true;
            AtomicBoolean atomicBoolean = LIZ;
            Object systemService = C1740710vI2.LIZJ().getSystemService("accessibility");
            if ((systemService instanceof AccessibilityManager) && (accessibilityManager2 = (AccessibilityManager) systemService) != null) {
                zIsEnabled = accessibilityManager2.isEnabled();
            } else {
                zIsEnabled = false;
            }
            atomicBoolean.set(zIsEnabled);
            Object systemService2 = C1740710vI2.LIZJ().getSystemService("accessibility");
            if ((systemService2 instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService2) != null) {
                accessibilityManager.addAccessibilityStateChangeListener(new AccessibilityManager.AccessibilityStateChangeListener() { // from class: X.0zMX
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z) {
                        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0zMW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean zIsEnabled2;
                                AccessibilityManager accessibilityManager3;
                                AtomicBoolean atomicBoolean2 = C1897240zMV.LIZ;
                                Object systemService3 = C1740710vI2.LIZJ().getSystemService("accessibility");
                                if ((systemService3 instanceof AccessibilityManager) && (accessibilityManager3 = (AccessibilityManager) systemService3) != null) {
                                    zIsEnabled2 = accessibilityManager3.isEnabled();
                                } else {
                                    zIsEnabled2 = false;
                                }
                                atomicBoolean2.set(zIsEnabled2);
                            }
                        });
                    }
                });
            }
        }
        return LIZ.get();
    }

    public static void LIZIZ(View view, CharSequence charSequence) {
        if (LIZ() && view != null && charSequence != null) {
            view.setImportantForAccessibility(1);
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
            accessibilityEventObtain.setClassName(view.getClass().getName());
            accessibilityEventObtain.setSource(view);
            accessibilityEventObtain.getText().add(charSequence);
            view.getParent().requestSendAccessibilityEvent(view, accessibilityEventObtain);
        }
    }
}
