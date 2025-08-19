package X;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.INitaConfigService;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaConfigServiceImpl;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305501F6b {
    public static final Field LIZ;

    static {
        try {
            LIZ = View.class.getDeclaredField("mContext");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.nit.ut.NitaUtils", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LIZ = null;
        }
    }

    public static Looper LIZIZ() {
        Handler inflateHandler;
        Looper looper;
        if ((C2305571F6i.LIZ() & 64) != 0) {
            INitaConfigService iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin = NitaConfigServiceImpl.createINitaConfigServicebyMonsterPlugin(false);
            if (iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin != null && (inflateHandler = iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin.getInflateHandler()) != null && (looper = inflateHandler.getLooper()) != null) {
                return looper;
            }
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
            return looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
        }
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2, "Looper.getMainLooper()");
        return looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2;
    }

    public static boolean LIZ(Context context) {
        if (context instanceof FragmentActivity) {
            Activity activity = (Activity) context;
            if (activity.isDestroyed() || activity.isFinishing()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LIZLLL(Activity activity, View view) {
        C1F6W c1f6w = C1F6W.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replace start ");
        sb.append(System.currentTimeMillis());
        StringBuilderCache.release(sb);
        c1f6w.getClass();
        Nita nita = Nita.INSTANCE;
        nita.getClass();
        Nita.LJII();
        LJ(activity, view);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("replace end ");
        sb2.append(System.currentTimeMillis());
        StringBuilderCache.release(sb2);
        nita.getClass();
        Nita.LJII();
    }

    public static void LIZJ(Activity activity, View view) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            Field field = LIZ;
            if (view instanceof ViewStub) {
                ((ViewStub) view).setLayoutInflater(LayoutInflater.from(activity).cloneInContext(activity));
            }
            if (view instanceof ProgressBar) {
                Field field2 = (Field) C02PU.LIZ(ProgressBar.class);
                if (field2 != null) {
                    field2.setAccessible(true);
                    Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
                    Thread looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                    Intrinsics.checkExpressionValueIsNotNull(looperThread, "Looper.getMainLooper().thread");
                    field2.set(view, Long.valueOf(looperThread.getId()));
                } else {
                    C1F6W.LIZ.getClass();
                    Nita.INSTANCE.getClass();
                    Nita.LJII();
                }
            }
            if (field != null) {
                field.setAccessible(true);
                field.set(view, activity);
            } else {
                C1F6W.LIZ.getClass();
                Nita.INSTANCE.getClass();
                Nita.LJII();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.nit.ut.NitaUtils", "rep", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJ(Activity activity, View view) {
        int childCount;
        synchronized (view) {
            if (!(view.getContext() instanceof Activity) || (!Intrinsics.areEqual(view.getContext(), activity))) {
                LIZJ(activity, view);
                if ((view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() - 1 >= 0) {
                    int i = 0;
                    while (true) {
                        View childAt = ((ViewGroup) view).getChildAt(i);
                        Intrinsics.checkExpressionValueIsNotNull(childAt, "view.getChildAt(i)");
                        LJ(activity, childAt);
                        if (i == childCount) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
    }
}
