package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.StandardizedStickerType;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.common.LocationInfoEntry;
import com.ss.ugc.aweme.common.StyleInfoEntry;
import com.ss.ugc.aweme.creative.TextModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754910Tcc extends C754920Tcd {

    @SerializedName("struct")
    public final InteractStickerStruct LIZIZ;

    @SerializedName("style_info")
    public final StyleInfoEntry LIZJ;

    @SerializedName("location_info")
    public final LocationInfoEntry LIZLLL;

    @SerializedName("text_info")
    public final TextModel LJ;

    @SerializedName("text_read_info")
    public final C755090Tcu LJFF;

    @SerializedName("sticker_id")
    public final String LJI;

    @SerializedName("text_editable")
    public final boolean LJII;

    @SerializedName("deleteable")
    public final boolean LJIIIIZZ;

    @SerializedName("canUseUnderLine")
    public final boolean LJIIIZ;

    public final boolean LIZIZ() {
        return this.LJIIIZ;
    }

    public final boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final InteractStickerStruct LIZLLL() {
        return this.LIZIZ;
    }

    public final LocationInfoEntry LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final StyleInfoEntry LJI() {
        return this.LIZJ;
    }

    public final TextModel LJII() {
        return this.LJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJII;
    }

    public final C755090Tcu LJIIIZ() {
        return this.LJFF;
    }

    public C754910Tcc() {
        this(new InteractStickerStruct(), new StyleInfoEntry(0L, 0L, null, 28, 0, 1), new LocationInfoEntry(0.0d, 1.0d, 0.0d, 0.0d, false, 0.0d, false, -1.0f), new TextModel("", 0, 0, 0, new ArrayList()), new C755090Tcu(false, null, null, null, null), "", true, true, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C754910Tcc(InteractStickerStruct interactStickerStruct, StyleInfoEntry style, LocationInfoEntry location, TextModel text, C755090Tcu textRead, String stickerId, boolean z, boolean z2, boolean z3) {
        super(StandardizedStickerType.TEXT.getType());
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textRead, "textRead");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        this.LIZIZ = interactStickerStruct;
        this.LIZJ = style;
        this.LIZLLL = location;
        this.LJ = text;
        this.LJFF = textRead;
        this.LJI = stickerId;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
    }
}
