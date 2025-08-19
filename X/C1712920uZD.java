package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;

/* renamed from: X.0uZD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712920uZD {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("type")
    public Integer LIZ;

    @SerializedName("emojiList")
    public List<? extends Emoji> LIZIZ;

    public final List<Emoji> LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final void LIZJ(List<? extends Emoji> list) {
        this.LIZIZ = list;
    }

    public final void LIZLLL(Integer num) {
        this.LIZ = num;
    }
}
