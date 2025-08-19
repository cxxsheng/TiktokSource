package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.tools.sticker.ab.StickerLayerAdjustment;

/* renamed from: X.0S4U, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S4U {
    public static final boolean LIZ(CreationData creationData) {
        if (creationData == null) {
            return ((Boolean) StickerLayerAdjustment.LIZ.getValue()).booleanValue();
        }
        if (((Boolean) StickerLayerAdjustment.LIZ.getValue()).booleanValue() && !CreationReviewerExtKt.LLLLLLLLL(creationData)) {
            return true;
        }
        return false;
    }
}
