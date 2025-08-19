package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21205917ry {

    @SerializedName("game_dialog_common_bg")
    public final String LIZ;

    @SerializedName("game_dialog_lottery_bg")
    public final String LIZIZ;

    @SerializedName("wgame_invite_load_anim")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21205917ry)) {
            return false;
        }
        C21205917ry c21205917ry = (C21205917ry) obj;
        return Intrinsics.areEqual(this.LIZ, c21205917ry.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21205917ry.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21205917ry.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveInteractGameConfig(gameDialogCommonBackground=");
        sb.append(this.LIZ);
        sb.append(", gameDialogLotteryBackground=");
        sb.append(this.LIZIZ);
        sb.append(", wgameInviteLoadAnimWebP=");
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

    public final String LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21205917ry() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_bg_game_dialog.png");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/ttlive_wgameinvite_dialog_top_bg_lottery.png");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb3.append("/obj/live-android/wgame_invite_loading.webp");
        this(strRelease, strRelease2, StringBuilderCache.release(sb3));
    }

    public C21205917ry(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
