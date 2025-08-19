package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;

@ABKey("share_message_limit_count")
/* renamed from: X.01Tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C382801Tz {
    @JvmStatic
    public static final int LIZ() {
        int intValue = ABManager.getInstance().getIntValue(true, "share_message_limit_count", 31744, 25);
        CrashlyticsWrapper.log("ShareMessageLimitCountExp", "limit type " + intValue);
        return intValue;
    }
}
