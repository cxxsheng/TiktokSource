package X;

import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;

/* renamed from: X.17t5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21212817t5 {
    public static AssetDownloadPriority LIZ(AssetDownloadPriority assetDownloadPriority, int i) {
        if (assetDownloadPriority != null && assetDownloadPriority.getPriority() != AssetDownloadPriority.NORMAL.getPriority()) {
            return assetDownloadPriority;
        }
        if (i != 1000 && i != 1010) {
            if (i == 4) {
                return AssetDownloadPriority.OTHER_SEND;
            }
            if (i == 1007) {
                return AssetDownloadPriority.JSB_PLAY;
            }
            return AssetDownloadPriority.NORMAL;
        }
        return AssetDownloadPriority.LOCAL;
    }
}
