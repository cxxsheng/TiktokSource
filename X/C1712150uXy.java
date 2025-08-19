package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickWindowManagerNew;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.view.ImAutoLayerTabLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportExperiment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712150uXy {
    public final ImAutoLayerTabLayout LIZ;
    public final InterfaceC1702370uIC LIZIZ;
    public List<? extends LongClickFuncBtn> LIZJ;
    public Message LIZLLL;
    public InterfaceC1709710uU2 LJ;
    public SessionInfo LJFF;
    public BaseContent LJI;
    public int LJII;

    public final String LIZ() {
        StringBuilder sb = new StringBuilder();
        int size = this.LIZJ.size();
        for (int i = 0; i < size; i++) {
            LongClickFuncBtn longClickFuncBtn = this.LIZJ.get(i);
            String strLJI = longClickFuncBtn.LJI();
            if (strLJI.length() != 0 && longClickFuncBtn.LJ()) {
                if (sb.length() > 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(strLJI);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C1712150uXy(ImAutoLayerTabLayout viewGroup, LongClickWindowManagerNew longClickWindowManager) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(longClickWindowManager, "longClickWindowManager");
        this.LIZ = viewGroup;
        this.LIZIZ = longClickWindowManager;
        this.LIZJ = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LIZIZ(String str, boolean z) {
        String strLJI;
        String str2;
        String strLJJJJ;
        String strLJJLIIIJLLLLLLLZ;
        String strLJJJI;
        BaseContent baseContent = this.LJI;
        if (baseContent != null) {
            strLJI = C1724700usD.LJI(baseContent);
        } else {
            strLJI = null;
        }
        Message message = this.LIZLLL;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        Map mapLJFF = C576790Md0.LJFF(message);
        if (mapLJFF == null) {
            mapLJFF = new HashMap();
        }
        String str3 = ProfileManager.VERSION;
        if (z) {
            mapLJFF.put("is_red_dot", ProfileManager.VERSION);
        } else {
            mapLJFF.put("is_red_dot", "0");
        }
        Message message2 = this.LIZLLL;
        if (message2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message2 = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message2.getConversationId());
        Message message3 = this.LIZLLL;
        if (message3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message3 = null;
        }
        String strLIZ = C1712160uXz.LIZ(message3);
        Message message4 = this.LIZLLL;
        if (message4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message4 = null;
        }
        String strLIZ2 = C1712170uY0.LIZ(message4);
        Message message5 = this.LIZLLL;
        if (message5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message5 = null;
        }
        boolean zLIZJ = C539450Kyy.LIZJ(message5);
        Message message6 = this.LIZLLL;
        if (message6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message6 = null;
        }
        String conversationId = message6.getConversationId();
        Message message7 = this.LIZLLL;
        if (message7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message7 = null;
        }
        if (MsgExtKt.LIZIZ(message7)) {
            str2 = "chat_history";
        } else {
            str2 = "chat";
        }
        if (conversationLJII != null) {
            strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
            strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
            strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
        } else {
            strLJJJJ = null;
            strLJJLIIIJLLLLLLLZ = null;
            strLJJJI = null;
        }
        C1854550yFe.LJLJLLL(str, "click", zLIZJ, strLIZ, strLIZ2, "", conversationId, str2, strLJI, strLJJJJ, strLJJLIIIJLLLLLLLZ, strLJJJI, mapLJFF);
        SessionInfo sessionInfo = this.LJFF;
        if (ImAbNewReportExperiment.LIZ() && sessionInfo != null) {
            Message message8 = this.LIZLLL;
            if (message8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message8 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click_");
            sb.append(str);
            C1712120uXv c1712120uXv = new C1712120uXv(message8, sessionInfo, StringBuilderCache.release(sb));
            if (!z) {
                str3 = "0";
            }
            c1712120uXv.LIZJ("is_red_dot", str3);
            c1712120uXv.report();
        }
    }
}
