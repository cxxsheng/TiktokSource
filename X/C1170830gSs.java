package X;

import android.os.Process;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.net.SearchThreadPriorityExperiment;
import com.ss.android.ugc.aweme.net.CronetDepeendAdapter;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gSs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170830gSs {
    public static final String LIZ;
    public static int LIZIZ;
    public static final Object LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sp_key_priority_toast_switch");
        sb.append("_repo");
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = -1;
        LIZJ = new Object();
    }

    @JvmStatic
    public static final void LIZJ(int i) {
        int threadPriority;
        try {
            threadPriority = Process.getThreadPriority(Process.myTid());
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ne.sea154", "boo2thpri2", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            threadPriority = 0;
        }
        LIZLLL(Process.myTid(), threadPriority, i);
    }

    public static void LJFF(int i) {
        JatoXL.resetPriority(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("恢复线程优先级，tid: ");
        sb.append(i);
        LJI(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("resetThreadPriority, tid:");
        sb2.append(i);
        sb2.append(',');
        CachalotALog.LJ("SearchRequestPriorityUtils", StringBuilderCache.release(sb2));
    }

    public static void LJI(String str) {
        if (SearchTool.LJIIJJI() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(LIZ, 1).getBoolean("sp_key_priority_toast_switch", false)) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
        }
    }

    public static void LIZIZ(String str) throws IllegalArgumentException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("boostTTNetThreadPriority, scene:");
        sb.append(str);
        CachalotALog.LJ("SearchRequestPriorityUtils", StringBuilderCache.release(sb));
        if (((Boolean) SearchThreadPriorityExperiment.LIZJ.getValue()).booleanValue() && StringExtKt.isNotNullOrEmpty(str)) {
            Lazy lazy = SearchThreadPriorityExperiment.LJ;
            if (lazy.getValue() != null && CollectionsKt___CollectionsKt.contains((List) lazy.getValue(), str)) {
                LIZ(((Number) SearchThreadPriorityExperiment.LIZLLL.getValue()).intValue(), str);
            }
        }
    }

    public static void LJ(String str) {
        if (C1167080gMp.LIZIZ) {
            synchronized (LIZJ) {
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resetTTNetThreadPriority");
                sb.append(str);
                sb.append(" boostTTNetThreadPriority");
                sb.append(LIZIZ);
                log.d("SearchRequestPriorityUtils", StringBuilderCache.release(sb));
                if (LIZIZ == -1) {
                    return;
                } else {
                    LIZIZ = -1;
                }
            }
        }
        CronetDepeendAdapter cronetDepeendAdapter = CronetDepeendAdapter.INSTANCE;
        LJFF(cronetDepeendAdapter.getChromiumNetTid());
        LJFF(cronetDepeendAdapter.getTtNetAnTid());
    }

    public static void LIZ(int i, String str) throws IllegalArgumentException {
        int threadPriority;
        if (C1167080gMp.LIZIZ) {
            synchronized (LIZJ) {
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("boostTTNetThreadPriority");
                sb.append(str);
                sb.append(" boostTTNetThreadPriority");
                sb.append(LIZIZ);
                log.d("SearchRequestPriorityUtils", StringBuilderCache.release(sb));
                if (LIZIZ != -1) {
                    return;
                } else {
                    LIZIZ = i;
                }
            }
        }
        CronetDepeendAdapter cronetDepeendAdapter = CronetDepeendAdapter.INSTANCE;
        int chromiumNetTid = cronetDepeendAdapter.getChromiumNetTid();
        int threadPriority2 = 0;
        try {
            threadPriority = Process.getThreadPriority(chromiumNetTid);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ne.sea154", "boo2thpri2", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            threadPriority = 0;
        }
        LIZLLL(chromiumNetTid, threadPriority, i);
        int ttNetAnTid = cronetDepeendAdapter.getTtNetAnTid();
        try {
            threadPriority2 = Process.getThreadPriority(ttNetAnTid);
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ne.sea154", "boo2thpri2", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        LIZLLL(ttNetAnTid, threadPriority2, i);
    }

    public static void LIZLLL(int i, int i2, int i3) {
        int i4 = i2 - i3;
        if (i4 <= -20) {
            JatoXL.setPriority(i, -20);
        } else if (i4 >= 19) {
            JatoXL.setPriority(i, 19);
        } else {
            JatoXL.setPriority(i, i4);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("提升线程优先级：tid：");
        sb.append(i);
        sb.append(", rawPriority: ");
        sb.append(i2);
        sb.append(", addNum: ");
        sb.append(i3);
        LJI(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("boostThreadPriority, tid:");
        sb2.append(i);
        sb2.append(", rawPriority:");
        sb2.append(i2);
        sb2.append(", addNum:");
        sb2.append(i3);
        CachalotALog.LJ("SearchRequestPriorityUtils", StringBuilderCache.release(sb2));
    }
}
