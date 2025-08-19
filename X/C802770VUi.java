package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802770VUi extends C0V0Q {

    @SerializedName("notice")
    public C802760VUh LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C802770VUi) && Intrinsics.areEqual(this.LIZLLL, ((C802770VUi) obj).LIZLLL);
    }

    public final int hashCode() {
        C802760VUh c802760VUh = this.LIZLLL;
        if (c802760VUh == null) {
            return 0;
        }
        return c802760VUh.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockResponseBean(notice=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C802760VUh LIZJ() {
        return this.LIZLLL;
    }

    public C802770VUi() {
        this(null);
    }

    public C802770VUi(C802760VUh c802760VUh) {
        super(0, "");
        this.LIZLLL = c802760VUh;
    }
}
