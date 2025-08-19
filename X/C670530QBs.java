package X;

import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670530QBs {
    public final Sticker LIZ;
    public final String LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C670530QBs) {
            return CheckNpe.checkEqual(((C670530QBs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LinkerBeautyStoreHelper$BeautyConfig:%s,%s,%s", LIZ());
    }

    public C670530QBs(Sticker sticker, String tag, float f) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = sticker;
        this.LIZIZ = tag;
        this.LIZJ = f;
    }
}
