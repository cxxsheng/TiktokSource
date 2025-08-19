package X;

import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayDialogUIStyle;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.06kR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1737206kR extends AbstractC1711206gF {
    public int LJIILL() {
        int i = C1737106kQ.LIZ[LJIILLIIL().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return -2;
                }
                throw new NoWhenBranchMatchedException();
            }
            return UtilityKotlinExtentionsKt.LIZJ(375);
        }
        return UtilityKotlinExtentionsKt.LIZJ(375);
    }

    public ReplayDialogUIStyle LJIILLIIL() {
        if (LJII() || (LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && LIZIZ())) {
            return ReplayDialogUIStyle.RightBottomStyle;
        }
        if (LJ()) {
            return ReplayDialogUIStyle.RightStyle;
        }
        return ReplayDialogUIStyle.BottomStyle;
    }
}
