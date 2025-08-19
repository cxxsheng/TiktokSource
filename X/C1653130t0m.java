package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653130t0m {
    public boolean LIZ;
    public String LIZIZ;
    public final SimPlayOption LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1653130t0m() {
        boolean z = false;
        this(z, z, 15);
    }

    public C1653130t0m(boolean z, String str, SimPlayOption simPlayOption) {
        Intrinsics.checkNotNullParameter(simPlayOption, "simPlayOption");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = simPlayOption;
    }

    public /* synthetic */ C1653130t0m(boolean z, boolean z2, int i) {
        SimPlayOption simPlayOption;
        z = (i & 1) != 0 ? PlayerSettingCenter.INSTANCE.getOpenSrForAllScene() : z;
        if ((i & 8) != 0) {
            simPlayOption = new SimPlayOption("PreparePlayConfig-DEF");
        } else {
            simPlayOption = null;
        }
        this(z, (String) null, simPlayOption);
    }
}
