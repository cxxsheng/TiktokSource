package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.StandardizedStickerType;

/* renamed from: X.0Tcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C754920Tcd {

    @SerializedName("type")
    public final int LIZ;

    public final int LIZ() {
        return this.LIZ;
    }

    public C754920Tcd() {
        this(StandardizedStickerType.INFO.getType());
    }

    public C754920Tcd(int i) {
        this.LIZ = i;
    }
}
