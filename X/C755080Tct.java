package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.StandardizedStickerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755080Tct extends C754920Tcd {

    @SerializedName("tab_id")
    public final String LIZIZ;

    @SerializedName("deleteable")
    public final boolean LIZJ;

    @SerializedName("in_sticker_id")
    public final String LIZLLL;

    @SerializedName("in_path")
    public final String LJ;

    @SerializedName("in_duration")
    public final int LJFF;

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C755080Tct() {
        this("", true, "", "", 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C755080Tct(String tabId, boolean z, String inStickerId, String inPath, int i) {
        super(StandardizedStickerType.INFO.getType());
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(inStickerId, "inStickerId");
        Intrinsics.checkNotNullParameter(inPath, "inPath");
        this.LIZIZ = tabId;
        this.LIZJ = z;
        this.LIZLLL = inStickerId;
        this.LJ = inPath;
        this.LJFF = i;
    }
}
