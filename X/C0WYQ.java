package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WYQ extends AbstractC829250WYe {

    @SerializedName("left_icon")
    public final C0WYP LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0WYQ) && Intrinsics.areEqual(this.LJ, ((C0WYQ) obj).LJ);
    }

    public final int hashCode() {
        C0WYP c0wyp = this.LJ;
        if (c0wyp == null) {
            return 0;
        }
        return c0wyp.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadFixPosCellData(icon=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0WYP LJ() {
        return this.LJ;
    }

    public C0WYQ() {
        this(null);
    }

    public C0WYQ(C0WYP c0wyp) {
        super(null, true, null, null);
        this.LJ = c0wyp;
    }
}
