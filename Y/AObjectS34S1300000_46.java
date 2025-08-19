package Y;

import X.C0MRZ;
import X.C1754270vdu;
import X.C1AYK;
import X.C1AYN;
import X.C2185381AYb;
import X.C2185391AYc;
import X.C23435090c;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketChatViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public class AObjectS34S1300000_46 implements Observer {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS34S1300000_46 aObjectS34S1300000_46, Object obj) throws Resources.NotFoundException {
        String strLIZJ;
        RedPacketDetailResponse redPacketDetailResponse = (RedPacketDetailResponse) obj;
        ((LiveData) ((RedPacketChatViewModel) aObjectS34S1300000_46.l1).f.getValue()).removeObserver(aObjectS34S1300000_46);
        if (redPacketDetailResponse != null && redPacketDetailResponse.isValid()) {
            String conversationId = ((Message) aObjectS34S1300000_46.l3).getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C2185381AYb c2185381AYb = new C2185381AYb(conversationId, aObjectS34S1300000_46.s0);
            c2185381AYb.LIZLLL = (Message) aObjectS34S1300000_46.l3;
            c2185381AYb.LJ = redPacketDetailResponse;
            C2185391AYc.LIZ((FragmentActivity) aObjectS34S1300000_46.l2, c2185381AYb);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRedPacketDetail failed: ");
        sb.append(redPacketDetailResponse);
        C0MRZ.LIZIZ("RedPacketOpenUtils", StringBuilderCache.release(sb));
        if (redPacketDetailResponse == null || (strLIZJ = redPacketDetailResponse.getBizMsg()) == null || !(!StringsKt__StringsKt.isBlank(strLIZJ)) || strLIZJ == null) {
            strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f1147bb);
        }
        DuxToast.showText((FragmentActivity) aObjectS34S1300000_46.l2, strLIZJ);
    }

    public static final void onChanged$1(AObjectS34S1300000_46 aObjectS34S1300000_46, Object obj) throws Resources.NotFoundException {
        String string;
        BaseRedPacketContent baseRedPacketContent;
        String bizMsg;
        RedPacketInfoResponse redPacketInfoResponse = (RedPacketInfoResponse) obj;
        if (redPacketInfoResponse != null && redPacketInfoResponse.isValid()) {
            RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse.LJJLIIIJLLLLLLLZ();
            if (redPacketInfoLJJLIIIJLLLLLLLZ != null && redPacketInfoLJJLIIIJLLLLLLLZ.getRecvCardAction() == 1) {
                C1AYK.LIZLLL((FragmentActivity) aObjectS34S1300000_46.l1, (Message) aObjectS34S1300000_46.l2, aObjectS34S1300000_46.s0);
                return;
            }
            String conversationId = ((Message) aObjectS34S1300000_46.l2).getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C2185381AYb c2185381AYb = new C2185381AYb(conversationId, aObjectS34S1300000_46.s0);
            Message message = (Message) aObjectS34S1300000_46.l2;
            Object obj2 = aObjectS34S1300000_46.l3;
            c2185381AYb.LIZJ = redPacketInfoResponse;
            c2185381AYb.LIZLLL = message;
            c2185381AYb.LJFF = obj2;
            C2185391AYc.LIZ((FragmentActivity) aObjectS34S1300000_46.l1, c2185381AYb);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRedPacket failed: ");
        sb.append(redPacketInfoResponse);
        C0MRZ.LIZIZ("RedPacketOpenUtils", StringBuilderCache.release(sb));
        Integer numValueOf = null;
        if (redPacketInfoResponse != null && (bizMsg = redPacketInfoResponse.getBizMsg()) != null && bizMsg.length() != 0) {
            Intrinsics.checkNotNull(redPacketInfoResponse);
            string = redPacketInfoResponse.getBizMsg();
        } else {
            string = ((FragmentActivity) aObjectS34S1300000_46.l1).getResources().getString(R.string.__res_0x7f1147ba);
        }
        DmtToast.makeNeutralToast((FragmentActivity) aObjectS34S1300000_46.l1, string).show();
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL((Message) aObjectS34S1300000_46.l2, true);
        if (baseContentLJLIL instanceof BaseRedPacketContent) {
            baseRedPacketContent = (BaseRedPacketContent) baseContentLJLIL;
        } else {
            baseRedPacketContent = null;
        }
        Message message2 = (Message) aObjectS34S1300000_46.l2;
        if (baseRedPacketContent != null) {
            numValueOf = Integer.valueOf(baseRedPacketContent.getRedPacketType());
        }
        if (string == null) {
            string = "response isValid";
        }
        C1AYN.LJIIL(message2, numValueOf, string);
    }

    public AObjectS34S1300000_46(Object obj, Object obj2, String str, Object obj3, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
        this.l3 = obj3;
    }
}
