package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.TrayPostEffect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADR {
    public static final boolean LIZ(TrayPostEffect trayPostEffect) {
        IImageModel postEffectImg;
        Intrinsics.checkNotNullParameter(trayPostEffect, "<this>");
        if (trayPostEffect.getPostEffectSource() == 0 || (postEffectImg = trayPostEffect.getPostEffectImg()) == null || !(!postEffectImg.getUrls().isEmpty())) {
            return false;
        }
        return true;
    }
}
