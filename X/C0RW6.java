package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RW6, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RW6 {
    public final GenericEffectPanelModel LIZ;
    public final GenericEffectPanelModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RW6)) {
            return false;
        }
        C0RW6 c0rw6 = (C0RW6) obj;
        return Intrinsics.areEqual(this.LIZ, c0rw6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0rw6.LIZIZ);
    }

    public final int hashCode() {
        GenericEffectPanelModel genericEffectPanelModel = this.LIZ;
        int iHashCode = (genericEffectPanelModel == null ? 0 : genericEffectPanelModel.hashCode()) * 31;
        GenericEffectPanelModel genericEffectPanelModel2 = this.LIZIZ;
        return iHashCode + (genericEffectPanelModel2 != null ? genericEffectPanelModel2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericEffectChangeEvent(from=");
        sb.append(this.LIZ);
        sb.append(", to=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0RW6() {
        this(null, null);
    }

    public C0RW6(GenericEffectPanelModel genericEffectPanelModel, GenericEffectPanelModel genericEffectPanelModel2) {
        this.LIZ = genericEffectPanelModel;
        this.LIZIZ = genericEffectPanelModel2;
    }
}
