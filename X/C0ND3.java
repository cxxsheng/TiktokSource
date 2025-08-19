package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("mall_render_strategy")
/* renamed from: X.0ND3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ND3 {
    public static final C0ND3 LIZ = new C0ND3();

    public static int LIZ() {
        return ABManager.getInstance().getIntValue(true, "mall_render_strategy", 31744, 0);
    }
}
