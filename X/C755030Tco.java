package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.StandardizedStickerType;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755030Tco extends C754920Tcd {

    @SerializedName("struct")
    public final InteractStickerStruct LIZIZ;

    @SerializedName("effects")
    public final List<String> LIZJ;

    @SerializedName("sticker_id")
    public final String LIZLLL;

    @SerializedName("deleteable")
    public final boolean LJ;

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final InteractStickerStruct LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C755030Tco(StandardizedStickerType type, InteractStickerStruct interactStickerStruct, List<String> effects, String stickerId, boolean z) {
        super(type.getType());
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(interactStickerStruct, "interactStickerStruct");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        this.LIZIZ = interactStickerStruct;
        this.LIZJ = effects;
        this.LIZLLL = stickerId;
        this.LJ = z;
    }
}
