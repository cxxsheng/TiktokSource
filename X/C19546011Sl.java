package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19546011Sl {

    @SerializedName("unified_game_id")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19546011Sl) && Intrinsics.areEqual(this.LIZ, ((C19546011Sl) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailDataChannelConfigStruct(gameId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C19546011Sl() {
        this(null);
    }

    public final void LIZIZ(String str) {
        this.LIZ = str;
    }

    public C19546011Sl(String str) {
        this.LIZ = str;
    }
}
