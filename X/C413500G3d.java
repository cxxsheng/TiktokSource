package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413500G3d {
    public final EffectChannelResponse LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfoStickerData:%s", this.LIZ);
    }

    public C413500G3d(EffectChannelResponse list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C413500G3d)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C413500G3d) obj).LIZ}, new Object[]{this.LIZ});
    }
}
