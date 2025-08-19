package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.BtnUnit;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ff7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399740Ff7 {
    public static final boolean LIZ(Aweme aweme) {
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list;
        String str;
        CommonBtnBasicInfoStruct commonBtnBasicInfoStruct;
        List<BtnUnit> list2;
        if (aweme != null && (commonBtnStruct = aweme.commonButton) != null && (list = commonBtnStruct.buttonList) != null) {
            for (CommonBtnInfoStruct commonBtnInfoStruct : list) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct2 = commonBtnInfoStruct.basicInfo;
                if (commonBtnBasicInfoStruct2 != null) {
                    str = commonBtnBasicInfoStruct2.btnName;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "video_image_search") && (commonBtnBasicInfoStruct = commonBtnInfoStruct.basicInfo) != null && (list2 = commonBtnBasicInfoStruct.buttons) != null && !list2.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }
}
