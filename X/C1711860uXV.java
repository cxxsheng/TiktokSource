package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.publish.ActionType;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711860uXV extends IMMobEvent {
    public final SessionInfo LJI;
    public final List<Message> LJII;
    public long LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "entrance_from", "msg_cnt"});
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
    public final List<InterfaceC1727360uwV> LIZ() {
        SessionInfo sessionInfo = this.LJI;
        if (sessionInfo != null && sessionInfo.isSingleChat()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new C1711850uXU(this.LJI.getConversationId()));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LJI() {
        LIZJ("duration", String.valueOf(System.currentTimeMillis() - this.LJIIIIZZ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1711860uXV(int i, SessionInfo sessionInfo, Integer num, String enterFrom, String entranceFrom, List list) {
        String str;
        String string;
        super("im_message_publish_generate_video_response", enterFrom, null);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        this.LJI = sessionInfo;
        this.LJII = list;
        if (sessionInfo != null) {
            LJ(new C1711820uXR(sessionInfo));
        }
        LIZJ("msg_cnt", String.valueOf(i));
        LIZJ("entrance_from", entranceFrom);
        ActionType actionType = ActionType.PET_AI;
        int value = actionType.getValue();
        String str2 = ProfileManager.VERSION;
        if (num == null || num.intValue() != value) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LIZJ("is_pet_ai_msg_publish", str);
        int value2 = actionType.getValue();
        if (num != null && num.intValue() == value2) {
            if (list != null) {
                int i2 = 0;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (C1709040uSx.LJIILL((Message) it.next()) && (i2 = i2 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                string = Integer.valueOf(i2).toString();
            } else {
                string = null;
            }
            LIZJ("pet_ai_msg_cnt", string);
            InterfaceC1703370uJo interfaceC1703370uJoLIZIZ = C1719990ukc.LIZIZ.LIZIZ();
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SessionInfo sessionInfo2 = this.LJI;
            LIZJ("is_open_pet_ai", interfaceC1703370uJoLIZIZ.LIZLLL(c20433414qfLIZ.LJII(sessionInfo2 != null ? sessionInfo2.getConversationId() : null)) ? str2 : "0");
        }
    }
}
