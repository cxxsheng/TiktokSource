package X;

import com.bytedance.kite_device.constants.WorkerStatusEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0I5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465110I5q {
    public static AbstractC465130I5s LIZ(WorkerStatusEnum workerStatusEnum) {
        switch (C465090I5o.LIZ[workerStatusEnum.ordinal()]) {
            case 1:
            case 2:
                return new AbstractC465130I5s() { // from class: X.0I5j
                    @Override // X.AbstractC465130I5s
                    public final void LIZ(Integer num, AbstractC465070I5m abstractC465070I5m, C465100I5p c465100I5p, TransmitHandler transmitHandler, C0HQW c0hqw) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(abstractC465070I5m.LIZIZ());
                        sb.append("SuccessWorkerHandler# Worker流程执行结束，结果=");
                        sb.append(c465100I5p);
                        C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb));
                        abstractC465070I5m.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(abstractC465070I5m.LIZIZ());
                        sb2.append("SuccessWorkerHandler# 当前Worker允许轮询，间隔=");
                        sb2.append(c465100I5p.LIZIZ);
                        C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb2));
                        transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(num.intValue(), abstractC465070I5m), c465100I5p.LIZIZ);
                        C0I5G.LIZ().LIZ.LIZIZ = c465100I5p.LIZLLL;
                        C0I5G.LIZ().LIZ.LIZJ = c465100I5p.LJ;
                        C0I5G.LIZ().LIZ.LJII = true;
                        C0I5G.LIZ().LIZ.LIZLLL = abstractC465070I5m.LIZIZ();
                        C0I5G.LIZ().LIZ.LJ = c465100I5p.LIZIZ;
                        C0I5G.LIZ().LIZ.LIZLLL();
                    }
                };
            case 3:
                return new AbstractC465130I5s() { // from class: X.0I5h
                    @Override // X.AbstractC465130I5s
                    public final void LIZ(final Integer num, final AbstractC465070I5m abstractC465070I5m, final C465100I5p c465100I5p, final TransmitHandler transmitHandler, final C0HQW c0hqw) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(abstractC465070I5m.LIZIZ());
                        sb.append("NetworkNotReadyHandler# 无网状态，开始轮询监听网络连接，轮询间隔= ");
                        sb.append(c465100I5p.LIZJ);
                        sb.append("ms");
                        C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb));
                        C0HOD c0hod = new C0HOD() { // from class: X.0I5f
                            @Override // X.C0HOD
                            public final void LIZ() {
                                C0HQY.LIZ("[worker] ", "NetworkNotReadyHandler# 网络恢复，开始发送事件并上报埋点");
                                if (QmiHandler.hasMessages2(transmitHandler, num.intValue(), abstractC465070I5m)) {
                                    QmiHandler.removeMessages2(transmitHandler, num.intValue(), abstractC465070I5m);
                                    transmitHandler.obtainMessage(num.intValue(), abstractC465070I5m).sendToTarget();
                                }
                                abstractC465070I5m.LIZLLL = null;
                                AbstractC465130I5s.LIZ.LIZIZ(c0hqw.LIZ).LIZIZ(this);
                                C0I5G.LIZ().LIZ.LIZIZ = c465100I5p.LIZLLL;
                                C0I5G.LIZ().LIZ.LIZJ = c465100I5p.LJ;
                                C0I5G.LIZ().LIZ.LJII = true;
                                C0I5G.LIZ().LIZ.LIZLLL = abstractC465070I5m.LIZIZ();
                                C0I5G.LIZ().LIZ.LJ = c465100I5p.LIZIZ;
                                C0I5G.LIZ().LIZ.LIZLLL();
                            }
                        };
                        abstractC465070I5m.LIZLLL = c0hod;
                        C0HO8 c0ho8LIZIZ = AbstractC465130I5s.LIZ.LIZIZ(c0hqw.LIZ);
                        synchronized (c0ho8LIZIZ) {
                            c0ho8LIZIZ.LIZ.add(new WeakReference<>(c0hod));
                            c0ho8LIZIZ.LIZ();
                        }
                        transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(num.intValue(), abstractC465070I5m), c465100I5p.LIZJ);
                    }
                };
            case 4:
                return new AbstractC465130I5s() { // from class: X.0I5i
                    @Override // X.AbstractC465130I5s
                    public final void LIZ(Integer num, AbstractC465070I5m abstractC465070I5m, C465100I5p c465100I5p, TransmitHandler transmitHandler, C0HQW c0hqw) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(abstractC465070I5m.LIZIZ());
                        sb.append("RetryHandler# Worker执行失败，重试 ");
                        sb.append(c465100I5p);
                        C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb));
                        transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(num.intValue(), abstractC465070I5m), c465100I5p.LIZJ);
                        C0I5G.LIZ().LIZ.LJFF = c465100I5p.LJFF;
                        C0I5G.LIZ().LIZ.LIZIZ = c465100I5p.LIZLLL;
                        C0I5G.LIZ().LIZ.LIZJ = c465100I5p.LJ;
                        C0I5G.LIZ().LIZ.LJII = false;
                        C0I5G.LIZ().LIZ.LIZLLL = abstractC465070I5m.LIZIZ();
                        C0I5G.LIZ().LIZ.LIZLLL();
                    }
                };
            case 5:
            case 6:
            case 7:
            case 8:
                return new AbstractC465130I5s() { // from class: X.0I5l
                    @Override // X.AbstractC465130I5s
                    public final void LIZ(Integer num, AbstractC465070I5m abstractC465070I5m, C465100I5p c465100I5p, TransmitHandler transmitHandler, C0HQW c0hqw) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(abstractC465070I5m.LIZIZ());
                        sb.append("FailedWorkerHandler# start handle......, work result = ");
                        sb.append(c465100I5p);
                        C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb));
                        C0I5G.LIZ().LIZ.LJFF = c465100I5p.LJFF;
                        C0I5G.LIZ().LIZ.LIZIZ = c465100I5p.LIZLLL;
                        C0I5G.LIZ().LIZ.LIZJ = c465100I5p.LJ;
                        C0I5G.LIZ().LIZ.LJII = false;
                        C0I5G.LIZ().LIZ.LIZLLL = abstractC465070I5m.LIZIZ();
                        C0I5G.LIZ().LIZ.LIZLLL();
                    }
                };
            default:
                return null;
        }
    }
}
