package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648510PPa {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C648510PPa) {
            return CheckNpe.checkEqual(((C648510PPa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvMidiDownLoadHelper$KtvMidiDownloadInfo:%s,%s,%s", LIZ());
    }

    public C648510PPa(long j, String url, String midiSavePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(midiSavePath, "midiSavePath");
        this.LIZ = j;
        this.LIZIZ = url;
        this.LIZJ = midiSavePath;
    }
}
