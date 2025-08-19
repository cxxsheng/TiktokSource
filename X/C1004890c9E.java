package X;

import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleImgType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStyle;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c9E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004890c9E {
    public static final /* synthetic */ int LIZ = 0;

    public static AbstractC1022410cbU LIZ(String tabId, String bubbleText, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        Integer bubbleShowDuration;
        int iIntValue;
        Integer style;
        UrlStruct bubbleIconUrl;
        UrlStruct bubbleImgUrl;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bubbleText, "bubbleText");
        if (nearbyGeneralBubbleStruct != null) {
            bubbleShowDuration = nearbyGeneralBubbleStruct.getBubbleShowDuration();
        } else {
            bubbleShowDuration = null;
        }
        if (bubbleShowDuration != null && bubbleShowDuration.intValue() > 0) {
            iIntValue = bubbleShowDuration.intValue();
        } else {
            iIntValue = 5;
        }
        if (nearbyGeneralBubbleStruct != null) {
            style = nearbyGeneralBubbleStruct.getStyle();
        } else {
            style = null;
        }
        int value = NearbyGeneralBubbleStyle.STYLE_IMG_TEXT.getValue();
        if (style != null && style.intValue() == value) {
            if (nearbyGeneralBubbleStruct != null && (bubbleImgUrl = nearbyGeneralBubbleStruct.getBubbleImgUrl()) != null) {
                Integer bubbleImgType = nearbyGeneralBubbleStruct.getBubbleImgType();
                int value2 = NearbyGeneralBubbleImgType.TYPE_CIRCLE.getValue();
                if (bubbleImgType != null && bubbleImgType.intValue() == value2) {
                    return new C1022210cbA(tabId, iIntValue, bubbleImgUrl, null, null, bubbleText);
                }
                return new C1022190cb8(tabId, iIntValue, bubbleImgUrl, null, null, bubbleText);
            }
        } else {
            int value3 = NearbyGeneralBubbleStyle.STYLE_ICON_TEXT.getValue();
            if (style != null && style.intValue() == value3 && nearbyGeneralBubbleStruct != null && (bubbleIconUrl = nearbyGeneralBubbleStruct.getBubbleIconUrl()) != null) {
                return new C1022110cb0(tabId, iIntValue, bubbleIconUrl, (String) null, (Integer) null, bubbleText);
            }
        }
        C1022180cb7 c1022180cb7 = new C1022180cb7(tabId, bubbleText, 5);
        c1022180cb7.LIZJ = iIntValue;
        return c1022180cb7;
    }
}
