package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import java.lang.ref.WeakReference;

/* renamed from: X.0Hwk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461630Hwk {
    public static volatile C461630Hwk LIZLLL;
    public static long LJ;
    public boolean LIZ;
    public WeakReference<Activity> LIZIZ;
    public final Object LIZJ = new Object();

    public static C461630Hwk LIZIZ() {
        if (LIZLLL == null) {
            synchronized (C461630Hwk.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C461630Hwk();
                }
            }
        }
        return LIZLLL;
    }

    public static Application LIZ(Context context) {
        if (context != null) {
            if (context instanceof Application) {
                return (Application) context;
            }
            if (context instanceof Activity) {
                return ((Activity) context).getApplication();
            }
            if (context instanceof ContextWrapper) {
                return LIZ(((ContextWrapper) context).getBaseContext());
            }
            return null;
        }
        return null;
    }
}
