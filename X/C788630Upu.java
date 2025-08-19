package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.EXGaugeLevel;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Upu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788630Upu {
    public long LIZ;
    public int LIZIZ;
    public EXGaugeLevel LIZJ = EXGaugeLevel.INNATE;

    public final void LIZ(int i, boolean z) {
        float f;
        EXGaugeLevel eXGaugeLevel;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZ == 0) {
            f = 1.0f;
        } else {
            f = (jCurrentTimeMillis - r0) / 1000.0f;
        }
        if (RangesKt___RangesKt.coerceAtLeast((int) ((i - this.LIZIZ) / f), 1) < 4) {
            eXGaugeLevel = EXGaugeLevel.INNATE;
        } else if (z) {
            eXGaugeLevel = EXGaugeLevel.OVERHEATED;
        } else {
            eXGaugeLevel = EXGaugeLevel.HEATED;
        }
        this.LIZJ = eXGaugeLevel;
        this.LIZ = jCurrentTimeMillis;
        this.LIZIZ = i;
    }
}
