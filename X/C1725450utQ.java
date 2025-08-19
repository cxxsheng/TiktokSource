package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.exp.IMTickleExpGroup;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.tickle.TickleMessageInfoKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS159S1100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0utQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725450utQ {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(Message message) {
        String str;
        TickleMessageInfo tickleMessageInfoTickleInfo = TickleMessageInfoKt.tickleInfo(message);
        if (tickleMessageInfoTickleInfo != null) {
            String sender = tickleMessageInfoTickleInfo.getSender();
            String receiver = tickleMessageInfoTickleInfo.getReceiver();
            String strLIZ = C0FQE.LIZ();
            String str2 = message.getExt().get("a:tickle_type");
            if (!Intrinsics.areEqual(str2, ProfileManager.VERSION) && !Intrinsics.areEqual(str2, "2")) {
                if (Intrinsics.areEqual(strLIZ, receiver) && Intrinsics.areEqual(strLIZ, sender)) {
                    str = "self";
                } else if (Intrinsics.areEqual(strLIZ, sender)) {
                    str = "sender";
                } else if (Intrinsics.areEqual(strLIZ, receiver)) {
                    str = "acceptor";
                } else {
                    str = "other";
                }
            } else {
                str = "ai_pet";
            }
            return MapsKt__MapsKt.mapOf(TuplesKt.to("user_type", str), TuplesKt.to("exp_group", IMTickleExpGroup.LIZ()));
        }
        return new LinkedHashMap();
    }

    public static void LIZIZ(SessionInfo sessionInfo, String tickleType) {
        Intrinsics.checkNotNullParameter(tickleType, "tickleType");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        C20553215Nv.LIZIZ.LJIJJLI().LJIIL(sessionInfo.getConversationId(), new ALambdaS159S1100000_34(tickleType, sessionInfo, 8));
    }

    public static void LIZLLL(String str, String str2, String str3) {
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str2);
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_method", str3);
        c1849320y7D.LJJIFFI("exp_group", IMTickleExpGroup.LIZ());
        c1849320y7D.LJJIFFI("action_type", str);
        C561100Lsn.LIZ(c1849320y7D, "tanyitan_authority_panel");
    }

    public static void LIZJ(String str, String str2, String str3, boolean z) {
        String str4;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, str2);
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_method", str3);
        c1849320y7D.LJJIFFI("exp_group", IMTickleExpGroup.LIZ());
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        c1849320y7D.LJJIFFI("success", str4);
        List listLJIIL = EmojiViewHelper.LJIIL(null, str, null);
        Intrinsics.checkNotNullExpressionValue(listLJIIL, "getValidEmojisStr(...)");
        c1849320y7D.LJJIFFI("emoji_list", CollectionsKt___CollectionsKt.joinToString$default(listLJIIL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        C561100Lsn.LIZ(c1849320y7D, "tanyitan_setting_page_click");
    }
}
