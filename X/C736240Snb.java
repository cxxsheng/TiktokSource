package X;

import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Snb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736240Snb {

    @SerializedName("struct")
    public TagInteractionStickerStruct LIZ;

    @SerializedName("anchor_x")
    public float LIZIZ;

    @SerializedName("anchor_y")
    public float LIZJ;

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final TagInteractionStickerStruct LIZJ() {
        return this.LIZ;
    }

    public final void LIZLLL(float f) {
        this.LIZIZ = f;
    }

    public final void LJ(float f) {
        this.LIZJ = f;
    }

    public C736240Snb(TagInteractionStickerStruct struct, float f, float f2) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.LIZ = struct;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
