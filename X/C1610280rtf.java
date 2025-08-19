package X;

import com.bytedance.android.livesdk.config.LIVE_DOUYIN_ECOM_INTERACT_DEGRADE_CONFIG;
import com.bytedance.android.livesdk.config.interact.EcomInteractDegradeConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rtf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610280rtf {
    public static final EcomInteractDegradeConfig LIZ;

    static {
        EcomInteractDegradeConfig value = LIVE_DOUYIN_ECOM_INTERACT_DEGRADE_CONFIG.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value;
    }
}
