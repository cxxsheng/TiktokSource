package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388670F5q {
    public final String LIZ;
    public final String LIZIZ;
    public final AnonymousClass0974<Boolean> LIZJ;
    public final AnonymousClass0974<Boolean> LIZLLL;
    public final Function0<Unit> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C388670F5q) {
            return CheckNpe.checkEqual(((C388670F5q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChannelData:%s,%s,%s,%s,%s", LIZ());
    }

    public C388670F5q(String iconUrl, String desc, ParcelableSnapshotMutableState selectedState, ParcelableSnapshotMutableState enabledState, Function0 onClick) {
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(selectedState, "selectedState");
        Intrinsics.checkNotNullParameter(enabledState, "enabledState");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.LIZ = iconUrl;
        this.LIZIZ = desc;
        this.LIZJ = selectedState;
        this.LIZLLL = enabledState;
        this.LJ = onClick;
    }
}
