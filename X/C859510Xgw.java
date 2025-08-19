package X;

import com.bytedance.ies.ugc.aweme.classroom.bean.ImageInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0Xgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859510Xgw {

    @SerializedName("item_id")
    public long LIZ;

    @SerializedName("answer")
    public List<Object> LIZIZ;

    @SerializedName("question_answer_type")
    public Integer LIZJ;

    @SerializedName("text")
    public String LIZLLL;

    @SerializedName("video_list")
    public List<VideoInfo> LJ;

    @SerializedName("audio_list")
    public List<VideoInfo> LJFF;

    @SerializedName("image_list")
    public List<ImageInfo> LJI;

    @SerializedName("item_answer_id")
    public Long LJII;

    public C859510Xgw(long j, List<Object> list, Integer num, String str, List<VideoInfo> list2, List<VideoInfo> list3, List<ImageInfo> list4, Long l) {
        this.LIZ = j;
        this.LIZIZ = list;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = list2;
        this.LJFF = list3;
        this.LJI = list4;
        this.LJII = l;
    }
}
