package X;

import com.bytedance.android.livesdk.gift.model.AssetEffectMixInfo;
import com.bytedance.android.livesdk.gift.model.EffectMixImageInfo;
import com.bytedance.android.livesdk.gift.model.EffectMixTextInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0sdv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638960sdv {
    public static final C1634870sXK LIZ(AssetEffectMixInfo assetEffectMixInfo) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (assetEffectMixInfo != null) {
            for (EffectMixImageInfo effectMixImageInfo : assetEffectMixInfo.getEffectMixImageInfoList()) {
                arrayList.add(new C1638970sdw(effectMixImageInfo.getMixImage(), effectMixImageInfo.getImageKey()));
            }
            List<EffectMixTextInfo> effectMixTextInfoList = assetEffectMixInfo.getEffectMixTextInfoList();
            if (effectMixTextInfoList != null) {
                for (EffectMixTextInfo effectMixTextInfo : effectMixTextInfoList) {
                    String placeholderKey = effectMixTextInfo.getPlaceholderKey();
                    String str = "";
                    if (placeholderKey == null) {
                        placeholderKey = "";
                    }
                    String content = effectMixTextInfo.getContent();
                    if (content != null) {
                        str = content;
                    }
                    arrayList2.add(new C1638980sdx(placeholderKey, str, effectMixTextInfo.getFontSize(), effectMixTextInfo.getFontColor()));
                }
            }
        }
        return new C1634870sXK(arrayList, arrayList2, null, null);
    }
}
