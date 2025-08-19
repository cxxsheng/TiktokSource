package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1368405Hb {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1368405Hb) {
            return CheckNpe.checkEqual(((C1368405Hb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniMoreSettingAction:%s,%s,%s,%s", LIZ());
    }

    public C1368405Hb(Function0<Unit> saveLocal, Function0<Unit> share, Function0<Unit> setting, Function0<Unit> mobMoreSettingShow) {
        Intrinsics.checkNotNullParameter(saveLocal, "saveLocal");
        Intrinsics.checkNotNullParameter(share, "share");
        Intrinsics.checkNotNullParameter(setting, "setting");
        Intrinsics.checkNotNullParameter(mobMoreSettingShow, "mobMoreSettingShow");
        this.LIZ = saveLocal;
        this.LIZIZ = share;
        this.LIZJ = setting;
        this.LIZLLL = mobMoreSettingShow;
    }
}
