package X;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269910AbC {

    @SerializedName("user_id")
    public final long LIZ;

    @SerializedName("anchor_id")
    public final long LIZIZ;

    @SerializedName("avatar_thumb")
    public final IImageModel LIZJ;

    @SerializedName("nickname")
    public final String LIZLLL;

    @SerializedName("song_title")
    public final String LJ;

    @SerializedName("h_song_count")
    public final String LJFF;

    @SerializedName("ksong_lyric")
    public final int LJI;

    @SerializedName("ktv_lyric")
    public final int LJII;

    @SerializedName("author")
    public final String LJIIIIZZ;
    public String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C269910AbC)) {
            return false;
        }
        C269910AbC c269910AbC = (C269910AbC) obj;
        return this.LIZ == c269910AbC.LIZ && this.LIZIZ == c269910AbC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c269910AbC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c269910AbC.LIZLLL) && Intrinsics.areEqual(this.LJ, c269910AbC.LJ) && Intrinsics.areEqual(this.LJFF, c269910AbC.LJFF) && this.LJI == c269910AbC.LJI && this.LJII == c269910AbC.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c269910AbC.LJIIIIZZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        IImageModel iImageModel = this.LIZJ;
        int iHashCode = (i2 + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return ((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSongSeiModel(userId=");
        sb.append(this.LIZ);
        sb.append(", anchorId=");
        sb.append(this.LIZIZ);
        sb.append(", avatarThumb=");
        sb.append(this.LIZJ);
        sb.append(", nickname=");
        sb.append(this.LIZLLL);
        sb.append(", songTitle=");
        sb.append(this.LJ);
        sb.append(", highScoreSongCount=");
        sb.append(this.LJFF);
        sb.append(", ktvComponentLyricTextSecondLine=");
        sb.append(this.LJI);
        sb.append(", ktvLyricText=");
        sb.append(this.LJII);
        sb.append(", author=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final IImageModel LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJ;
    }

    public C269910AbC() {
        this(0L, 0L, null, null, null, null, 0, 0, "");
    }

    public final String LJII() {
        if (TextUtils.isEmpty(this.LJIIIZ)) {
            this.LJIIIZ = String.valueOf(this.LIZ);
        }
        return this.LJIIIZ;
    }

    public C269910AbC(long j, long j2, IImageModel iImageModel, String str, String str2, String str3, int i, int i2, String author) {
        Intrinsics.checkNotNullParameter(author, "author");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = iImageModel;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = author;
        this.LJIIIZ = "";
    }
}
