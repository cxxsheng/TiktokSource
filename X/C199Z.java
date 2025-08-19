package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.commercialize.model.EasterEggInfo;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.199Z, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199Z {
    public static final boolean LIZ(EasterEggInfo easterEggInfo) {
        Intrinsics.checkNotNullParameter(easterEggInfo, "easterEggInfo");
        String sourceType = easterEggInfo.getSourceType();
        if (!TextUtils.equals(sourceType, "web") && !TextUtils.equals(sourceType, "gif") && !TextUtils.equals(sourceType, LiveAudienceAvatarConfig.V2)) {
            return false;
        }
        return true;
    }
}
