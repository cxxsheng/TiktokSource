package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;

/* renamed from: X.0m9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389620m9l {
    public static int LIZ(Aweme aweme) {
        Integer type;
        Integer type2;
        String title;
        Integer type3;
        String title2;
        Integer type4;
        String title3;
        Integer type5;
        String title4;
        Integer type6;
        String title5;
        Integer type7;
        String title6;
        AnchorInfo anchorInfo;
        Integer type8;
        Boolean boolValueOf;
        Integer type9;
        String title7;
        Integer type10;
        String id;
        if (aweme.getPoiStruct() != null && !TextUtils.isEmpty(aweme.getPoiStruct().poiName)) {
            return 0;
        }
        String title8 = null;
        IAVSettingsService iAVSettingsServiceAvsettingsConfig = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig();
        AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
        if (anchorInfo2 != null && (type10 = anchorInfo2.getType()) != null && type10.intValue() == 1003) {
            AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
            if (anchorInfo3 == null || (id = anchorInfo3.getId()) == null) {
                id = "";
            }
            if (!TextUtils.isEmpty(id) && iAVSettingsServiceAvsettingsConfig.showMvThemeRecordMode()) {
                return 2;
            }
        }
        AnchorInfo anchorInfo4 = aweme.getAnchorInfo();
        if (anchorInfo4 != null && (type9 = anchorInfo4.getType()) != null && type9.intValue() == 1002) {
            AnchorInfo anchorInfo5 = aweme.getAnchorInfo();
            if (anchorInfo5 != null) {
                title7 = anchorInfo5.getTitle();
            } else {
                title7 = null;
            }
            if (!TextUtils.isEmpty(title7)) {
                return 3;
            }
        }
        if (aweme.getPromotion() != null) {
            AwemeStatus status = aweme.getStatus();
            if (status != null) {
                boolValueOf = Boolean.valueOf(status.isWithGoods());
            } else {
                boolValueOf = null;
            }
            if (C0G0D.LIZLLL(boolValueOf)) {
                return 1;
            }
        }
        if (aweme.getPromotion() != null && (anchorInfo = aweme.getAnchorInfo()) != null && (type8 = anchorInfo.getType()) != null && type8.intValue() == 20002) {
            return 6;
        }
        AnchorInfo anchorInfo6 = aweme.getAnchorInfo();
        if (anchorInfo6 != null && (type7 = anchorInfo6.getType()) != null && type7.intValue() == 13010) {
            AnchorInfo anchorInfo7 = aweme.getAnchorInfo();
            if (anchorInfo7 != null) {
                title6 = anchorInfo7.getTitle();
            } else {
                title6 = null;
            }
            if (!TextUtils.isEmpty(title6)) {
                return 7;
            }
        }
        AnchorInfo anchorInfo8 = aweme.getAnchorInfo();
        if (anchorInfo8 != null && (type6 = anchorInfo8.getType()) != null && type6.intValue() == 13012) {
            AnchorInfo anchorInfo9 = aweme.getAnchorInfo();
            if (anchorInfo9 != null) {
                title5 = anchorInfo9.getTitle();
            } else {
                title5 = null;
            }
            if (!TextUtils.isEmpty(title5)) {
                return 8;
            }
        }
        AnchorInfo anchorInfo10 = aweme.getAnchorInfo();
        if (anchorInfo10 != null && (type5 = anchorInfo10.getType()) != null && type5.intValue() == 13034) {
            AnchorInfo anchorInfo11 = aweme.getAnchorInfo();
            if (anchorInfo11 != null) {
                title4 = anchorInfo11.getTitle();
            } else {
                title4 = null;
            }
            if (!TextUtils.isEmpty(title4)) {
                return 13034;
            }
        }
        AnchorInfo anchorInfo12 = aweme.getAnchorInfo();
        if (anchorInfo12 != null && (type4 = anchorInfo12.getType()) != null && type4.intValue() == 13042) {
            AnchorInfo anchorInfo13 = aweme.getAnchorInfo();
            if (anchorInfo13 != null) {
                title3 = anchorInfo13.getTitle();
            } else {
                title3 = null;
            }
            if (!TextUtils.isEmpty(title3)) {
                return 13042;
            }
        }
        AnchorInfo anchorInfo14 = aweme.getAnchorInfo();
        if (anchorInfo14 != null && (type3 = anchorInfo14.getType()) != null && CommerceService.createICommerceServicebyMonsterPlugin(false).isECAnchor(type3.intValue())) {
            AnchorInfo anchorInfo15 = aweme.getAnchorInfo();
            if (anchorInfo15 != null) {
                title2 = anchorInfo15.getTitle();
            } else {
                title2 = null;
            }
            if (!TextUtils.isEmpty(title2)) {
                return type3.intValue();
            }
        }
        AnchorInfo anchorInfo16 = aweme.getAnchorInfo();
        if (anchorInfo16 != null && (type2 = anchorInfo16.getType()) != null && type2.intValue() == 13057) {
            AnchorInfo anchorInfo17 = aweme.getAnchorInfo();
            if (anchorInfo17 != null) {
                title = anchorInfo17.getTitle();
            } else {
                title = null;
            }
            if (!TextUtils.isEmpty(title)) {
                return 13057;
            }
        }
        AnchorInfo anchorInfo18 = aweme.getAnchorInfo();
        if (anchorInfo18 != null && (type = anchorInfo18.getType()) != null && type.intValue() == 13062) {
            AnchorInfo anchorInfo19 = aweme.getAnchorInfo();
            if (anchorInfo19 != null) {
                title8 = anchorInfo19.getTitle();
            }
            if (!TextUtils.isEmpty(title8)) {
                return 13062;
            }
            return -1;
        }
        return -1;
    }
}
