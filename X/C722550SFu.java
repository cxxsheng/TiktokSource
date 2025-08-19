package X;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722550SFu {
    public final AVMusic LIZ;
    public final boolean LIZIZ;
    public final AbstractC722690SGi LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C722550SFu) {
            return CheckNpe.checkEqual(((C722550SFu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniMusicPreloadApi$MusicLoadSuccessResult:%s,%s,%s", LIZ());
    }

    public C722550SFu(AVMusic music, boolean z, AbstractC722690SGi scenario) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        this.LIZ = music;
        this.LIZIZ = z;
        this.LIZJ = scenario;
    }
}
