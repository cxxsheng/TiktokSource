package X;

import com.bytedance.lynx.webview.extension.BrowserPreInitExecutor;

/* renamed from: X.19r5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21710019r5 {
    public static volatile C21710019r5 LIZJ;
    public C21701719pk LIZ;
    public final boolean[] LIZIZ = new boolean[BrowserPreInitExecutor.PreInitAction.values().length];

    public static C21710019r5 LIZ() {
        if (LIZJ == null) {
            synchronized (C21710019r5.class) {
                if (LIZJ == null) {
                    LIZJ = new C21710019r5();
                }
            }
        }
        return LIZJ;
    }
}
