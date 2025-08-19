package X;

import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutDesktopWidgetPeriodTimeAB;
import kotlin.Lazy;

/* renamed from: X.0EuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383590EuA extends AbstractC383540Eu5<Integer> {
    public static final C383590EuA LIZLLL = new C383590EuA();

    @Override // X.C0FG1
    public final String LIZJ() {
        return "period_time";
    }

    @Override // X.C0FG1
    public final Class<Integer> LIZLLL() {
        return Integer.TYPE;
    }

    @Override // X.C0FG1
    public final Object LIZ() {
        Lazy lazy = HangoutDesktopWidgetPeriodTimeAB.LIZ;
        return 360;
    }

    @Override // X.C0FG1
    public final Object LIZIZ() {
        return Integer.valueOf(((Number) HangoutDesktopWidgetPeriodTimeAB.LIZ.getValue()).intValue());
    }
}
