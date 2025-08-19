package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("live_guide_anim_opt")
/* renamed from: X.0ZxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920570ZxE {

    @Group(isDefault = true, value = "本地配置")
    public static final C920640ZxL LIZ = new C920640ZxL();

    @JvmStatic
    public static final C920640ZxL LIZ() {
        C920640ZxL c920640ZxL = (C920640ZxL) ABManager.getInstance().getValueSafely(true, "live_guide_anim_opt", 31744, C920640ZxL.class, LIZ);
        if (c920640ZxL == null) {
            return new C920640ZxL();
        }
        return c920640ZxL;
    }
}
