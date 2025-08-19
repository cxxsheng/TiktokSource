package X;

import com.bytedance.android.live.base.model.message.CombinedText;
import com.bytedance.android.live.base.model.message.ComboInfo;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rcs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599870rcs {
    public static final /* synthetic */ int LIZ = 0;

    public static Long LIZ(C1599860rcr userInfo) {
        CombinedText combinedText;
        ComboInfo comboInfo;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        INotifyEffectMessage iNotifyEffectMessage = userInfo.LJIJ;
        if (iNotifyEffectMessage != null && (combinedText = iNotifyEffectMessage.getCombinedText()) != null && (comboInfo = combinedText.getComboInfo()) != null) {
            return comboInfo.getComboSeq();
        }
        return null;
    }
}
