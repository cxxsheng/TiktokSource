package X;

import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.UpdateLayoutType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PzK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C667070PzK {
    public final UpdateLayoutType LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C667070PzK)) {
            return false;
        }
        C667070PzK c667070PzK = (C667070PzK) obj;
        return this.LIZ == c667070PzK.LIZ && this.LIZIZ == c667070PzK.LIZIZ && this.LIZJ == c667070PzK.LIZJ;
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateLayoutConfigExtraObject:{uiLayout=");
        sb.append(this.LIZIZ);
        sb.append(", playMode=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C667070PzK(UpdateLayoutType type, int i, int i2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
