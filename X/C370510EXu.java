package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370510EXu {

    @SerializedName("digg_set_type")
    public final int LIZ;

    @SerializedName("music_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C370510EXu)) {
            return false;
        }
        C370510EXu c370510EXu = (C370510EXu) obj;
        return this.LIZ == c370510EXu.LIZ && Intrinsics.areEqual(this.LIZIZ, c370510EXu.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetRingToneRequest(setType=");
        sb.append(this.LIZ);
        sb.append(", musicId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C370510EXu() {
        this(-1, null);
    }

    public C370510EXu(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
