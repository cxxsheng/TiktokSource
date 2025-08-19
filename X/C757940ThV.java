package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ThV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757940ThV {
    public final C545340LKf LIZ;
    public final C545480LKt LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C757940ThV) {
            return CheckNpe.checkEqual(((C757940ThV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReopenRecordNavigatorByDataProvider$MusicAndStickerData:%s,%s", LIZ());
    }

    public C757940ThV(C545340LKf music, C545480LKt effect) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = music;
        this.LIZIZ = effect;
    }
}
