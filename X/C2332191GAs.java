package X;

import Y.ACallableS73S0300000_50;
import Y.ARunnableS386S0100000_50;
import Y.ARunnableS56S1100000_50;
import Y.ARunnableS8S2200000_50;
import android.net.Uri;
import android.os.AsyncTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.services.IPiaLifeCycleService;
import com.bytedance.pia.core.setting.Config;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.pia.core.tracing.OnlineTracing;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.HashMap;
import java.util.concurrent.FutureTask;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1GAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332191GAs implements IPiaLifeCycleService {
    public static final C2332191GAs LIZ = new C2332191GAs();

    @Override // com.bytedance.pia.core.api.services.IPiaLifeCycleService
    public final boolean LIZJ(String str) {
        Object objCreateFailure;
        if (str == null) {
            return false;
        }
        Lazy<Settings> lazy = Settings.LJJIII;
        Object obj = null;
        if (!C19869612hv.LIZ().LJIILJJIL() && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "__pia_manifest__", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "_pia_", false, 2, (Object) null)) {
            return false;
        }
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.se.pia7", "sup", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return LIZLLL((Uri) obj);
    }

    public static boolean LIZLLL(Uri uri) {
        if (uri != null && C029N.LIZJ(uri)) {
            Config config = Config.LJI;
            Lazy<Settings> lazy = Settings.LJJIII;
            if (!C19869612hv.LIZ().LJIILIIL() || !C19869612hv.LIZ().LJIIIZ(uri) || C19869612hv.LIZ().LJIIL(uri)) {
                return false;
            }
            if (uri.getBooleanQueryParameter("__pia_manifest__", false)) {
                return true;
            }
            if (C19869612hv.LIZ().LJIILJJIL()) {
                if (Settings.LJJIIJZLJL && C2332141GAn.LIZ.LIZIZ(uri) == null) {
                    C1GAW.LIZ.getClass();
                    if (C1GAW.LJIIIIZZ) {
                        String strLJ = C029N.LJ(uri, null);
                        if ((strLJ != null && (C1GAW.LJIIIZ.contains(strLJ) || C1GAW.LJIIJJI.contains(strLJ))) || uri.getBooleanQueryParameter("_pia_", false)) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            } else if (uri.getBooleanQueryParameter("_pia_", false)) {
                if (!Settings.LJJIIJZLJL || C2332141GAn.LIZ.LIZIZ(uri) != null) {
                    return true;
                }
                C1GAW.LIZ.getClass();
                if (!C1GAW.LJIIIIZZ) {
                    return true;
                }
                String strLJ2 = C029N.LJ(uri, null);
                if (strLJ2 != null && (C1GAW.LJIIIZ.contains(strLJ2) || C1GAW.LJIIJJI.contains(strLJ2))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.pia.core.api.services.IPiaLifeCycleService
    public final C2332401GBn LIZIZ(Object obj, String str) {
        if (str == null) {
            return null;
        }
        return new C2332401GBn(str, obj);
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [X.1GAv, java.lang.Object] */
    @Override // com.bytedance.pia.core.api.services.IPiaLifeCycleService
    public final C2332221GAv LIZ(final Object obj, final String str, final String str2) {
        IPiaLifeCycleService.WarmupStage warmupStage = IPiaLifeCycleService.WarmupStage.Activate;
        C2332121GAl.LIZ.getClass();
        Lazy<Settings> lazy = Settings.LJJIII;
        if (C19869612hv.LIZ().LJIJI()) {
            if (!((HashMap) C1GB4.LIZ.LIZ).containsKey(str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Warmup] failed to warmup because there is no env for ");
                sb.append(str2);
                C1GBK.LIZIZ(StringBuilderCache.release(sb));
                return null;
            }
            C2332201GAt c2332201GAt = new C2332201GAt();
            c2332201GAt.LIZIZ = str;
            c2332201GAt.LIZ = str2;
            c2332201GAt.LIZJ = obj;
            c2332201GAt.LIZLLL = true;
            final String strLIZIZ = c2332201GAt.LIZIZ();
            if (strLIZIZ == null || strLIZIZ.isEmpty()) {
                return null;
            }
            C1GB8 c1gb8 = OnlineTracing.LJIIZILJ;
            synchronized (OnlineTracing.class) {
                OnlineTracing.LJIIZILJ.LIZIZ(strLIZIZ);
            }
            if (IPiaLifeCycleService.WarmupStage.Load == warmupStage) {
                C1GBV.LIZJ(c2332201GAt);
                return null;
            }
            C2332211GAu c2332211GAu = new C2332211GAu();
            final C1GBE c1gbe = new C1GBE();
            final FutureTask<C2332391GBm> futureTask = new FutureTask<>(new ACallableS73S0300000_50(c2332201GAt, c2332211GAu, c1gbe, 2));
            if (C2332181GAr.LIZ.putIfAbsent(strLIZIZ, futureTask) != null) {
                return null;
            }
            if (C19869612hv.LIZJ()) {
                ThreadUtil.LIZLLL(new ARunnableS8S2200000_50(c2332211GAu, str, str2, obj, 1));
                Runnable runnable = new Runnable() { // from class: X.1GBD
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 273
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1GBD.run():void");
                    }
                };
                Lazy<Settings> lazy2 = Settings.LJJIII;
                if (C19869612hv.LIZJ()) {
                    AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR).execute(runnable);
                } else {
                    ThreadUtil.LIZJ(runnable);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Runtime] start to warmup, url=");
            sb2.append(str);
            C1GBK.LJFF(StringBuilderCache.release(sb2));
            ?? r4 = new C1FSC() { // from class: X.1GAv
                @Override // X.C1FSC
                public final void release() {
                    ThreadUtil.LIZJ(new ARunnableS56S1100000_50(futureTask, strLIZIZ, 4));
                }
            };
            ThreadUtil.LIZJ(futureTask);
            ThreadUtil.LIZ().postDelayed(new ARunnableS386S0100000_50(r4, 17), 30000L);
            return r4;
        }
        return null;
    }
}
