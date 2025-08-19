package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412770G0i {

    @SerializedName("audio_duration")
    public final int LIZ;

    @SerializedName("search_extra")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412770G0i)) {
            return false;
        }
        C412770G0i c412770G0i = (C412770G0i) obj;
        return this.LIZ == c412770G0i.LIZ && Intrinsics.areEqual(this.LIZIZ, c412770G0i.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsrExtraData(audioDuration=");
        sb.append(this.LIZ);
        sb.append(", searchExtra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C412770G0i() {
        this(0, null);
    }

    public C412770G0i(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
