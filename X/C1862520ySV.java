package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMCellHintDividerColorSettings;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ySV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862520ySV implements InterfaceC1863000yTH {
    @Override // X.InterfaceC1863000yTH
    public final List<Integer> LIZ() {
        return null;
    }

    @Override // X.InterfaceC1863000yTH
    public final int LIZLLL() {
        return 15;
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZIZ(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
    }

    @Override // X.InterfaceC1863000yTH
    public final boolean LJ(InterfaceC1862950yTC hintContext, C1862060yRl outResult) {
        Pair<CharSequence, Integer> pairLIZ;
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        Conversation conversation = hintContext.getConversation();
        Message lastMessage = conversation.getLastMessage();
        if (lastMessage == null) {
            return true;
        }
        Gson gson = C1743770vMy.LIZ;
        if (C1743770vMy.LJFF(conversation) <= lastMessage.getCreatedAt() || C1838840xqJ.LIZIZ.LIZJ().LIZIZ(conversation.getConversationId()) || (pairLIZ = C1743770vMy.LIZIZ.LIZ(conversation)) == null || pairLIZ.getFirst().length() == 0) {
            return true;
        }
        Pattern pattern = C1860740yPd.LIZ;
        List listLIZIZ = C1860740yPd.LIZIZ(hintContext.getContext(), pairLIZ.getFirst(), 0);
        outResult.LIZ.append(pairLIZ.getFirst());
        outResult.LIZIZ.addAll(listLIZIZ);
        if (((Boolean) IMCellHintDividerColorSettings.LIZ.getValue()).booleanValue() && pairLIZ.getSecond().intValue() > 0) {
            List<AbstractC1860890yPs> list = outResult.LIZIZ;
            int iIntValue = pairLIZ.getSecond().intValue();
            int iIntValue2 = pairLIZ.getSecond().intValue() + 1;
            Context contextLJ = C1740710vI2.LJ();
            if (contextLJ == null) {
                contextLJ = C1740710vI2.LIZJ();
            }
            list.add(new C1863050yTM(iIntValue, iIntValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLJ, R.color.__res_0x7f0600f3)));
        }
        return false;
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZJ(InterfaceC1862950yTC interfaceC1862950yTC, InterfaceC1863000yTH interfaceC1863000yTH, C1862060yRl c1862060yRl) {
        C1862780ySv.LIZIZ(interfaceC1862950yTC, c1862060yRl, interfaceC1863000yTH);
    }
}
