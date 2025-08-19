package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Te3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755800Te3 implements InterfaceC755910TeE {
    public final CreationData LIZ;
    public final String LIZIZ;
    public final Bundle LIZJ;
    public final long LIZLLL;
    public final InfiniPackData LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C755800Te3) {
            return CheckNpe.checkEqual(((C755800Te3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniShareMsgParam:%s,%s,%s,%s,%s", LIZ());
    }

    @Override // X.InterfaceC755910TeE
    public final long getStartTime() {
        return this.LIZLLL;
    }

    public C755800Te3(CreationData data, String compileKey, Bundle extraData, long j, InfiniPackData packData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(compileKey, "compileKey");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Intrinsics.checkNotNullParameter(packData, "packData");
        this.LIZ = data;
        this.LIZIZ = compileKey;
        this.LIZJ = extraData;
        this.LIZLLL = j;
        this.LJ = packData;
    }
}
