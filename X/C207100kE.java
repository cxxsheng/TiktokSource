package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_pre_publish_end_h")
/* renamed from: X.00kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C207100kE {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "enable_pre_publish_end_h", 31744, 0);
    }
}
