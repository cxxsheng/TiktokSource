package X;

import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeControlInfo;

/* renamed from: X.0bwu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997250bwu {
    public static boolean LIZIZ(GuessLikeCardData guessLikeCardData) {
        GuessLikeControlInfo controlInfo;
        Integer uiStyle;
        if (guessLikeCardData != null && (controlInfo = guessLikeCardData.getControlInfo()) != null && (uiStyle = controlInfo.getUiStyle()) != null) {
            if (uiStyle.intValue() == 2 || uiStyle.intValue() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(GuessLikeCardData guessLikeCardData) {
        GuessLikeControlInfo controlInfo;
        Integer uiStyle;
        if (guessLikeCardData != null && (controlInfo = guessLikeCardData.getControlInfo()) != null && (uiStyle = controlInfo.getUiStyle()) != null) {
            if (uiStyle.intValue() == 2 || uiStyle.intValue() == 3 || uiStyle.intValue() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }
}
