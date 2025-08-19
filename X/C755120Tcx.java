package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.StandardizedStickerType;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755120Tcx extends C754920Tcd {

    @SerializedName("struct")
    public final InteractStickerStruct LIZIZ;

    @SerializedName("tab_id")
    public final String LIZJ;

    public final InteractStickerStruct LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C755120Tcx(StandardizedStickerType type, InteractStickerStruct interactStickerStruct, String tabId) {
        super(type.getType());
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(interactStickerStruct, "interactStickerStruct");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZIZ = interactStickerStruct;
        this.LIZJ = tabId;
    }
}
