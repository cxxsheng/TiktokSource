package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.StandardizedStickerType;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.creative.CommentModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755070Tcs extends C754920Tcd {

    @SerializedName("struct")
    public final InteractStickerStruct LIZIZ;

    @SerializedName("sticker_id")
    public final String LIZJ;

    @SerializedName("video_comment_sticker")
    public final CommentModel LIZLLL;

    public final InteractStickerStruct LIZIZ() {
        return this.LIZIZ;
    }

    public final CommentModel LIZJ() {
        return this.LIZLLL;
    }

    public C755070Tcs() {
        this(StandardizedStickerType.COMMENT_REPLY, new InteractStickerStruct(), "", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C755070Tcs(StandardizedStickerType type, InteractStickerStruct interactStickerStruct, String stickerId, CommentModel commentModel) {
        super(type.getType());
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(interactStickerStruct, "interactStickerStruct");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        this.LIZIZ = interactStickerStruct;
        this.LIZJ = stickerId;
        this.LIZLLL = commentModel;
    }
}
