package X;

import com.bytedance.android.livesdk.config.LIVE_USERCENTER_BLOCK_LIST;
import com.bytedance.android.livesdk.config.LIVE_USERCENTER_CHANGE_ACCOUNT_TRACE_ENABLE;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08CE, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CE {
    @JvmStatic
    public static C1484470ock LIZ(String str) {
        if (!LIVE_USERCENTER_CHANGE_ACCOUNT_TRACE_ENABLE.INSTANCE.getValue().booleanValue()) {
            return null;
        }
        List<? extends String> value = LIVE_USERCENTER_BLOCK_LIST.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (CollectionsKt___CollectionsKt.contains(value, str)) {
            return null;
        }
        return new C1484470ock(str);
    }
}
