package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("business_account_friend_opt")
/* renamed from: X.019C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019C {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "business_account_friend_opt", 31744, false);
    }
}
