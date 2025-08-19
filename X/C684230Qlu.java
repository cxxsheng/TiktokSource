package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qlu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684230Qlu {
    public final Function0<Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanDarkFlashLightActions:%s", this.LIZ);
    }

    public C684230Qlu(Function0<Unit> onLightClick) {
        Intrinsics.checkNotNullParameter(onLightClick, "onLightClick");
        this.LIZ = onLightClick;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C684230Qlu)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C684230Qlu) obj).LIZ}, new Object[]{this.LIZ});
    }
}
