package X;

import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StageEventType;

/* renamed from: X.19kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21667419kD {
    public static int LIZ(C20469114wQ c20469114wQ, AbstractC21665319js abstractC21665319js) {
        boolean zLJI;
        if (!c20469114wQ.LJIIIIZZ()) {
            return 0;
        }
        if (abstractC21665319js instanceof C21665819jx) {
            zLJI = c20469114wQ.LJI(((C21665819jx) abstractC21665319js).z);
        } else if (abstractC21665319js instanceof C21665519ju) {
            zLJI = c20469114wQ.LJI(((C21665519ju) abstractC21665319js).z);
        } else if (abstractC21665319js instanceof C21666119k0) {
            zLJI = c20469114wQ.LJI(((C21666119k0) abstractC21665319js).y);
        } else if (abstractC21665319js instanceof C21665919jy) {
            zLJI = c20469114wQ.LJI("launch");
        } else {
            if (!(abstractC21665319js instanceof C21666519k4)) {
                return 0;
            }
            zLJI = c20469114wQ.LJI("terminate");
        }
        if (!zLJI) {
            return 0;
        }
        if (c20469114wQ.a.LJIILIIL) {
            return 3;
        }
        return 1;
    }

    public static void LIZJ(C20469114wQ c20469114wQ, EventStage eventStage, C20468714wM c20468714wM) {
        if (!c20469114wQ.LJIIIIZZ()) {
            return;
        }
        c20469114wQ.LJIIZILJ(c20468714wM.LJ, c20468714wM.LJFF, eventStage, c20468714wM.LIZ, c20468714wM.LIZIZ, c20468714wM.LIZJ, c20468714wM.LIZLLL);
    }

    public static void LIZIZ(C20469114wQ c20469114wQ, EventStage eventStage, AbstractC21665319js abstractC21665319js) {
        if (!c20469114wQ.LJIIIIZZ()) {
            return;
        }
        if (abstractC21665319js instanceof C21665819jx) {
            c20469114wQ.LJIILLIIL(eventStage, ((C21665819jx) abstractC21665319js).y, String.valueOf(abstractC21665319js.r), abstractC21665319js.b, StageEventType.V1_EVENT);
            return;
        }
        if (abstractC21665319js instanceof C21665519ju) {
            c20469114wQ.LJIILLIIL(eventStage, ((C21665519ju) abstractC21665319js).z, String.valueOf(abstractC21665319js.r), abstractC21665319js.b, StageEventType.V3_EVENT);
            return;
        }
        if (abstractC21665319js instanceof C21666119k0) {
            c20469114wQ.LJIILLIIL(eventStage, ((C21666119k0) abstractC21665319js).y, String.valueOf(abstractC21665319js.r), abstractC21665319js.b, StageEventType.LOG_DATA);
        } else if (abstractC21665319js instanceof C21665919jy) {
            c20469114wQ.LJIILLIIL(eventStage, "launch", String.valueOf(abstractC21665319js.r), abstractC21665319js.b, StageEventType.LAUNCH);
        } else {
            if (!(abstractC21665319js instanceof C21666519k4)) {
                return;
            }
            c20469114wQ.LJIILLIIL(eventStage, "terminate", String.valueOf(abstractC21665319js.r), abstractC21665319js.b, StageEventType.TERMINATE);
        }
    }
}
