package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.StandardizedStickerType;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755060Tcr extends C754920Tcd {

    @SerializedName("struct")
    public final InteractStickerStruct LIZIZ;

    @SerializedName("sticker_id")
    public final String LIZJ;

    @SerializedName("tab_id")
    public final String LIZLLL;

    @SerializedName("groot_model_result")
    public final String LJ;

    public final String LIZIZ() {
        return this.LJ;
    }

    public final InteractStickerStruct LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C755060Tcr(StandardizedStickerType type, InteractStickerStruct interactStickerStruct, String stickerId, String tabId, String str) {
        super(type.getType());
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(interactStickerStruct, "interactStickerStruct");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZIZ = interactStickerStruct;
        this.LIZJ = stickerId;
        this.LIZLLL = tabId;
        this.LJ = str;
    }
}
