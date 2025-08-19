package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731040SfD {
    public final List<StickerItemModel> LIZ;
    public final List<InteractStickerStruct> LIZIZ;
    public final List<InteractStickerStruct> LIZJ;

    public C731040SfD() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C731040SfD)) {
            return false;
        }
        C731040SfD c731040SfD = (C731040SfD) obj;
        return Intrinsics.areEqual(this.LIZ, c731040SfD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c731040SfD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c731040SfD.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        List<InteractStickerStruct> list = this.LIZJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeStickerDumpData(textStickers=");
        sb.append(this.LIZ);
        sb.append(", interactStickers=");
        sb.append(this.LIZIZ);
        sb.append(", projectStickers=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C731040SfD(int i) {
        this(new ArrayList(), new ArrayList(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C731040SfD(List<? extends StickerItemModel> textStickers, List<? extends InteractStickerStruct> interactStickers, List<? extends InteractStickerStruct> list) {
        Intrinsics.checkNotNullParameter(textStickers, "textStickers");
        Intrinsics.checkNotNullParameter(interactStickers, "interactStickers");
        this.LIZ = textStickers;
        this.LIZIZ = interactStickers;
        this.LIZJ = list;
    }
}
