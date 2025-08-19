package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406830mbW {
    public static final C1406830mbW LIZLLL = new C1406830mbW(0);
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1406830mbW() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1406830mbW) {
            return CheckNpe.checkEqual(((C1406830mbW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NowCameraRecordModel:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1406830mbW(int i) {
        this("", "", "");
    }

    public C1406830mbW(String recordAudioId, String recordAudioDir, String recordAudioPath) {
        Intrinsics.checkNotNullParameter(recordAudioId, "recordAudioId");
        Intrinsics.checkNotNullParameter(recordAudioDir, "recordAudioDir");
        Intrinsics.checkNotNullParameter(recordAudioPath, "recordAudioPath");
        this.LIZ = recordAudioId;
        this.LIZIZ = recordAudioDir;
        this.LIZJ = recordAudioPath;
    }
}
