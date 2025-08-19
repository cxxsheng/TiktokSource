package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* renamed from: X.0yzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882970yzU {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("data_type")
    public Integer LIZIZ;

    @SerializedName("exist")
    public boolean LIZJ;

    @SerializedName("flash_mob_sticker")
    public InteractStickerStruct LIZLLL;

    @SerializedName("effect")
    public Effect LJ;

    public final InteractStickerStruct LIZ() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobBindStruct(id=");
        sb.append(this.LIZ);
        sb.append(", dataType=");
        sb.append(this.LIZIZ);
        sb.append(", exist=");
        sb.append(this.LIZJ);
        sb.append(", interactStruct=");
        sb.append(this.LIZLLL);
        sb.append(", effect=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
