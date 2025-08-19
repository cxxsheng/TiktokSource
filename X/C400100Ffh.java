package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ffh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400100Ffh {

    @SerializedName("audio_mix_type")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C400100Ffh) && Intrinsics.areEqual(this.LIZ, ((C400100Ffh) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClientMixInfo(audioMixType=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C400100Ffh() {
        this(null);
    }

    public C400100Ffh(Long l) {
        this.LIZ = l;
    }
}
