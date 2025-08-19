package X;

import O.O;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0ppG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530670ppG {
    public static final SimpleDateFormat LJ = new SimpleDateFormat("MM-dd HH:mm:ss.SSS");
    public Function3<? super Integer, ? super String, ? super Map<String, ? extends Object>, Unit> LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public final String LIZLLL;

    public C1530670ppG() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append('-');
        sb.append(System.currentTimeMillis());
        this.LIZLLL = StringBuilderCache.release(sb);
    }

    public final void LIZIZ(final int i, final String str, final boolean z, final Throwable th, final String str2, final Function0<String> function0) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZLLL);
        sb.append("][");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(']');
        final String strRelease = StringBuilderCache.release(sb);
        final HashMap map = new HashMap();
        map.put("request_id", this.LIZLLL);
        map.put("session_id", this.LIZIZ);
        map.put("url", this.LIZJ);
        ((Handler) ThreadUtils.LIZJ.getValue()).post(new Runnable() { // from class: X.0ppI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                try {
                    objCreateFailure = C1530670ppG.LJ.format(new Date(jCurrentTimeMillis));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.for2.ut.ForestLogger$printOptimize$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                String str3 = (String) objCreateFailure;
                if (str3 == null) {
                    str3 = "";
                }
                String strC = O.C("[", str3, ']', strRelease, (String) function0.invoke());
                int i2 = i;
                if (i2 != 3) {
                    if (i2 != 4) {
                        LogUtils.LIZJ(str, strC, th, z, this.a.LIZ, str2, map);
                        return;
                    } else {
                        LogUtils.LJFF(str, strC, z, this.a.LIZ, str2, map);
                        return;
                    }
                }
                LogUtils.LIZ(str, strC, z, this.a.LIZ, str2, map);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    public static void LIZ(final C1530670ppG c1530670ppG, final int i, String str, String str2, boolean z, Throwable th, String str3, int i2) {
        final String str4 = str3;
        final boolean z2 = z;
        final String str5 = str;
        final Throwable th2 = null;
        if ((i2 & 2) != 0) {
            str5 = null;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        if ((i2 & 16) == 0) {
            th2 = th;
        }
        if ((i2 & 32) != 0) {
            str4 = "";
        }
        c1530670ppG.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(c1530670ppG.LIZLLL);
        sb.append("][");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(']');
        sb.append(str2);
        objectRef.element = StringBuilderCache.release(sb);
        final HashMap map = new HashMap();
        map.put("request_id", c1530670ppG.LIZLLL);
        map.put("session_id", c1530670ppG.LIZIZ);
        map.put("url", c1530670ppG.LIZJ);
        ((Handler) ThreadUtils.LIZJ.getValue()).post(new Runnable() { // from class: X.0ppH
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                try {
                    objCreateFailure = C1530670ppG.LJ.format(new Date(jCurrentTimeMillis));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.for2.ut.ForestLogger$print$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                String str6 = (String) objCreateFailure;
                if (str6 == null) {
                    str6 = "";
                }
                objectRef.element = "[" + str6 + ']' + ((String) objectRef.element);
                int i3 = i;
                if (i3 != 3) {
                    if (i3 != 4) {
                        LogUtils logUtils = LogUtils.INSTANCE;
                        String str7 = str5;
                        String str8 = (String) objectRef.element;
                        Throwable th4 = th2;
                        boolean z3 = z2;
                        Function3<? super Integer, ? super String, ? super Map<String, ? extends Object>, Unit> function3 = this.a.LIZ;
                        String str9 = str4;
                        HashMap map2 = map;
                        logUtils.getClass();
                        LogUtils.LIZJ(str7, str8, th4, z3, function3, str9, map2);
                        return;
                    }
                    LogUtils logUtils2 = LogUtils.INSTANCE;
                    String str10 = str5;
                    String str11 = (String) objectRef.element;
                    boolean z4 = z2;
                    Function3<? super Integer, ? super String, ? super Map<String, ? extends Object>, Unit> function32 = this.a.LIZ;
                    String str12 = str4;
                    HashMap map3 = map;
                    logUtils2.getClass();
                    LogUtils.LJFF(str10, str11, z4, function32, str12, map3);
                    return;
                }
                LogUtils logUtils3 = LogUtils.INSTANCE;
                String str13 = str5;
                String str14 = (String) objectRef.element;
                boolean z5 = z2;
                Function3<? super Integer, ? super String, ? super Map<String, ? extends Object>, Unit> function33 = this.a.LIZ;
                String str15 = str4;
                HashMap map4 = map;
                logUtils3.getClass();
                LogUtils.LIZ(str13, str14, z5, function33, str15, map4);
            }
        });
    }
}
