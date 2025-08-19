package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T3M, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T3M {
    public final StickerItemModel LIZ;
    public final TextStickerData LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T3M) {
            return CheckNpe.checkEqual(((C0T3M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverTextFontRestoreHandler$TextDataWrapper:%s,%s", LIZ());
    }

    public C0T3M(StickerItemModel sticker, TextStickerData textData) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(textData, "textData");
        this.LIZ = sticker;
        this.LIZIZ = textData;
    }
}
