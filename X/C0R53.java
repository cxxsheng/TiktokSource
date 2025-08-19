package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.RecordStickerCoreInfo;
import com.ss.android.ugc.aweme.sticker.SavePhotoStickerInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R53, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R53 {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final SavePhotoStickerInfo LIZJ;
    public final RecordStickerCoreInfo LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0R53)) {
            return false;
        }
        C0R53 c0r53 = (C0R53) obj;
        return Intrinsics.areEqual(this.LIZ, c0r53.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0r53.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0r53.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0r53.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        SavePhotoStickerInfo savePhotoStickerInfo = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (savePhotoStickerInfo == null ? 0 : savePhotoStickerInfo.hashCode())) * 31;
        RecordStickerCoreInfo recordStickerCoreInfo = this.LIZLLL;
        return iHashCode3 + (recordStickerCoreInfo != null ? recordStickerCoreInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordStickerInfo(arTexts=");
        sb.append(this.LIZ);
        sb.append(", effectTexts=");
        sb.append(this.LIZIZ);
        sb.append(", savePhotoStickerInfo=");
        sb.append(this.LIZJ);
        sb.append(", coreInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0R53() {
        this(null, null, null, null);
    }

    public C0R53(List<String> list, List<String> list2, SavePhotoStickerInfo savePhotoStickerInfo, RecordStickerCoreInfo recordStickerCoreInfo) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = savePhotoStickerInfo;
        this.LIZLLL = recordStickerCoreInfo;
    }
}
