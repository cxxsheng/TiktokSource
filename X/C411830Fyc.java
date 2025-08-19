package X;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fyc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411830Fyc {
    public final AVMusic LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C411830Fyc) {
            return CheckNpe.checkEqual(((C411830Fyc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecMusicLoadSuccessResult:%s,%s", LIZ());
    }

    public C411830Fyc(AVMusic music, boolean z) {
        Intrinsics.checkNotNullParameter(music, "music");
        this.LIZ = music;
        this.LIZIZ = z;
    }
}
