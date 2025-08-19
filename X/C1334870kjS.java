package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("trends_detail_header_new_ui_experiment")
/* renamed from: X.0kjS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334870kjS {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "trends_detail_header_new_ui_experiment", 31744, false);
    }
}
