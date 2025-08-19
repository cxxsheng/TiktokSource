package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.interact.data.LinkmicAIGuestType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304640Bq7 {
    public static final boolean LIZ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
        if (iLinkPlayerInfoBridge.getAiGuestType() > LinkmicAIGuestType.None.ordinal()) {
            return true;
        }
        return false;
    }
}
