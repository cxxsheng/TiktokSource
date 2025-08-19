package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968390bCM {

    @SerializedName("status")
    public final String LIZ;

    @SerializedName("mini_game_meta")
    public final C968060bBp LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968390bCM)) {
            return false;
        }
        C968390bCM c968390bCM = (C968390bCM) obj;
        return Intrinsics.areEqual(this.LIZ, c968390bCM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968390bCM.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C968060bBp c968060bBp = this.LIZIZ;
        return iHashCode + (c968060bBp != null ? c968060bBp.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniGameBarData(status=");
        sb.append(this.LIZ);
        sb.append(", miniGameInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C968060bBp LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C968390bCM() {
        this(null, null);
    }

    public C968390bCM(String str, C968060bBp c968060bBp) {
        this.LIZ = str;
        this.LIZIZ = c968060bBp;
    }
}
