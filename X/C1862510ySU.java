package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0ySU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862510ySU implements InterfaceC1863000yTH {
    @Override // X.InterfaceC1863000yTH
    public final List<Integer> LIZ() {
        return null;
    }

    @Override // X.InterfaceC1863000yTH
    public final int LIZLLL() {
        return 4;
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZIZ(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
    }

    @Override // X.InterfaceC1863000yTH
    public final boolean LJ(InterfaceC1862950yTC hintContext, C1862060yRl outResult) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        if (C1711230uWU.LIZLLL(hintContext.getConversation().getMember())) {
            return true;
        }
        Conversation conversation = hintContext.getConversation();
        if (!ConversationExtKt.LJLJLLL(conversation) && TextUtils.isEmpty(conversation.getDraftContent())) {
            string = "";
        } else {
            string = C1717120ufz.LIZ(conversation.getDraftContent()).LIZ.toString();
            conversation.getDraftTime();
        }
        if (string.length() == 0) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f112647));
        sb.append("] ");
        C1863050yTM c1863050yTM = new C1863050yTM(0, sb.length(), C1862780ySv.LIZ(this, conversation));
        c1863050yTM.LJ(true);
        outResult.LIZIZ.add(c1863050yTM);
        if (!TextUtils.isEmpty(string)) {
            string2 = new Regex("\n").replace(new Regex("\r").replace(string, " "), " ");
        } else {
            string2 = null;
        }
        if (!TextUtils.isEmpty(string2)) {
            Intrinsics.checkNotNull(string2);
            if (string2.length() > 100) {
                string2 = string2.subSequence(0, 100).toString();
            }
        }
        sb.append((CharSequence) string2);
        String string3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        Pattern pattern = C1860740yPd.LIZ;
        outResult.LIZIZ.addAll(C1860740yPd.LIZIZ(hintContext.getContext(), string3, 0));
        outResult.LIZ.append(string3);
        return false;
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZJ(InterfaceC1862950yTC interfaceC1862950yTC, InterfaceC1863000yTH interfaceC1863000yTH, C1862060yRl c1862060yRl) {
        C1862780ySv.LIZIZ(interfaceC1862950yTC, c1862060yRl, interfaceC1863000yTH);
    }
}
