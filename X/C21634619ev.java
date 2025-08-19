package X;

import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.experiment.MotionEventFilterV2AB;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.19ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21634619ev {
    public boolean LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;

    public final boolean LIZ(MotionEvent motionEvent) {
        int iIntValue;
        if (!this.LIZIZ || !this.LIZ) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 2) {
            int i = this.LJII + 1;
            this.LJII = i;
            if (this.LIZJ <= 0) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.LIZJ;
            Integer[] numArrLIZIZ = MotionEventFilterV2AB.LIZ().LIZIZ();
            if (numArrLIZIZ != null && numArrLIZIZ.length >= (this.LJI * 2) + 2 && i >= numArrLIZIZ[this.LJFF * 2].intValue()) {
                if (i >= numArrLIZIZ[this.LJI * 2].intValue()) {
                    int i2 = this.LJI;
                    this.LJFF = i2;
                    int i3 = this.LJ;
                    if (i2 < i3) {
                        i3 = i2 + 1;
                    }
                    this.LJI = i3;
                }
                iIntValue = numArrLIZIZ[(this.LJFF * 2) + 1].intValue();
            } else {
                iIntValue = 0;
            }
            if (j < iIntValue) {
                return true;
            }
            this.LIZJ = jCurrentTimeMillis;
            return false;
        }
        if (action == 0) {
            this.LJFF = 0;
            this.LJI = 0;
            this.LJII = 0;
            this.LIZJ = System.currentTimeMillis();
            return false;
        }
        this.LIZJ = 0L;
        return false;
    }

    public final void LIZIZ(FragmentActivity fragmentActivity, String page) {
        String strLIZLLL;
        if (this.LIZ) {
            return;
        }
        Integer[] numArrLIZIZ = MotionEventFilterV2AB.LIZ().LIZIZ();
        boolean z = false;
        if (numArrLIZIZ != null && numArrLIZIZ.length % 2 == 0 && numArrLIZIZ.length >= 2) {
            Intrinsics.checkNotNullParameter(page, "page");
            if (MotionEventFilterV2AB.LIZ().LIZJ() != 0 && (strLIZLLL = MotionEventFilterV2AB.LIZ().LIZLLL()) != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZLLL, (CharSequence) page, false, 2, (Object) null)) {
                z = true;
            }
            this.LIZ = z;
            if (!z) {
                return;
            }
            this.LIZLLL = MotionEventFilterV2AB.LIZ().LIZ();
            this.LJ = (numArrLIZIZ.length / 2) - 1;
            C2002107m4.Yk1(fragmentActivity, fragmentActivity, new InterfaceC2137908Ja() { // from class: X.19ew
                /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
                @Override // X.InterfaceC2137908Ja
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void Uj(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
                    /*
                        r7 = this;
                        X.19ev r3 = r7.a
                        r2 = 0
                        if (r8 != 0) goto L8
                        r3.LIZIZ = r2
                    L7:
                        return
                    L8:
                        r3.getClass()
                        boolean r6 = r8.isAd()
                        boolean r5 = r8.isLive()
                        X.19ex r0 = com.ss.android.ugc.aweme.experiment.MotionEventFilterV2AB.LIZ()
                        int r0 = r0.LIZJ()
                        r1 = 7
                        r0 = r0 & 7
                        r4 = 1
                        if (r0 == r1) goto L3e
                        X.19ex r0 = com.ss.android.ugc.aweme.experiment.MotionEventFilterV2AB.LIZ()
                        int r0 = r0.LIZJ()
                        r0 = r0 & 1
                        if (r0 != r4) goto L2f
                        if (r6 != 0) goto L3e
                    L2f:
                        X.19ex r0 = com.ss.android.ugc.aweme.experiment.MotionEventFilterV2AB.LIZ()
                        int r0 = r0.LIZJ()
                        r1 = 2
                        r0 = r0 & 2
                        if (r0 != r1) goto L57
                        if (r5 == 0) goto L57
                    L3e:
                        int r0 = r3.LIZLLL
                        int r0 = r0 + 1
                        r3.LIZLLL = r0
                        int r1 = r3.LIZLLL
                        X.19ex r0 = com.ss.android.ugc.aweme.experiment.MotionEventFilterV2AB.LIZ()
                        int r0 = r0.LIZ()
                        if (r1 <= r0) goto L57
                    L50:
                        r3.LIZIZ = r4
                        if (r4 == 0) goto L7
                        r3.LIZLLL = r2
                        return
                    L57:
                        r4 = 0
                        goto L50
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C21634719ew.Uj(com.ss.android.ugc.aweme.feed.model.Aweme):void");
                }
            });
            return;
        }
        this.LIZ = false;
    }
}
