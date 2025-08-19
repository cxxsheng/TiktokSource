package X;

import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultPerformanceOptFlavorService;
import com.ss.android.ugc.aweme.dpf.scenario.IMBlockOtherPageNitaViewTag;
import java.util.ArrayList;

/* renamed from: X.0jDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276760jDj extends AbstractC1268480j0N implements InterfaceC2248181CsH {
    public static final C1276760jDj a = new C1276760jDj();
    public static final String b = "IMScenario";
    public static long c;

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return b;
    }

    @Override // X.InterfaceC2248181CsH
    public final void LJIJ() {
        onEvent(b, 0, "onConversationEmojiPanelLaunch", null);
    }

    @Override // X.InterfaceC2248181CsH
    public final void LIZJ() {
        onEvent(b, 0, "onMessageStartScroll", null);
        LJJJIL().LJ("on_im_message_start_scroll", null);
    }

    @Override // X.InterfaceC2248181CsH
    public final void LJFF() {
        onEvent(b, 0, "onConversationLaunch", null);
        LJJJIL().LJ("on_im_conversation_launch", null);
    }

    @Override // X.InterfaceC2248181CsH
    public final void LJIIIIZZ() {
        onEvent(b, 0, "onConversationLaunchEnd", null);
        LJJJIL().LJ("on_im_conversation_launch_end", null);
    }

    @Override // X.InterfaceC2248181CsH
    public final void LJIILIIL() {
        onEvent(b, 0, "onLeaveChatRoom", null);
        LJJJIL().LJ("on_im_leave_chatroom", null);
    }

    @Override // X.InterfaceC2248181CsH
    public final void LJJI() {
        onEvent(b, 0, "onConversationStartScroll", null);
        LJJJIL().LJ("on_im_conversation_start_scroll", null);
    }

    @Override // X.InterfaceC2248181CsH
    public final void LJJII() {
        onEvent(b, 0, "onMessageEndScroll", null);
        LJJJIL().LJ("on_im_message_end_scroll", null);
    }

    @Override // X.InterfaceC2248181CsH
    public final void LJJIZ() {
        onEvent(b, 0, "onConversationEndScroll", null);
        LJJJIL().LJ("on_im_conversation_end_scroll", null);
    }

    @Override // X.InterfaceC2248181CsH
    public final void LJIIJJI() {
        ArrayList<AbstractC1268410j0G> arrayList = new ArrayList<>();
        DefaultPerformanceOptFlavorService.LJII().LIZJ(arrayList);
        LJJJI(arrayList);
        onEvent(b, 0, "onMessageLaunch", null);
        LJJJIL().LJ("on_im_message_launch", null);
        c = System.currentTimeMillis();
    }

    @Override // X.InterfaceC2248181CsH
    public final void LJJIJLIJ() {
        ArrayList arrayList = new ArrayList();
        if (((Boolean) IMBlockOtherPageNitaViewTag.LIZ.getValue()).booleanValue()) {
            C1276790jDm c1276790jDm = new C1276790jDm();
            c1276790jDm.LJ = true;
            arrayList.add(new C1276780jDl(c1276790jDm));
        }
        LJJJI(arrayList);
        long jCurrentTimeMillis = 0;
        if (c > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - c;
        }
        LJJJIL().LJ("on_im_message_left", null);
        onEvent(b, (int) (jCurrentTimeMillis / 1000), "onMessageLeft", null);
    }
}
