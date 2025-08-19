package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C573750MVm extends C577040MdP<TextContent> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C0MW4(injectionAware, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573750MVm(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static boolean LJIILJJIL(Message message) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() != 7 || (baseContent = (BaseContent) CommonExtKt.LJJJZ(message, TextContent.class, true)) == null || baseContent.getType() != 715) {
            return false;
        }
        return true;
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Map<String, String> ext;
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 52) {
            return true;
        }
        if (!C1717240ugB.LIZIZ(eachMsg) && !C1717240ugB.LJ(eachMsg) && !C1717240ugB.LJI(eachMsg) && ((!ConversationExtKt.LLJJIJIL(C1723450uqC.LIZ().LJII(eachMsg.getConversationId())) || eachMsg.getMsgType() != 7 || (ext = eachMsg.getExt()) == null || ext.get("a:is_from_robot") == null || (baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, TextContent.class, true)) == null || (baseContent.getType() != 714 && baseContent.getType() != 712 && baseContent.getType() != 775 && baseContent.getType() != 715)) && !C1717240ugB.LIZLLL(eachMsg))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573750MVm(Message msg, TextContent textContent) {
        super(msg, textContent);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
