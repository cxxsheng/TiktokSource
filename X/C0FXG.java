package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXG, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FXG {
    public static final LifecycleOwner LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (LifecycleOwner) LIZIZ(context, LifecycleOwner.class);
    }

    public static void LJFF(Function0 tryExec) {
        Intrinsics.checkNotNullParameter(tryExec, "tryExec");
        try {
            tryExec.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.ToolsKt", "trcat1", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final Integer LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ToolsKt", "safeToColor", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 12);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T LIZIZ(Context context, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (clazz.isInstance(context)) {
            return context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            return (T) LIZIZ(baseContext, clazz);
        }
        return null;
    }

    public static final void LIZ(final MutableLiveData mutableLiveData, LifecycleOwner lifecycleOwner, final Observer observer) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner != null) {
            try {
                mutableLiveData.removeObserver(observer);
                mutableLiveData.observeForever(observer);
                lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.08za
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            mutableLiveData.removeObserver(observer);
                        }
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ToolsKt", "autoRemoveObserveForever", "java/lang/Exception", ProfileManager.VERSION);
                String stackTraceString = Log.getStackTraceString(e);
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                C559630LqQ.LJFF(stackTraceString, false, false, false, 14);
            }
        }
    }

    public static final <T> void LIZLLL(LiveData<T> liveData, LifecycleOwner lifecycleOwner, com.ss.android.ugc.aweme.compat.nullable.Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner != null) {
            try {
                liveData.removeObserver(observer);
                liveData.observe(lifecycleOwner, observer);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ToolsKt", "observeSafety", "java/lang/Exception", ProfileManager.VERSION);
                String stackTraceString = Log.getStackTraceString(e);
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                C559630LqQ.LJFF(stackTraceString, false, false, false, 14);
            }
        }
    }
}
