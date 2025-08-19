package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eO6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090990eO6 {
    public final NewFaceSticker LIZ;
    public final MaterialStruct LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1090990eO6)) {
            return false;
        }
        C1090990eO6 c1090990eO6 = (C1090990eO6) obj;
        return Intrinsics.areEqual(this.LIZ, c1090990eO6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1090990eO6.LIZIZ);
    }

    public final int hashCode() {
        NewFaceSticker newFaceSticker = this.LIZ;
        int iHashCode = (newFaceSticker == null ? 0 : newFaceSticker.hashCode()) * 31;
        MaterialStruct materialStruct = this.LIZIZ;
        return iHashCode + (materialStruct != null ? materialStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateEffectConfig(newFaceSticker=");
        sb.append(this.LIZ);
        sb.append(", materialStruct=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1090990eO6(NewFaceSticker newFaceSticker, MaterialStruct materialStruct) {
        this.LIZ = newFaceSticker;
        this.LIZIZ = materialStruct;
    }
}
