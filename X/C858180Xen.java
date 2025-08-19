package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.view.MotionTransform;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858180Xen {
    public static WindowCallbackC1907240zcd LIZ;
    public static int LIZIZ;
    public static List<? extends AbstractC858420XfB> LIZJ = new ArrayList();
    public static final C0WNU LIZLLL;
    public static InterfaceC858250Xeu LJ;
    public static MotionTransform LJFF;

    public static void LIZ() {
        LIZIZ = 0;
        LIZJ = new ArrayList();
        LIZ = null;
    }

    static {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        C0WNU c0wnu = new C0WNU(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, true);
        QmiHandler.setName2(c0wnu, "EventEmitter_<clinit>_uiHandler");
        LIZLLL = c0wnu;
    }

    public static void LIZIZ() {
        AbstractC858420XfB abstractC858420XfB;
        long jLIZ;
        if (LIZJ.get(0).LIZIZ()) {
            LLog.LJIIIZ.getClass();
            LLog.LJFF("EventEmitter", new IllegalStateException("first action async error"), "", new Object[0]);
            InterfaceC858250Xeu interfaceC858250Xeu = LJ;
            if (interfaceC858250Xeu != null) {
                interfaceC858250Xeu.onError("first action async error");
            }
            LIZ();
            return;
        }
        int i = LIZIZ;
        if (i == 0) {
            abstractC858420XfB = LIZJ.get(i);
        } else {
            abstractC858420XfB = LIZJ.get(i - 1);
        }
        AbstractC858420XfB abstractC858420XfB2 = LIZJ.get(LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prev = ");
        sb.append(abstractC858420XfB.LJFF());
        sb.append('\n');
        sb.append(" next = ");
        sb.append(abstractC858420XfB2.LJFF());
        sb.append('\n');
        sb.append(" syncIndex ");
        sb.append(LIZIZ);
        LLog.LIZIZ("EventEmitter", StringBuilderCache.release(sb), new Object[0]);
        if ((abstractC858420XfB2 instanceof C858340Xf3) && LIZIZ < LIZJ.size() - 1) {
            jLIZ = 0;
        } else {
            jLIZ = abstractC858420XfB2.LIZ() - abstractC858420XfB.LIZ();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("delay: ");
        sb2.append(jLIZ);
        LLog.LIZIZ("EventEmitter", StringBuilderCache.release(sb2), new Object[0]);
        LIZLLL.postDelayed(new Runnable() { // from class: X.0Xeo
            public CallbackRunnable _d_p;

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
            
                if (r6 == null) goto L15;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 355
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC858190Xeo.run():void");
            }
        }, jLIZ);
    }
}
