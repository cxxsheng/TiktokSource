package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.PeriodPushFreqCtrl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1Cq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246851Cq8 implements InterfaceC2246871CqA {
    public static final C2246851Cq8 LIZ;
    public static final List<InterfaceC2246871CqA> LIZIZ;

    @Override // X.InterfaceC2246871CqA
    public final void LIZJ() {
        Iterator<T> it = LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC2246871CqA) it.next()).LIZJ();
        }
    }

    static {
        long jLIZJ;
        int iLIZ;
        C2246851Cq8 c2246851Cq8 = new C2246851Cq8();
        LIZ = c2246851Cq8;
        EventBusWrapper.register(c2246851Cq8);
        PeriodPushFreqCtrl[] periodPushFreqCtrlArr = new PeriodPushFreqCtrl[2];
        C2246861Cq9 c2246861Cq9 = C2246881CqB.LIZ;
        long jLIZLLL = 0;
        if (c2246861Cq9 != null) {
            jLIZJ = c2246861Cq9.LIZJ();
        } else {
            jLIZJ = 0;
        }
        int iLIZIZ = 0;
        if (c2246861Cq9 != null) {
            iLIZ = c2246861Cq9.LIZ();
        } else {
            iLIZ = 0;
        }
        periodPushFreqCtrlArr[0] = new PeriodPushFreqCtrl(jLIZJ, iLIZ, "small");
        if (c2246861Cq9 != null) {
            jLIZLLL = c2246861Cq9.LIZLLL();
            iLIZIZ = c2246861Cq9.LIZIZ();
        }
        periodPushFreqCtrlArr[1] = new PeriodPushFreqCtrl(jLIZLLL, iLIZIZ, "large");
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) periodPushFreqCtrlArr);
    }

    public static boolean LIZLLL(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null || !conversationLJII.isGroupChat()) {
            return false;
        }
        if (!ConversationExtKt.LLILZ(conversationLJII) && !ConversationExtKt.LLF(conversationLJII)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2246871CqA
    public final void LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (LIZLLL(conversationId)) {
            Iterator<T> it = LIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC2246871CqA) it.next()).LIZ(message);
            }
        }
    }

    @Override // X.InterfaceC2246871CqA
    public final boolean LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (LIZLLL(conversationId)) {
            List<InterfaceC2246871CqA> list = LIZIZ;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((InterfaceC2246871CqA) it.next()).LIZIZ(message)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onEnterChatRoom(C1728060uxd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LIZLLL(event.LIZ)) {
            LIZJ();
            IMModuleTag iMModuleTag = IMModuleTag.INNER_PUSH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clear push record when onEnterChatRoom: ");
            sb.append(event.LIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
    }
}
