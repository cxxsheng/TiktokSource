package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.route_preload.task.PreloadTaskStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2276421Dwj<D> {
    public final InterfaceC1255020ief LIZ;
    public PreloadTaskStatus LIZIZ;
    public D LIZJ;
    public final C2276381Dwf<InterfaceC2276461Dwn<D>> LIZLLL;
    public final C2276381Dwf<InterfaceC2276441Dwl<D>> LJ;

    public abstract D LIZLLL();

    public final void LIZIZ() {
        LJ(PreloadTaskStatus.EXECUTING);
        try {
            LIZJ(LIZLLL(), PreloadTaskStatus.SUCCEED);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou3.ta.bas247", "exe", "java/lang/Throwable", ProfileManager.VERSION);
            PreloadTaskStatus resultStatus = PreloadTaskStatus.FAILED;
            synchronized (this) {
                this.LIZJ = null;
                LJ(resultStatus);
                Intrinsics.checkNotNullParameter(resultStatus, "resultStatus");
            }
        }
    }

    public AbstractC2276421Dwj(InterfaceC1255020ief preloadContext) {
        Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
        this.LIZ = preloadContext;
        this.LIZIZ = PreloadTaskStatus.NEW;
        this.LIZLLL = new C2276381Dwf<>();
        this.LJ = new C2276381Dwf<>();
    }

    public final void LIZ(InterfaceC2276441Dwl preloadTaskFinishListener) {
        Intrinsics.checkNotNullParameter(preloadTaskFinishListener, "preloadTaskFinishListener");
        synchronized (this) {
            PreloadTaskStatus preloadTaskStatus = this.LIZIZ;
            if ((preloadTaskStatus == PreloadTaskStatus.SUCCEED || preloadTaskStatus == PreloadTaskStatus.FAILED) && !preloadTaskFinishListener.LIZIZ(this, this.LIZJ)) {
                return;
            }
            this.LJ.LIZ(preloadTaskFinishListener);
        }
    }

    public final void LJ(final PreloadTaskStatus preloadTaskStatus) {
        synchronized (this) {
            final PreloadTaskStatus preloadTaskStatus2 = this.LIZIZ;
            if (preloadTaskStatus2 != preloadTaskStatus) {
                this.LIZIZ = preloadTaskStatus;
                this.LIZLLL.LIZIZ(new InterfaceC2276391Dwg<InterfaceC2276461Dwn<Object>>(this, preloadTaskStatus2, preloadTaskStatus) { // from class: X.1Dwk
                    @Override // X.InterfaceC2276391Dwg
                    public final void LIZ(InterfaceC2276401Dwh interfaceC2276401Dwh) {
                        InterfaceC2276461Dwn callback = (InterfaceC2276461Dwn) interfaceC2276401Dwh;
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        callback.LIZ();
                    }
                });
                PreloadTaskStatus preloadTaskStatus3 = this.LIZIZ;
                if (preloadTaskStatus3 == PreloadTaskStatus.SUCCEED || preloadTaskStatus3 == PreloadTaskStatus.FAILED) {
                    this.LJ.LIZIZ(new InterfaceC2276391Dwg<InterfaceC2276441Dwl<Object>>(this) { // from class: X.1Dwi
                        public final /* synthetic */ AbstractC2276421Dwj<Object> LIZ;

                        {
                            this.LIZ = this;
                        }

                        @Override // X.InterfaceC2276391Dwg
                        public final void LIZ(InterfaceC2276401Dwh interfaceC2276401Dwh) {
                            InterfaceC2276441Dwl callback = (InterfaceC2276441Dwl) interfaceC2276401Dwh;
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            AbstractC2276421Dwj<Object> abstractC2276421Dwj = this.LIZ;
                            if (!callback.LIZIZ(abstractC2276421Dwj, abstractC2276421Dwj.LIZJ)) {
                                C2276381Dwf<InterfaceC2276441Dwl<Object>> c2276381Dwf = this.LIZ.LJ;
                                c2276381Dwf.getClass();
                                synchronized (c2276381Dwf) {
                                    c2276381Dwf.LIZ.remove(callback);
                                }
                            }
                        }
                    });
                }
            }
        }
    }

    public final void LIZJ(D d, PreloadTaskStatus resultStatus) {
        synchronized (this) {
            this.LIZJ = d;
            LJ(resultStatus);
        }
        Intrinsics.checkNotNullParameter(resultStatus, "resultStatus");
    }
}
