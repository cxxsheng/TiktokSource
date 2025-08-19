package X;

import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutDesktopWidgetPeriodIntervalAB;
import kotlin.Lazy;

/* renamed from: X.0Eu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383580Eu9 extends AbstractC383540Eu5<Integer> {
    public static final C383580Eu9 LIZLLL = new C383580Eu9();

    @Override // X.C0FG1
    public final String LIZJ() {
        return "period_interval";
    }

    @Override // X.C0FG1
    public final Class<Integer> LIZLLL() {
        return Integer.TYPE;
    }

    @Override // X.C0FG1
    public final Object LIZ() {
        Lazy lazy = HangoutDesktopWidgetPeriodIntervalAB.LIZ;
        return 30;
    }

    @Override // X.C0FG1
    public final Object LIZIZ() {
        return Integer.valueOf(((Number) HangoutDesktopWidgetPeriodIntervalAB.LIZ.getValue()).intValue());
    }
}
