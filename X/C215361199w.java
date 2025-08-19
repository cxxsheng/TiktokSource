package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.199w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215361199w {

    @SerializedName("aweme_list")
    public final List<Aweme> LIZ;

    @SerializedName("recommend_title")
    public final String LIZIZ;

    public final List<Aweme> LIZ() {
        return this.LIZ;
    }

    public C215361199w() {
        this(null, "");
    }

    public C215361199w(List<Aweme> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
