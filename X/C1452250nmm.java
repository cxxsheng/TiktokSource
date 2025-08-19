package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.Command;
import com.bytedance.android.live.broadcast.bgbroadcast.game.LoggerState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nmm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452250nmm extends C1452490nnA {
    public C0UPM a;
    public C0UPM b;
    public C1450930nke c;

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LIZIZ(Command cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void onHidden() {
        C0UPM c0upm = this.a;
        C0UPM c0upm2 = null;
        if (c0upm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snapped");
            c0upm = null;
        }
        c0upm.LIZ();
        C0UPM c0upm3 = this.b;
        if (c0upm3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floating");
        } else {
            c0upm2 = c0upm3;
        }
        c0upm2.LIZ();
        LJIIZILJ();
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void onInit() {
        this.a = new C0UPM();
        this.b = new C0UPM();
        this.c = new C1450930nke();
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LIZ() {
        C0UPM c0upm = this.a;
        C0UPM c0upm2 = null;
        if (c0upm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snapped");
            c0upm = null;
        }
        c0upm.LIZ();
        C0UPM c0upm3 = this.b;
        if (c0upm3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floating");
        } else {
            c0upm2 = c0upm3;
        }
        LoggerState loggerState = c0upm2.LIZ;
        LoggerState loggerState2 = LoggerState.STARTED;
        if (loggerState != loggerState2) {
            c0upm2.LIZ = loggerState2;
            c0upm2.LIZJ = System.currentTimeMillis();
        }
        LJIIZILJ();
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LJIILLIIL() {
        C0UPM c0upm = this.a;
        C0UPM c0upm2 = null;
        if (c0upm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snapped");
            c0upm = null;
        }
        LoggerState loggerState = c0upm.LIZ;
        LoggerState loggerState2 = LoggerState.STARTED;
        if (loggerState != loggerState2) {
            c0upm.LIZ = loggerState2;
            c0upm.LIZJ = System.currentTimeMillis();
        }
        C0UPM c0upm3 = this.b;
        if (c0upm3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floating");
        } else {
            c0upm2 = c0upm3;
        }
        c0upm2.LIZ();
        LJIIZILJ();
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void onDestroyed() {
        LJIIZILJ();
        C0UPM c0upm = this.a;
        C0UPM c0upm2 = null;
        if (c0upm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("snapped");
            c0upm = null;
        }
        c0upm.getClass();
        LoggerState loggerState = LoggerState.RESET;
        c0upm.LIZ = loggerState;
        c0upm.LIZIZ = 0L;
        c0upm.LIZJ = 0L;
        C0UPM c0upm3 = this.b;
        if (c0upm3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("floating");
        } else {
            c0upm2 = c0upm3;
        }
        c0upm2.getClass();
        c0upm2.LIZ = loggerState;
        c0upm2.LIZIZ = 0L;
        c0upm2.LIZJ = 0L;
    }

    public final void LJIIZILJ() {
        C1450930nke c1450930nke = this.c;
        if (c1450930nke != null) {
            C0UPM c0upm = this.a;
            C0UPM c0upm2 = null;
            if (c0upm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snapped");
                c0upm = null;
            }
            c1450930nke.LIZIZ = c0upm.LIZIZ;
            C0UPM c0upm3 = this.b;
            if (c0upm3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("floating");
            } else {
                c0upm2 = c0upm3;
            }
            long j = c0upm2.LIZIZ;
            c1450930nke.LIZLLL = j;
            long j2 = c1450930nke.LIZIZ;
            long j3 = j + j2;
            c1450930nke.LIZ = j3;
            if (j3 > 0) {
                c1450930nke.LIZJ = LJIJ(j2 / j3);
                c1450930nke.LJ = LJIJ(c1450930nke.LIZLLL / c1450930nke.LIZ);
            }
        }
    }

    public static float LJIJ(float f) {
        DecimalFormat decimalFormat = new DecimalFormat("#.##");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        try {
            String str = decimalFormat.format(Float.valueOf(f));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.gam140", "rou2num", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return -1.0f;
        }
    }
}
