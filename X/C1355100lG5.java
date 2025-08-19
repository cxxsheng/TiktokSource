package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lG5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355100lG5 {
    public boolean LIZ;
    public final Effect LIZIZ;

    public C1355100lG5() {
        this(3, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355100lG5)) {
            return false;
        }
        C1355100lG5 c1355100lG5 = (C1355100lG5) obj;
        return this.LIZ == c1355100lG5.LIZ && Intrinsics.areEqual(this.LIZIZ, c1355100lG5.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Effect effect = this.LIZIZ;
        return i + (effect == null ? 0 : effect.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubtitleTemplateData(isSelected=");
        sb.append(this.LIZ);
        sb.append(", effect=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1355100lG5(int i, boolean z) {
        this((Effect) null, (i & 1) != 0 ? false : z);
    }

    public C1355100lG5(Effect effect, boolean z) {
        this.LIZ = z;
        this.LIZIZ = effect;
    }
}
