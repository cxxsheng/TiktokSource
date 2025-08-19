package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211600hWd {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1211600hWd) {
            return CheckNpe.checkEqual(((C1211600hWd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuideInfo:%s,%s", LIZ());
    }

    public C1211600hWd(String sceneSource, String keyWord) {
        Intrinsics.checkNotNullParameter(sceneSource, "sceneSource");
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        this.LIZ = sceneSource;
        this.LIZIZ = keyWord;
    }
}
