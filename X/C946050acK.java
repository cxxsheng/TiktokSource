package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBroadcastConfig;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0acK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946050acK {
    public static String LIZIZ(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String str = user.baseProfileInfo.signature;
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            return StringsKt__StringsJVMKt.replace$default(str, "\n", " ", false, 4, (Object) null);
        }
        return null;
    }

    public static String LIZ(NewProfileUser user) {
        boolean z;
        IBroadcastConfig iBroadcastConfig;
        String scheduledTimeText;
        Intrinsics.checkNotNullParameter(user, "user");
        IBroadcastConfig iBroadcastConfig2 = user.anchorLiveConfig;
        if (iBroadcastConfig2 != null && iBroadcastConfig2.getScheduledMasterSwitch() == 1) {
            z = true;
        } else {
            z = false;
        }
        String scheduledTimeText2 = null;
        if (!z || (iBroadcastConfig = user.anchorLiveConfig) == null || (scheduledTimeText = iBroadcastConfig.getScheduledTimeText()) == null || scheduledTimeText.length() <= 0) {
            return null;
        }
        Object[] objArr = new Object[1];
        IBroadcastConfig iBroadcastConfig3 = user.anchorLiveConfig;
        if (iBroadcastConfig3 != null) {
            scheduledTimeText2 = iBroadcastConfig3.getScheduledTimeText();
        }
        objArr[0] = scheduledTimeText2;
        return C1621630sBy.LJJIIJ(R.string.__res_0x7f11a79d, objArr);
    }
}
