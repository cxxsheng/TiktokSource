package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650080PVb {
    public final String LIZ;
    public Long LIZIZ;

    public C650080PVb(String currentUid) {
        Intrinsics.checkNotNullParameter(currentUid, "currentUid");
        this.LIZ = currentUid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C909610ZfY transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        C0PVZ c0pvz = (C0PVZ) transition.LIZJ;
        if (!(c0pvz instanceof C0PW9)) {
            return;
        }
        if (c0pvz instanceof C0PWE) {
            C0PVZ c0pvz2 = (C0PVZ) transition.LIZ;
            if ((transition.LIZIZ instanceof C0PVK) && (c0pvz2 instanceof C0PWE)) {
                C0PRG.LJJJJJ(C0PRG.LIZIZ, ((C0PW9) c0pvz2).LIZIZ, "sing_cut");
            }
            C0PRG.LJJJJJ(C0PRG.LIZIZ, ((C0PW9) c0pvz).LIZIZ, "prepare");
            return;
        }
        if (!(c0pvz instanceof C0PWA)) {
            return;
        }
        C0PRG.LJJJJJ(C0PRG.LIZIZ, ((C0PW9) c0pvz).LIZIZ, "start_sing");
    }
}
