package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_ai_query_style")
/* renamed from: X.01I3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01I3 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "search_ai_query_style", 31744, "blue_bubble");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return Intrinsics.areEqual(MiPushMessage.KEY_TITLE, stringValue);
    }
}
