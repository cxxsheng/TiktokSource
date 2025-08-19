package X;

import com.ss.android.ugc.aweme.base.module.anchor.AnchorCardName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAnchorComponentNameList;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAnchorComponentPoiStrongAB;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y1T, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y1T {
    public static final boolean LIZIZ(NormalAnchorInfo normalAnchorInfo) {
        if (normalAnchorInfo != null && Intrinsics.areEqual(normalAnchorInfo.getAnchorCardName(), "ANCHOR_SHOP_NEW") && normalAnchorInfo.getExtra() != null) {
            NormalAnchorInfo.Extra extra = normalAnchorInfo.getExtra();
            Intrinsics.checkNotNull(extra);
            if (extra.getClickJumpToInner()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZLLL(NormalAnchorInfo normalAnchorInfo) {
        NormalAnchorInfo.AnchorStatus anchorStatus;
        Integer numIsNormalUI;
        if (normalAnchorInfo == null || !Intrinsics.areEqual(normalAnchorInfo.getAnchorCardName(), "poi") || (anchorStatus = normalAnchorInfo.getAnchorStatus()) == null || (numIsNormalUI = anchorStatus.isNormalUI()) == null || numIsNormalUI.intValue() != 0 || normalAnchorInfo.getUiStrongInfo() == null) {
            return false;
        }
        Lazy lazy = SearchAnchorComponentPoiStrongAB.LIZ;
        if (!((Boolean) SearchAnchorComponentPoiStrongAB.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(NormalAnchorInfo normalAnchorInfo) {
        NormalAnchorInfo.AnchorStatus anchorStatus;
        Integer numIsNormalUI;
        if (normalAnchorInfo == null) {
            return false;
        }
        if ((!Intrinsics.areEqual(normalAnchorInfo.getAnchorCardName(), "ANCHOR_SHOP_NEW") && !Intrinsics.areEqual(normalAnchorInfo.getAnchorCardName(), "ANCHOR_SHOP_NEW_SHOP_SIMILAR") && !Intrinsics.areEqual(normalAnchorInfo.getAnchorCardName(), "ANCHOR_SHOP_NEW_WINDOW_SIMILAR")) || (anchorStatus = normalAnchorInfo.getAnchorStatus()) == null || (numIsNormalUI = anchorStatus.isNormalUI()) == null || numIsNormalUI.intValue() != 0 || normalAnchorInfo.getUiStrongInfo() == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJFF(Aweme aweme) {
        SearchExtraStruct searchExtraStruct;
        NormalAnchorInfo normalAnchorInfo;
        NormalAnchorInfo normalAnchorInfo2;
        NormalAnchorInfo normalAnchorInfo3;
        NormalAnchorInfo normalAnchorInfo4;
        NormalAnchorInfo normalAnchorInfo5;
        NormalAnchorInfo.Extra extra;
        Integer numIsPoiNormalStyle;
        NormalAnchorInfo.Extra extra2;
        Integer numIsPoiNormalStyle2;
        List list;
        if (aweme == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null) {
            return false;
        }
        NormalAnchorInfo normalAnchorInfo6 = searchExtraStruct.getNormalAnchorInfo();
        if ((normalAnchorInfo6 == null || !Intrinsics.areEqual(normalAnchorInfo6.getAnchorCardName(), AnchorCardName.MICRO_GAME.getValue())) && (((normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) == null || !Intrinsics.areEqual(normalAnchorInfo.getAnchorCardName(), AnchorCardName.MICRO_APP.getValue())) && (((normalAnchorInfo2 = searchExtraStruct.getNormalAnchorInfo()) == null || !Intrinsics.areEqual(normalAnchorInfo2.getAnchorCardName(), AnchorCardName.POI.getValue()) || (extra2 = normalAnchorInfo2.getExtra()) == null || (numIsPoiNormalStyle2 = extra2.isPoiNormalStyle()) == null || numIsPoiNormalStyle2.intValue() != 0 || (list = (List) SearchAnchorComponentNameList.LIZIZ.getValue()) == null || !list.contains("poi")) && (((normalAnchorInfo3 = searchExtraStruct.getNormalAnchorInfo()) == null || !Intrinsics.areEqual(normalAnchorInfo3.getAnchorCardName(), AnchorCardName.POI.getValue()) || (extra = normalAnchorInfo3.getExtra()) == null || (numIsPoiNormalStyle = extra.isPoiNormalStyle()) == null || numIsPoiNormalStyle.intValue() != 1) && (((normalAnchorInfo4 = searchExtraStruct.getNormalAnchorInfo()) == null || !Intrinsics.areEqual(normalAnchorInfo4.getAnchorCardName(), AnchorCardName.GROUP_ON.getValue())) && ((normalAnchorInfo5 = searchExtraStruct.getNormalAnchorInfo()) == null || !Intrinsics.areEqual(normalAnchorInfo5.getAnchorCardName(), AnchorCardName.POI_LIST.getValue()))))))) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(Aweme aweme, String str) {
        SearchExtraStruct searchExtraStruct;
        if (aweme == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null) {
            return false;
        }
        if ("dual".equals(str)) {
            if (!LIZLLL(searchExtraStruct.getDoubleColumnNormalAnchorInfo()) && !LIZJ(searchExtraStruct.getDoubleColumnNormalAnchorInfo())) {
                return false;
            }
            return true;
        }
        if (!LIZLLL(searchExtraStruct.getNormalAnchorInfo()) && !LIZJ(searchExtraStruct.getNormalAnchorInfo())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0119  */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Y1U] */
    /* JADX WARN: Type inference failed for: r15v1, types: [X.0Y1V] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C0Y1Z LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r13, final com.ss.android.ugc.aweme.search.mob.ItemMobParam r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Y1T.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.search.mob.ItemMobParam, java.lang.String):X.0Y1Z");
    }
}
