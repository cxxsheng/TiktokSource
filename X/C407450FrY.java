package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FrY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407450FrY {

    @SerializedName("option")
    public final int LIZ;

    @SerializedName("list")
    public final ArrayList<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407450FrY)) {
            return false;
        }
        C407450FrY c407450FrY = (C407450FrY) obj;
        return this.LIZ == c407450FrY.LIZ && Intrinsics.areEqual(this.LIZIZ, c407450FrY.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        ArrayList<String> arrayList = this.LIZIZ;
        return i + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Options(option=");
        sb.append(this.LIZ);
        sb.append(", list=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<String> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C407450FrY() {
        this(0, new ArrayList());
    }

    public C407450FrY(int i, ArrayList<String> arrayList) {
        this.LIZ = i;
        this.LIZIZ = arrayList;
    }
}
