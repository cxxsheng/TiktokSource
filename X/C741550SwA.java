package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741550SwA {
    public Integer LIZ = 0;
    public C1AQG LIZIZ;
    public C0GDR LIZJ;

    public final C1FMM LIZ() {
        int iIntValue;
        Integer num = this.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 3;
        }
        C1AQG c1aqg = this.LIZIZ;
        if (c1aqg == null) {
            c1aqg = new C1AQG() { // from class: X.0SwB
                @Override // X.C1AQG
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.C1AQG
                public final Effect LIZIZ(Queue<Effect> queue) {
                    Intrinsics.checkNotNullParameter(queue, "queue");
                    return null;
                }

                @Override // X.C1AQG
                public final void LIZJ() {
                }
            };
        }
        return new C1FMM(iIntValue, c1aqg, this.LIZJ);
    }
}
