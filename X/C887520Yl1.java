package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887520Yl1 {
    public final Function1<Integer, C0YYE> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C887520Yl1(Function1<? super Integer, ? extends C0YYE> cardDataControllerProvider) {
        Intrinsics.checkNotNullParameter(cardDataControllerProvider, "cardDataControllerProvider");
        this.LIZ = cardDataControllerProvider;
    }

    public final boolean LIZ(int i) {
        Integer qualityStyleCornerType;
        C0YYE c0yyeInvoke = this.LIZ.invoke(Integer.valueOf(i));
        if (c0yyeInvoke == null) {
            return true;
        }
        SearchCardUiInfo searchCardUiInfoObtainUiInfo = c0yyeInvoke.obtainUiInfo();
        if (searchCardUiInfoObtainUiInfo != null && (qualityStyleCornerType = searchCardUiInfoObtainUiInfo.getQualityStyleCornerType()) != null) {
            int iIntValue = qualityStyleCornerType.intValue();
            if (iIntValue == SearchCardUiInfo.CornerType.BottomCorner.getValue() || iIntValue == SearchCardUiInfo.CornerType.TopAndBottomCorner.getValue()) {
                return true;
            }
            return false;
        }
        if (c0yyeInvoke.getCardRankInSubList() == -1 || c0yyeInvoke.getCardRankInSubList() == c0yyeInvoke.getCardTotalCountInParent() - 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ(int i) {
        Integer qualityStyleCornerType;
        C0YYE c0yyeInvoke = this.LIZ.invoke(Integer.valueOf(i));
        if (c0yyeInvoke == null) {
            return true;
        }
        SearchCardUiInfo searchCardUiInfoObtainUiInfo = c0yyeInvoke.obtainUiInfo();
        if (searchCardUiInfoObtainUiInfo != null && (qualityStyleCornerType = searchCardUiInfoObtainUiInfo.getQualityStyleCornerType()) != null) {
            int iIntValue = qualityStyleCornerType.intValue();
            if (iIntValue == SearchCardUiInfo.CornerType.TopCorner.getValue() || iIntValue == SearchCardUiInfo.CornerType.TopAndBottomCorner.getValue()) {
                return true;
            }
            return false;
        }
        if (c0yyeInvoke.getCardRankInSubList() == -1 || c0yyeInvoke.getCardRankInSubList() == 0) {
            return true;
        }
        return false;
    }
}
