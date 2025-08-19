package Y;

import X.C116U;
import X.C1294110jfi;
import X.C158T;
import X.C19343610fH;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes33.dex */
public class ACallableS0S1110200_38 implements Callable {
    public final int $t;
    public long j3;
    public long j4;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1110200_38 aCallableS0S1110200_38) {
        try {
            int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
            long j = aCallableS0S1110200_38.j3;
            long j2 = aCallableS0S1110200_38.j4;
            int iLJI = NoticeConstantsHelper.LJI();
            int iLIZIZ2 = C1294110jfi.LIZIZ();
            boolean z = aCallableS0S1110200_38.z2;
            String str = aCallableS0S1110200_38.s0;
            if (str == null) {
                str = "";
            }
            return C158T.LIZ(j, j2, iLJI, null, iLIZIZ, iLIZIZ2, z, 0, str, ((C116U) aCallableS0S1110200_38.l1).a.LIZ, null, 0);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.fan2.FansNoticeModel$fetchNoticeCallable$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static final Object call$1(ACallableS0S1110200_38 aCallableS0S1110200_38) throws ExecutionException, InterruptedException {
        try {
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(2);
            Future futureSubmit = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.submit(new ACallableS425S0100000_38((C116U) aCallableS0S1110200_38.l1, 7));
            C116U c116u = (C116U) aCallableS0S1110200_38.l1;
            long j = aCallableS0S1110200_38.j3;
            long j2 = aCallableS0S1110200_38.j4;
            String str = aCallableS0S1110200_38.s0;
            boolean z = aCallableS0S1110200_38.z2;
            c116u.getClass();
            Future futureSubmit2 = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.submit(new ACallableS0S1110200_38(j, j2, c116u, str, z, 0));
            try {
                try {
                    futureSubmit.get();
                } catch (ExecutionException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.fan2.FansNoticeModel$noticeAndContactParallelCallable$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                }
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.soc.fan2.FansNoticeModel$noticeAndContactParallelCallable$1", "cal", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
            Object obj = futureSubmit2.get();
            executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.shutdown();
            return obj;
        } catch (ExecutionException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.soc.fan2.FansNoticeModel$noticeAndContactParallelCallable$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e3);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS0S1110200_38(long r2, long r4, X.C116U r6, java.lang.String r7, boolean r8, int r9) {
        /*
            r1 = this;
            r1.$t = r9
            if (r9 == 0) goto L13
            r0 = r1
            r0.l1 = r6
            r0.j3 = r2
            r0.j4 = r4
            r0.s0 = r7
            r0.z2 = r8
        Lf:
            r0.<init>()
            return
        L13:
            r0 = r1
            r0.j3 = r2
            r0.j4 = r4
            r0.z2 = r8
            r0.s0 = r7
            r0.l1 = r6
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S1110200_38.<init>(long, long, X.116U, java.lang.String, boolean, int):void");
    }
}
