package X;

import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.model.WTOTaskProxy;
import com.bytedance.android.live.initialize.scheduler.WTOSchedulerNotify;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Xy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20324714Xy {
    public final WTOSchedulerNotify LIZ;
    public C14Y3 LIZIZ;
    public final C20324814Xz LIZJ;
    public final C14Y0 LIZLLL;

    public final void LIZ() {
        WTOSchedulerNotify wTOSchedulerNotify = this.LIZ;
        C20324814Xz listener = this.LIZJ;
        wTOSchedulerNotify.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) wTOSchedulerNotify.LIZ.getValue()).remove(listener);
        WTOSchedulerNotify wTOSchedulerNotify2 = this.LIZ;
        C14Y0 listener2 = this.LIZLLL;
        wTOSchedulerNotify2.getClass();
        Intrinsics.checkNotNullParameter(listener2, "listener");
        ((CopyOnWriteArrayList) wTOSchedulerNotify2.LIZIZ.getValue()).remove(listener2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.14Y0, X.14Y7] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.14Xz, X.14Y6] */
    public C20324714Xy(WTOSchedulerNotify notify, C14Y3 c14y3) {
        Intrinsics.checkNotNullParameter(notify, "notify");
        this.LIZ = notify;
        this.LIZIZ = c14y3;
        ?? r1 = new C14Y6() { // from class: X.14Xz
            @Override // X.C14Y6
            public final void LIZ(WTOTaskProxy taskProxy) {
                Intrinsics.checkNotNullParameter(taskProxy, "taskProxy");
            }

            @Override // X.C14Y6
            public final void LIZIZ(WTOTaskProxy taskProxy) {
                Intrinsics.checkNotNullParameter(taskProxy, "taskProxy");
                C14Y4 c14y4 = new C14Y4();
                String str = taskProxy.LIZ.taskExecutePeriod().LIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c14y4.LIZLLL = str;
                String strTaskBusinessInfo = taskProxy.LIZ.taskBusinessInfo();
                Intrinsics.checkNotNullParameter(strTaskBusinessInfo, "<set-?>");
                c14y4.LIZ = strTaskBusinessInfo;
                c14y4.LJ = taskProxy.LJIIIIZZ;
                C14Y3 c14y32 = this.LIZ.LIZIZ;
                if (c14y32 != null) {
                    c14y32.LJFF(c14y4);
                }
            }

            @Override // X.C14Y6
            public final void LIZJ(WTOTaskProxy taskProxy) {
                Intrinsics.checkNotNullParameter(taskProxy, "taskProxy");
                C14Y4 c14y4 = new C14Y4();
                String str = taskProxy.LIZ.taskExecutePeriod().LIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c14y4.LIZLLL = str;
                String strTaskBusinessInfo = taskProxy.LIZ.taskBusinessInfo();
                Intrinsics.checkNotNullParameter(strTaskBusinessInfo, "<set-?>");
                c14y4.LIZ = strTaskBusinessInfo;
                c14y4.LIZJ = taskProxy.LJIIJ;
                C14Y3 c14y32 = this.LIZ.LIZIZ;
                if (c14y32 != null) {
                    c14y32.LIZIZ(c14y4);
                }
            }
        };
        this.LIZJ = r1;
        ?? r0 = new C14Y7() { // from class: X.14Y0
            @Override // X.C14Y7
            public final void LIZIZ(WTOExecutePeriod wTOExecutePeriod) {
                String str;
                C14Y3 c14y32;
                if (wTOExecutePeriod != null && (str = wTOExecutePeriod.LIZ) != null && (c14y32 = this.LIZ.LIZIZ) != null) {
                    c14y32.LIZ(new C14YB(str));
                }
            }

            @Override // X.C14Y7
            public final void LIZ(WTOExecutePeriod wTOExecutePeriod) {
                C14Y3 c14y32;
                C14Y3 c14y33;
                if (wTOExecutePeriod != null && (c14y33 = this.LIZ.LIZIZ) != null) {
                    C14YB c14yb = new C14YB(wTOExecutePeriod.LIZ);
                    c14yb.LIZJ = wTOExecutePeriod.LIZIZ;
                    c14y33.LIZLLL(c14yb);
                }
                if (Intrinsics.areEqual(wTOExecutePeriod, WTOExecutePeriod.LAUNCH.INSTANCE) && (c14y32 = this.LIZ.LIZIZ) != null) {
                    c14y32.LJ();
                }
            }
        };
        this.LIZLLL = r0;
        notify.LIZIZ(r1);
        notify.LIZ(r0);
    }
}
