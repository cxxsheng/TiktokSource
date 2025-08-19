package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0FdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398660FdN {

    @SerializedName("mention_list_add_ai_text")
    public String LIZ;

    @SerializedName("ai_count_limit")
    public int LIZIZ = 5;

    @SerializedName("append_ai_tips")
    public Map<String, ? extends List<String>> LIZJ;

    @SerializedName("any_ai_anim_keyword")
    public List<? extends Map<String, ? extends List<String>>> LIZLLL;

    @SerializedName("anim_keyword_begin")
    public long LJ;

    @SerializedName("anim_keyword_end")
    public long LJFF;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, List<String>> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }
}
