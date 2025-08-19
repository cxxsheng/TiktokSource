package X;

import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17CA, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17CA {
    public static final InterfaceC20910516lQ LIZ(C21034417Cx c21034417Cx) {
        IBattleDataSetting battleSetting;
        Intrinsics.checkNotNullParameter(c21034417Cx, "<this>");
        ILinkMicBattleMessage iLinkMicBattleMessage = c21034417Cx.LIZIZ;
        IBattleStatsMeta iBattleStatsMeta = c21034417Cx.LIZJ;
        if (iLinkMicBattleMessage != null) {
            IBattleMessageSetting battleSetting2 = iLinkMicBattleMessage.getBattleSetting();
            if (battleSetting2 == null) {
                return null;
            }
            return battleSetting2;
        }
        if (iBattleStatsMeta == null || (battleSetting = iBattleStatsMeta.getBattleSetting()) == null) {
            return null;
        }
        return battleSetting;
    }
}
