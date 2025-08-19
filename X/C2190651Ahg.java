package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ahg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190651Ahg {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public final NetMediaType LJFF;

    public final int hashCode() {
        return this.LIZJ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2190651Ahg)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZJ, ((C2190651Ahg) obj).LIZJ);
    }

    public C2190651Ahg(String title, String secondTitle, String originalId, NetMediaType mediaType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(secondTitle, "secondTitle");
        Intrinsics.checkNotNullParameter(originalId, "originalId");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.LIZ = title;
        this.LIZIZ = secondTitle;
        this.LIZJ = originalId;
        this.LIZLLL = false;
        this.LJ = -1;
        this.LJFF = mediaType;
    }
}
