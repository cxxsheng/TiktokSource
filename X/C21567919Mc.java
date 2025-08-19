package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.AdPlayerTaskOptAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Mc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21567919Mc {
    public static final TransmitHandler LJ;
    public static final Looper LJFF;
    public final CopyOnWriteArrayList<C21568119Me> LIZ = new CopyOnWriteArrayList<>();
    public int LIZIZ;
    public final HandlerC21568019Md LIZJ;
    public final C1357030lJC LIZLLL;

    public C21567919Mc() {
        HandlerC21568019Md handlerC21568019Md = new HandlerC21568019Md(this);
        QmiHandler.setName2(handlerC21568019Md, "VideoPlayTaskManager_<init>_playerHandler");
        this.LIZJ = handlerC21568019Md;
        this.LIZLLL = C1357030lJC.LIZ;
    }

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ad_player_task");
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "VideoPlayTaskManager_<clinit>_taskCallBackHandler");
        LJ = transmitHandler;
        if (((Number) AdPlayerTaskOptAB.LIZ.getValue()).intValue() == 2) {
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            Looper looper = pthreadHandlerThreadV2.getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
            LJFF = looper;
            return;
        }
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        LJFF = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
    }

    public final void LIZ(long j) {
        if (this.LIZ.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C21568119Me> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C21568119Me next = it.next();
            if (next.LJFF) {
                next.LIZ(j);
            } else {
                int i = this.LIZIZ;
                int i2 = next.LIZLLL;
                if ((i == i2 && j >= next.LJ) || i > i2) {
                    next.LIZ(j);
                    if (!next.LIZJ) {
                        Intrinsics.checkNotNull(next);
                        arrayList.add(next);
                    } else {
                        next.LIZLLL++;
                    }
                }
            }
        }
        this.LIZ.removeAll(arrayList);
    }
}
