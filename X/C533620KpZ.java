package X;

import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533620KpZ {
    public final boolean LIZ;
    public final Music LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C533620KpZ) {
            return CheckNpe.checkEqual(((C533620KpZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectMusicEvent:%s,%s", LIZ());
    }

    public C533620KpZ(Music music, boolean z) {
        Intrinsics.checkNotNullParameter(music, "music");
        this.LIZ = z;
        this.LIZIZ = music;
    }
}
