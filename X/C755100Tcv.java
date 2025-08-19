package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.StandardizedStickerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755100Tcv extends C754920Tcd {

    @SerializedName("sticker_id")
    public final String LIZIZ;

    @SerializedName("remove_background")
    public final boolean LIZJ;

    @SerializedName("deleteable")
    public final boolean LIZLLL;

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C755100Tcv() {
        this("", false, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C755100Tcv(String stickerId, boolean z, boolean z2) {
        super(StandardizedStickerType.CUSTOM.getType());
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        this.LIZIZ = stickerId;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
