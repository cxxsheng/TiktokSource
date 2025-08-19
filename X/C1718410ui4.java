package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InputMenuStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ui4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718410ui4 {
    public static final boolean LIZ(Integer num, InputPanelParams inputPanelParams) {
        String localKV;
        Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
        InputMenuStyle inputMenuStyle = InputMenuStyle.SHOW_INPUT_NOT_EMOJI_VOICE;
        int style = inputMenuStyle.getStyle();
        if (num == null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(inputPanelParams.LIZ.getConversationId());
            Integer numValueOf = null;
            if (conversationLJII != null) {
                localKV = conversationLJII.getLocalKV("input_style");
            } else {
                localKV = null;
            }
            if (C1748690vUu.LIZ(localKV)) {
                if (localKV != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(localKV));
                }
                int style2 = inputMenuStyle.getStyle();
                if (numValueOf != null && numValueOf.intValue() == style2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (num.intValue() == style) {
            return true;
        }
        return false;
    }
}
