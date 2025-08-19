package X;

import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mrc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585850Mrc {
    public static C585890Mrg LIZ() {
        return ECMallFavoriteSectionHelper.LJJIII.getValue();
    }

    public static ECMallFavoriteSectionHelper LIZIZ(Long l, String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (ECMallFavoriteSectionHelper.LJJII.getValue().contains(pageName)) {
            return new ECMallFavoriteSectionHelper(l, pageName, CameraPositionSearchWaitTime.DEFAULT);
        }
        return new ECMallFavoriteSectionHelper(l, pageName, 50);
    }
}
