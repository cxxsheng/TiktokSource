package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671740QGj {
    public final InteractAnimationController LIZ;
    public final CopyOnWriteArrayList<InterfaceC671790QGo> LIZIZ;
    public final C671780QGn LIZJ;
    public final HashMap<Integer, Long> LIZLLL;
    public final TransmitHandler LJ;
    public String LJFF;
    public HashSet<Integer> LJI;
    public final CopyOnWriteArrayList<InterfaceC671700QGf> LJII;
    public final C671770QGm LJIIIIZZ;

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractAnimation.InteractionAnimationExecutor_");
        sb.append(this.LJFF);
        C671670QGc.LIZ(StringBuilderCache.release(sb), "notifyAllAnimationOver");
        Iterator<InterfaceC671700QGf> it = this.LJII.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LJ(this.LJFF);
        }
    }

    public final boolean LIZ(int i) {
        Iterator<InterfaceC671790QGo> it = this.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            if (it.next().getType() == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0QGm] */
    public C671740QGj(InteractAnimationController animationController) {
        Intrinsics.checkNotNullParameter(animationController, "animationController");
        this.LIZ = animationController;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        this.LIZJ = new C671780QGn();
        this.LIZLLL = new HashMap<>();
        this.LJFF = "";
        this.LJII = new CopyOnWriteArrayList<>();
        this.LJIIIIZZ = new AbstractC671810QGq() { // from class: X.0QGm
            @Override // X.InterfaceC1895150zJ8
            public final void LIZLLL(InterfaceC671790QGo task) {
                InterfaceC671790QGo interfaceC671790QGoLIZJ;
                Intrinsics.checkNotNullParameter(task, "task");
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    if (this.LIZ.LIZIZ.contains(task)) {
                        task.recycle();
                        this.LIZ.LIZIZ.remove(task);
                        if (task.LIZ() == 2 && this.LIZ.LIZJ.LIZ(task.getType()) > 0 && (interfaceC671790QGoLIZJ = this.LIZ.LIZJ.LIZJ(task.getType())) != null) {
                            this.LIZ.LIZIZ(interfaceC671790QGoLIZJ);
                        }
                        if (this.LIZ.LIZJ.LIZIZ() == 0 && this.LIZ.LIZIZ.size() == 0) {
                            this.LIZ.LIZJ();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("InteractAnimation.InteractionAnimationExecutor_");
                        sb.append(this.LIZ.LJFF);
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onAnimationOver recycle task ");
                        sb2.append(task.getTaskID());
                        sb2.append(", taskType : ");
                        sb2.append(task.getType());
                        ALogger.d(strRelease, StringBuilderCache.release(sb2));
                        return;
                    }
                    return;
                }
                TransmitHandler transmitHandler = this.LIZ.LJ;
                if (transmitHandler == null) {
                    return;
                }
                Intrinsics.checkNotNull(transmitHandler);
                Message messageObtainMessage = transmitHandler.obtainMessage(512);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                messageObtainMessage.obj = task;
                TransmitHandler transmitHandler2 = this.LIZ.LJ;
                Intrinsics.checkNotNull(transmitHandler2);
                transmitHandler2.sendMessage(messageObtainMessage);
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0QGl
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message msg) {
                InterfaceC671790QGo interfaceC671790QGoLIZJ;
                TransmitHandler transmitHandler2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if ((i & 256) == 256) {
                    this.a.getClass();
                    int i2 = i & 255;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("InteractAnimation.InteractionAnimationExecutor_");
                    sb.append(this.a.LJFF);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleMessage taskType : ");
                    sb2.append(i2);
                    sb2.append(" time :  ");
                    sb2.append(System.currentTimeMillis());
                    C671670QGc.LIZ(strRelease, StringBuilderCache.release(sb2));
                    InterfaceC671790QGo interfaceC671790QGoLIZJ2 = this.a.LIZJ.LIZJ(i2);
                    if (interfaceC671790QGoLIZJ2 == null) {
                        return;
                    }
                    if (this.a.LIZJ.LIZ(i2) > 0 && (transmitHandler2 = this.a.LJ) != null && !QmiHandler.hasMessages2(transmitHandler2, msg.what)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("InteractAnimation.InteractionAnimationExecutor_");
                        sb3.append(this.a.LJFF);
                        String strRelease2 = StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("handleMessage taskType : ");
                        sb4.append(i2);
                        sb4.append(" has more and no");
                        C671670QGc.LIZ(strRelease2, StringBuilderCache.release(sb4));
                        TransmitHandler transmitHandler3 = this.a.LJ;
                        if (transmitHandler3 != null) {
                            transmitHandler3.sendEmptyMessageDelayed(msg.what, interfaceC671790QGoLIZJ2.LIZIZ());
                        }
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("InteractAnimation.InteractionAnimationExecutor_");
                    sb5.append(this.a.LJFF);
                    String strRelease3 = StringBuilderCache.release(sb5);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("handleMessage execute ");
                    sb6.append(i2);
                    sb6.append(" task");
                    C671670QGc.LIZ(strRelease3, StringBuilderCache.release(sb6));
                    this.a.LIZIZ(interfaceC671790QGoLIZJ2);
                    return;
                }
                if (i == 512) {
                    Object obj = msg.obj;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.animation.IInteractAnimationTask");
                    InterfaceC671790QGo interfaceC671790QGo = (InterfaceC671790QGo) obj;
                    if (this.a.LIZIZ.contains(interfaceC671790QGo)) {
                        interfaceC671790QGo.recycle();
                        this.a.LIZIZ.remove(interfaceC671790QGo);
                        if (interfaceC671790QGo.LIZ() == 2 && this.a.LIZJ.LIZ(interfaceC671790QGo.getType()) > 0 && (interfaceC671790QGoLIZJ = this.a.LIZJ.LIZJ(interfaceC671790QGo.getType())) != null) {
                            this.a.LIZIZ(interfaceC671790QGoLIZJ);
                        }
                        if (this.a.LIZJ.LIZIZ() == 0 && this.a.LIZIZ.size() == 0) {
                            this.a.LIZJ();
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("InteractAnimation.InteractionAnimationExecutor_");
                        sb7.append(this.a.LJFF);
                        String strRelease4 = StringBuilderCache.release(sb7);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("onAnimationOver recycle task , taskType : ");
                        sb8.append(interfaceC671790QGo.getType());
                        C671670QGc.LIZ(strRelease4, StringBuilderCache.release(sb8));
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("InteractAnimation.InteractionAnimationExecutor_");
                        sb9.append(this.a.LJFF);
                        C671670QGc.LIZ(StringBuilderCache.release(sb9), "handleMessage recycle task");
                    }
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "InteractionAnimationExecutor_<init>_mHandler");
        this.LJ = transmitHandler;
    }

    public final synchronized void LIZIZ(final InterfaceC671790QGo task) {
        TransmitHandler transmitHandler;
        Intrinsics.checkNotNullParameter(task, "task");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iLIZ = task.LIZ();
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ != 3) {
                    if (iLIZ == 4 && task.LIZIZ() > 0 && this.LIZLLL.get(Integer.valueOf(task.getType())) != null) {
                        Long l = this.LIZLLL.get(Integer.valueOf(task.getType()));
                        Intrinsics.checkNotNull(l);
                        if (jCurrentTimeMillis - l.longValue() < task.LIZIZ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("InteractAnimation.InteractionAnimationExecutor_");
                            sb.append(this.LJFF);
                            String strRelease = StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("execute ");
                            sb2.append(task.getType());
                            sb2.append(" task duration is too short so push it to queue");
                            C671670QGc.LIZ(strRelease, StringBuilderCache.release(sb2));
                            this.LIZJ.LIZLLL(task);
                            TransmitHandler transmitHandler2 = this.LJ;
                            if (transmitHandler2 != null && !QmiHandler.hasMessages2(transmitHandler2, task.getType() | 256) && (transmitHandler = this.LJ) != null) {
                                int type = task.getType() | 256;
                                long jLIZIZ = task.LIZIZ();
                                Long l2 = this.LIZLLL.get(Integer.valueOf(task.getType()));
                                Intrinsics.checkNotNull(l2);
                                transmitHandler.sendEmptyMessageDelayed(type, (jLIZIZ + l2.longValue()) - jCurrentTimeMillis);
                            }
                            return;
                        }
                    }
                } else if (task.LIZIZ() > 0 && this.LIZLLL.get(Integer.valueOf(task.getType())) != null) {
                    Long l3 = this.LIZLLL.get(Integer.valueOf(task.getType()));
                    Intrinsics.checkNotNull(l3);
                    if (jCurrentTimeMillis - l3.longValue() < task.LIZIZ()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("InteractAnimation.InteractionAnimationExecutor_");
                        sb3.append(this.LJFF);
                        String strRelease2 = StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("execute ");
                        sb4.append(task.getType());
                        sb4.append(" task duration is too short so throw it");
                        C671670QGc.LIZ(strRelease2, StringBuilderCache.release(sb4));
                        return;
                    }
                }
            } else if (LIZ(task.getType())) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("InteractAnimation.InteractionAnimationExecutor_");
                sb5.append(this.LJFF);
                String strRelease3 = StringBuilderCache.release(sb5);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("same type task is working : ");
                sb6.append(task.getType());
                sb6.append(" so push it in waitingQueue");
                C671670QGc.LIZ(strRelease3, StringBuilderCache.release(sb6));
                this.LIZJ.LIZLLL(task);
                return;
            }
        } else if (LIZ(task.getType())) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("InteractAnimation.InteractionAnimationExecutor_");
            sb7.append(this.LJFF);
            String strRelease4 = StringBuilderCache.release(sb7);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("same type task is working : ");
            sb8.append(task.getType());
            sb8.append(" so throw it");
            C671670QGc.LIZ(strRelease4, StringBuilderCache.release(sb8));
            return;
        }
        if (!task.LIZLLL(this.LIZ)) {
            return;
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("InteractAnimation.InteractionAnimationExecutor_");
        sb9.append(this.LJFF);
        String strRelease5 = StringBuilderCache.release(sb9);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("execute task currentTime ");
        sb10.append(jCurrentTimeMillis);
        C671670QGc.LIZ(strRelease5, StringBuilderCache.release(sb10));
        this.LIZLLL.put(Integer.valueOf(task.getType()), Long.valueOf(jCurrentTimeMillis));
        task.LJFF(this.LJIIIIZZ);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            task.startAnimation();
            this.LIZIZ.add(task);
        } else {
            TransmitHandler transmitHandler3 = this.LJ;
            if (transmitHandler3 != null) {
                transmitHandler3.post(new Runnable() { // from class: X.0QGp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        task.startAnimation();
                        this.LIZIZ.add(task);
                    }
                });
            }
        }
    }
}
