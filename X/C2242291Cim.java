package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.CommentAudioStruct;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;

/* renamed from: X.1Cim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242291Cim {

    @SerializedName("sticker")
    public final Emoji LIZ;

    @SerializedName("image_list")
    public final List<CommentImageStruct> LIZIZ;

    @SerializedName("comment_audio")
    public final CommentAudioStruct LIZJ;

    public final CommentAudioStruct LIZ() {
        return this.LIZJ;
    }

    public final Emoji LIZIZ() {
        return this.LIZ;
    }

    public final List<CommentImageStruct> LIZJ() {
        return this.LIZIZ;
    }
}
