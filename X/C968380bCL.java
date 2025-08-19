package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968380bCL {

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    @SerializedName("mini_game_meta")
    public final C968060bBp LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968380bCL)) {
            return false;
        }
        C968380bCL c968380bCL = (C968380bCL) obj;
        return Intrinsics.areEqual(this.LIZ, c968380bCL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968380bCL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968380bCL.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C968060bBp c968060bBp = this.LIZJ;
        return iHashCode2 + (c968060bBp != null ? c968060bBp.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelativeMiniGameData(gameDescription=");
        sb.append(this.LIZ);
        sb.append(", gameIcon=");
        sb.append(this.LIZIZ);
        sb.append(", miniGameInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final C968060bBp LIZJ() {
        return this.LIZJ;
    }

    public C968380bCL() {
        this(null, null, null);
    }

    public C968380bCL(String str, String str2, C968060bBp c968060bBp) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c968060bBp;
    }
}
