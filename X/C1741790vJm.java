package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741790vJm {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public String LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1741790vJm) {
            return CheckNpe.checkEqual(((C1741790vJm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BatchAddEmojiItem:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1741790vJm(String localPath, String uri, String url, String md5, int i, int i2, String emojiType, int i3) {
        i = (i3 & 16) != 0 ? 0 : i;
        i2 = (i3 & 32) != 0 ? 0 : i2;
        emojiType = (i3 & 64) != 0 ? "" : emojiType;
        String emojiSource = (i3 & 128) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(emojiType, "emojiType");
        Intrinsics.checkNotNullParameter(emojiSource, "emojiSource");
        this.LIZ = localPath;
        this.LIZIZ = uri;
        this.LIZJ = url;
        this.LIZLLL = md5;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = emojiType;
        this.LJII = emojiSource;
    }
}
