package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217821BkP {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2217821BkP) {
            return CheckNpe.checkEqual(((C2217821BkP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPreTranscodeData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2217821BkP(String transcodeData, String videoPlayUrl, long j, long j2, boolean z, String type) {
        Intrinsics.checkNotNullParameter(transcodeData, "transcodeData");
        Intrinsics.checkNotNullParameter(videoPlayUrl, "videoPlayUrl");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = transcodeData;
        this.LIZIZ = videoPlayUrl;
        this.LIZJ = type;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = z;
    }
}
