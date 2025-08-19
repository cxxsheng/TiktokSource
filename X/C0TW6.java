package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TW6, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TW6 {
    public static final boolean LIZ(EffectPointModel effectPointModel) {
        if (!Intrinsics.areEqual(effectPointModel.getKey(), ProfileManager.VERSION) && !Intrinsics.areEqual(effectPointModel.getKey(), "2") && !Intrinsics.areEqual(effectPointModel.getKey(), "3")) {
            return false;
        }
        return true;
    }
}
