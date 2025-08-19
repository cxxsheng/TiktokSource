package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757990Tha {
    public final C545340LKf LIZ;
    public final Effect LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C757990Tha) {
            return CheckNpe.checkEqual(((C757990Tha) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraftReShootBarView$MusicAndSticker:%s,%s", LIZ());
    }

    public C757990Tha(C545340LKf music, Effect effect) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = music;
        this.LIZIZ = effect;
    }
}
