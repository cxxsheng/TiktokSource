package X;

import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0OBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C619480OBj {
    public static final Method LIZIZ;
    public static final Method LIZJ;
    public static final Method LIZLLL;
    public static final Method LJ;
    public final RecyclerView.ViewHolder LIZ;

    static {
        try {
            RecyclerView.ViewHolder.class.getDeclaredMethod("shouldIgnore", new Class[0]).setAccessible(true);
            Method declaredMethod = RecyclerView.ViewHolder.class.getDeclaredMethod("isInvalid", new Class[0]);
            LIZIZ = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = RecyclerView.ViewHolder.class.getDeclaredMethod("isRemoved", new Class[0]);
            LIZJ = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Class cls = Integer.TYPE;
            Method declaredMethod3 = RecyclerView.ViewHolder.class.getDeclaredMethod("setFlags", cls, cls);
            LJ = declaredMethod3;
            declaredMethod3.setAccessible(true);
            try {
                LIZLLL = RecyclerView.ViewHolder.class.getDeclaredMethod("isChanged", new Class[0]);
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ViewHolderWrapper", "<clinit>", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                LIZLLL = RecyclerView.ViewHolder.class.getDeclaredMethod("isUpdated", new Class[0]);
            }
            LIZLLL.setAccessible(true);
        } catch (NoSuchMethodException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ViewHolderWrapper", "<clinit>", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public C619480OBj(RecyclerView.ViewHolder viewHolder) {
        this.LIZ = viewHolder;
    }

    public static void LIZ(RecyclerView.ViewHolder viewHolder, int i) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJ, viewHolder, new Object[]{0, Integer.valueOf(i)});
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ViewHolderWrapper", "setFlags", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (InvocationTargetException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.vlayout.ExposeLinearLayoutManagerEx$ViewHolderWrapper", "setFlags", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
