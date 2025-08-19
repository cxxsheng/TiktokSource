package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("force_use_nle_template")
/* renamed from: X.0Gdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424470Gdu {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "force_use_nle_template", 31744, false);
    }
}
