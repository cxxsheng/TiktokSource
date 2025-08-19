package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1IEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384061IEf {

    @SerializedName("id")
    public long LIZ;

    @SerializedName("id_str")
    public String LIZIZ;

    @SerializedName("album")
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL;

    @SerializedName("cover_hd")
    public IImageModel LJ;

    @SerializedName("cover_large")
    public IImageModel LJFF;

    @SerializedName("cover_medium")
    public IImageModel LJI;

    @SerializedName("cover_thumb")
    public IImageModel LJII;

    @SerializedName("play_url")
    public C1484910odS LJIIIIZZ;

    @SerializedName("author")
    public String LJIIIZ;

    @SerializedName("schema_url")
    public String LJIIJ;

    @SerializedName("source_platform")
    public int LJIIJJI;

    @SerializedName("start_time")
    public int LJIIL;

    @SerializedName("end_time")
    public int LJIILIIL;

    @SerializedName("duration")
    public int LJIILJJIL;

    @SerializedName("status")
    public int LJIILL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJIILLIIL;

    @SerializedName("share_url")
    public String LJIIZILJ;

    @SerializedName("share_title")
    public String LJIJ;

    @SerializedName("share_description")
    public String LJIJI;

    @SerializedName("original_user_id")
    public long LJIJJ;

    @SerializedName("original_titel_tpl")
    public String LJIJJLI;

    @SerializedName("video_cnt")
    public long LJIL;

    @SerializedName("is_user_favorite")
    public boolean LJJ;

    @SerializedName("audio_track")
    public IImageModel LJJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Music{id=");
        sb.append(this.LIZ);
        sb.append(", mid='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", album='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", musicName='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", converHd=");
        sb.append(this.LJ);
        sb.append(", coverLarge=");
        sb.append(this.LJFF);
        sb.append(", coverMedium=");
        sb.append(this.LJI);
        sb.append(", coverThumb=");
        sb.append(this.LJII);
        sb.append(", playUrl=");
        sb.append(this.LJIIIIZZ);
        sb.append(", authorName='");
        sb.append(this.LJIIIZ);
        sb.append('\'');
        sb.append(", schema='");
        sb.append(this.LJIIJ);
        sb.append('\'');
        sb.append(", source=");
        sb.append(this.LJIIJJI);
        sb.append(", startTime=");
        sb.append(this.LJIIL);
        sb.append(", endTime=");
        sb.append(this.LJIILIIL);
        sb.append(", duration=");
        sb.append(this.LJIILJJIL);
        sb.append(", status=");
        sb.append(this.LJIILL);
        sb.append(", extra='");
        sb.append(this.LJIILLIIL);
        sb.append('\'');
        sb.append(", shareUrl='");
        sb.append(this.LJIIZILJ);
        sb.append('\'');
        sb.append(", shareTitle='");
        sb.append(this.LJIJ);
        sb.append('\'');
        sb.append(", shareDescription='");
        sb.append(this.LJIJI);
        sb.append('\'');
        sb.append(", oroginalUserId=");
        sb.append(this.LJIJJ);
        sb.append(", originalTitelTpl='");
        sb.append(this.LJIJJLI);
        sb.append('\'');
        sb.append(", songId='");
        sb.append((String) null);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
