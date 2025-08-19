package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SzQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C743570SzQ {
    public final String LIZ;
    public final Function1<String, Boolean> LIZIZ;
    public final Function1<String, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C743570SzQ) {
            return CheckNpe.checkEqual(((C743570SzQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordFlashMobStickerApi$EffectBindFlashMobStickerRequest:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C743570SzQ(String effectId, Function1<? super String, Boolean> onSuccess, Function1<? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.LIZ = effectId;
        this.LIZIZ = onSuccess;
        this.LIZJ = onFail;
    }
}
