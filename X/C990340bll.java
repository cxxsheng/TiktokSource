package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.basic.experiment.RefactorConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2DiamondLynxLoadAsyncExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("groupon_transformer_merge_refactor_setting")
/* renamed from: X.0bll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990340bll {
    public static final RefactorConfig LIZ;

    static {
        RefactorConfig refactorConfig = new RefactorConfig(-1, false, null, null);
        RefactorConfig refactorConfig2 = (RefactorConfig) SettingsManager.getInstance().getValueSafely("groupon_transformer_merge_refactor_setting", RefactorConfig.class, refactorConfig);
        if (refactorConfig2 != null) {
            refactorConfig = refactorConfig2;
        }
        LIZ = refactorConfig;
    }

    public static boolean LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if ((pageType != NearbyPageType.TAB_GROUP_BUY && pageType != NearbyPageType.PAGE_GROUP_BUY) || !LIZ.getAsyncEnable() || !NearbyC2DiamondLynxLoadAsyncExp.LIZ()) {
            return false;
        }
        return true;
    }

    public static int LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (LIZJ(pageType)) {
            return 1;
        }
        if (LIZ.getConfig() < 0) {
            return -1;
        }
        return 0;
    }

    public static boolean LIZJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if ((pageType != NearbyPageType.TAB_GROUP_BUY && pageType != NearbyPageType.PAGE_GROUP_BUY) || LIZ.getConfig() != 2) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if ((pageType != NearbyPageType.TAB_GROUP_BUY && pageType != NearbyPageType.PAGE_GROUP_BUY) || LIZ.getConfig() <= 0) {
            return false;
        }
        return true;
    }
}
