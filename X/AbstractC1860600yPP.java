package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.abtest.ImChatTabGreetPriorityExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImFoldedBoxExp;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1860600yPP {
    public final Conversation LIZ;
    public C1758880vlL LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public C1859540yNh LJ;
    public WeakReference<InterfaceC1860920yPv> LJFF;
    public final boolean LJI;
    public final C1860750yPe LJII;
    public C1860800yPj LJIIIIZZ;

    public abstract C1859540yNh LIZ();

    public abstract AppImageUri LIZLLL();

    public abstract FastMediaState LJI();

    public abstract String LJII();

    public abstract String LJIIIIZZ();

    public abstract String LJIIIZ();

    public abstract UnreadState LJIIJ();

    public abstract AbstractC1860600yPP LJIIJJI(int i);

    public final C1859540yNh LJ() {
        C1859540yNh c1859540yNh = this.LJ;
        if (c1859540yNh == null) {
            C1859540yNh c1859540yNhLIZ = LIZ();
            this.LJ = c1859540yNhLIZ;
            return c1859540yNhLIZ;
        }
        return c1859540yNh;
    }

    public String LIZIZ() {
        List<Integer> listLIZJ;
        String strLIZIZ;
        Integer num;
        C1859540yNh c1859540yNh = this.LJ;
        if (c1859540yNh != null) {
            listLIZJ = c1859540yNh.LIZJ();
        } else {
            listLIZJ = null;
        }
        if (!IMMsgTabUIOptExp.LIZ() && listLIZJ != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) != null) {
            if (SessionHintGenerator.LIZLLL.contains(Integer.valueOf(num.intValue()))) {
                return null;
            }
        }
        Conversation conversation = this.LIZ;
        C1859540yNh c1859540yNh2 = this.LJ;
        if (c1859540yNh2 == null || (strLIZIZ = c1859540yNh2.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        return C1859550yNi.LJ(conversation, strLIZIZ);
    }

    public final String LJFF() {
        if (!C231600oB.LIZ) {
            return null;
        }
        String strLIZIZ = ImSceneSayHelloHelper.LIZIZ(this.LIZ.getConversationId());
        if (C1860610yPQ.LJ(this.LIZ.getConversationId()) && ImChatTabGreetPriorityExp.LIZJ()) {
            return C1860610yPQ.LIZJ();
        }
        if (!TextUtils.isEmpty(strLIZIZ)) {
            return strLIZIZ;
        }
        if (!C1860610yPQ.LJ(this.LIZ.getConversationId())) {
            return null;
        }
        return C1860610yPQ.LIZJ();
    }

    public final void LIZJ(UnreadState unreadState) {
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(unreadState, "unreadState");
        if (unreadState.LIZJ() == UnreadState.UnreadStyle.Number) {
            iLIZLLL = unreadState.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Conversation conversation = this.LIZ;
        c20433414qfLIZ.getClass();
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C20433614qh.LJ().e1(conversation, iLIZLLL);
    }

    public AbstractC1860600yPP(Conversation conversation) {
        boolean z;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.LIZ = conversation;
        boolean z2 = true;
        if (conversation.isGroupChat() && conversation.isFolded()) {
            z = false;
        } else {
            z = true;
        }
        this.LIZIZ = new C1758880vlL(0, z, 1);
        if (!conversation.isMute() && (!conversation.isFolded() || !ABImFoldedBoxExp.enableGroupType(conversation))) {
            z2 = false;
        }
        this.LJI = z2;
        this.LJII = C1859550yNi.LJII(conversation.isStickTop());
    }
}
