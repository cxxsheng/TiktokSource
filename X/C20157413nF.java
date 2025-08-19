package X;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.bytedance.common.wschannel.utils.Utils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13nF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20157413nF {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final HandlerC20157313nE LIZLLL;
    public final C20158513nQ LJ;
    public C20158713nS LJFF;
    public final C20157513nG LJI;
    public final Context LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;
    public final List<InterfaceC20158313nO> LJIIJJI;
    public final List<InterfaceC20158113nM> LJIIL;

    public final void LIZJ(InterfaceC20158313nO listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.LJIIJJI) {
            if (!this.LJIIJJI.contains(listener)) {
                this.LJIIJJI.add(listener);
            }
        }
    }

    public final void LIZ(C20156813n9 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        synchronized (this.LJIIJJI) {
            Iterator<InterfaceC20158313nO> it = this.LJIIJJI.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(info);
            }
        }
    }

    public final void LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openThreadCpuCollect:");
        sb.append(z);
        C1282400jMp.LIZ(StringBuilderCache.release(sb));
        if (!Boolean.valueOf(this.LJIIJ).equals(Boolean.valueOf(z))) {
            this.LJIIJ = z;
            HandlerC20157313nE handlerC20157313nE = this.LIZLLL;
            if (handlerC20157313nE != null) {
                handlerC20157313nE.sendEmptyMessage(this.LIZJ);
            }
        }
    }

    public final void LIZLLL(InterfaceC20158113nM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.LJIIL) {
            if (!((ArrayList) this.LJIIL).contains(listener)) {
                ((ArrayList) this.LJIIL).add(listener);
                listener.LIZ(this.LJFF);
            }
        }
    }

    public C20157413nF(final Looper looper, C20158513nQ config, Context context) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = 1;
        this.LIZIZ = 2;
        this.LIZJ = 3;
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
        this.LJII = context;
        this.LJ = config;
        if (Utils.isMainProcess(context, config.LIZJ)) {
            this.LJIIIIZZ = C20152713mU.LJI().LJ();
            this.LJIIIZ = C20152713mU.LJI().d;
        }
        String str = this.LJIIIIZZ;
        C20158713nS c20158713nSLIZ = config.LIZ(str == null ? "default" : str);
        this.LJFF = c20158713nSLIZ;
        C20157513nG c20157513nG = new C20157513nG(this, c20158713nSLIZ);
        this.LJI = c20157513nG;
        TransmitHandler transmitHandler = new TransmitHandler(this, looper) { // from class: X.13nE
            public final /* synthetic */ C20157413nF r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:131:0x0242  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r12) {
                /*
                    Method dump skipped, instructions count: 585
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC20157313nE.LJI(android.os.Message):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(looper);
                Intrinsics.checkNotNullParameter(looper, "looper");
                this.r = this;
            }
        };
        QmiHandler.setName2(transmitHandler, "PowerPeriodCollect_<init>");
        this.LIZLLL = (HandlerC20157313nE) transmitHandler;
        Intrinsics.checkNotNull(c20157513nG);
        c20157513nG.LIZ();
        if (Utils.isMainProcess(context, config.LIZJ)) {
            C20152713mU.LJI().LJIIIIZZ(new InterfaceC20037813Lp() { // from class: X.13nJ
                /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
                /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
                @Override // X.InterfaceC20037813Lp
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZJ(java.lang.String r3, java.lang.String r4) {
                    /*
                        r2 = this;
                        X.13nF r0 = r2.a
                        r0.LJIIIIZZ = r4
                        r0.LJIIIZ = r3
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "onSceneUpdate,scene:"
                        r1.append(r0)
                        X.13nF r0 = r2.a
                        java.lang.String r0 = r0.LJIIIIZZ
                        r1.append(r0)
                        java.lang.String r0 = ", currentActivity:"
                        r1.append(r0)
                        X.13nF r0 = r2.a
                        java.lang.String r0 = r0.LJIIIZ
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C1282400jMp.LIZ(r0)
                        X.13nF r0 = r2.a
                        X.13nQ r1 = r0.LJ
                        if (r1 == 0) goto L46
                        java.lang.String r0 = r0.LJIIIIZZ
                        if (r0 != 0) goto L35
                        java.lang.String r0 = "default"
                    L35:
                        X.13nS r1 = r1.LIZ(r0)
                        if (r1 == 0) goto L47
                        X.13nF r0 = r2.a
                        X.13nS r0 = r0.LJFF
                        boolean r0 = r1.equals(r0)
                        if (r0 == 0) goto L4d
                    L45:
                        return
                    L46:
                        r1 = 0
                    L47:
                        X.13nF r0 = r2.a
                        X.13nS r0 = r0.LJFF
                        if (r0 == 0) goto L45
                    L4d:
                        X.13nF r0 = r2.a
                        r0.LJFF = r1
                        X.13nE r1 = r0.LIZLLL
                        if (r1 == 0) goto L45
                        int r0 = r0.LIZ
                        r1.sendEmptyMessage(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20157813nJ.LIZJ(java.lang.String, java.lang.String):void");
                }
            });
        }
    }
}
