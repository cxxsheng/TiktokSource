package X;

import com.ss.android.ugc.aweme.flashmob.detail.FlashMobCollectStatus;

/* renamed from: X.0kkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335360kkF {
    public static final FlashMobCollectStatus LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return FlashMobCollectStatus.NOT_COLLECTED;
            }
            if (num.intValue() == 2) {
                return FlashMobCollectStatus.COLLECTED;
            }
        }
        return FlashMobCollectStatus.DEFAULT;
    }
}
