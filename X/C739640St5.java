package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.NewTextStickerOpt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0St5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739640St5 {
    public static final boolean LIZ(CreationData creationData, boolean z) {
        Integer num;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (CreationReviewerExtKt.LJIIZILJ(creationData) && !z) {
            num = 1;
        } else {
            num = null;
        }
        Lazy lazy = NewTextStickerOpt.LIZ;
        int iLIZ = NewTextStickerOpt.LIZ(num);
        if (iLIZ != 2) {
            if (iLIZ != 3) {
                return false;
            }
            if (!CreationReviewerExtKt.LLLZ(creationData) && (!z || !C724810SOm.LIZ())) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LIZIZ(CreationData creationData, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        boolean zLIZ = C734840SlL.LIZ();
        Lazy lazy = NewTextStickerOpt.LIZ;
        int iLIZ = NewTextStickerOpt.LIZ(null);
        if (iLIZ != 2) {
            if (iLIZ != 3) {
                return false;
            }
            if (z && C724810SOm.LIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (zLIZ) {
                if (!z2) {
                    return true;
                }
            } else if (!CreationReviewerExtKt.LLLZ(creationData) && !z2) {
                return true;
            }
            return false;
        }
        return zLIZ;
    }
}
