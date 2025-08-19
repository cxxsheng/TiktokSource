package X;

import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20028013Hv {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme, String str) {
        String openUrlForPersonPage;
        if (aweme == null) {
            return null;
        }
        if (str != null && (Intrinsics.areEqual(str, "personal_homepage") || Intrinsics.areEqual(str, "others_homepage"))) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null && (openUrlForPersonPage = anchorInfo.getOpenUrlForPersonPage()) != null) {
                return openUrlForPersonPage;
            }
            AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
            if (anchorInfo2 != null) {
                return anchorInfo2.getOpenUrl();
            }
        } else {
            AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
            if (anchorInfo3 != null) {
                return anchorInfo3.getOpenUrl();
            }
        }
        return null;
    }

    public static String LIZIZ(Aweme aweme, String str) {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAction anchorAction;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        AnchorAction anchorAction2;
        if (aweme == null) {
            return null;
        }
        if (str != null && (Intrinsics.areEqual(str, "personal_homepage") || Intrinsics.areEqual(str, "others_homepage"))) {
            String str2 = aweme.openUrlForPersonPageV2;
            if (str2 == null) {
                CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
                if (commonAnchorStruct == null || (commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo) == null || (anchorAction2 = commonAnchorBasicInfoStruct2.action) == null) {
                    return null;
                }
                return anchorAction2.schema;
            }
            return str2;
        }
        CommonAnchorStruct commonAnchorStruct2 = aweme.commonAnchor;
        if (commonAnchorStruct2 == null || (commonAnchorBasicInfoStruct = commonAnchorStruct2.basicInfo) == null || (anchorAction = commonAnchorBasicInfoStruct.action) == null) {
            return null;
        }
        return anchorAction.schema;
    }
}
