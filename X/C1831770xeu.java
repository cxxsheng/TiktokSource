package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0xeu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831770xeu {

    @SerializedName("item_id")
    public long LIZ;

    @SerializedName("question_answer_type")
    public int LIZIZ;

    @SerializedName("text")
    public String LIZJ;

    @SerializedName("video_answer_list")
    public List<C1831810xey> LIZLLL;

    @SerializedName("audio_answer_list")
    public List<C1831790xew> LJ;

    @SerializedName("image_answer_list")
    public List<C1831800xex> LJFF;

    public C1831770xeu() {
        this(0L, 0, null, null, null, null);
    }

    public C1831770xeu(long j, int i, String str, List<C1831810xey> list, List<C1831790xew> list2, List<C1831800xex> list3) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
    }
}
