package X;

import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MPD, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MPD extends C0MPC {
    public static final C0MPD LIZIZ = new C0MPD();

    public final List<ConversationCoreInfo> LIZ(String str) {
        return C20433614qh.LJIIIIZZ().x1(str);
    }

    public final List<Member> LIZIZ(List<String> uidList) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        List<Member> listLLILLIZIL = C20433614qh.LJ().LLILLIZIL(uidList);
        Intrinsics.checkNotNullExpressionValue(listLLILLIZIL, "queryGroupMembersByUidFromDb(...)");
        return listLLILLIZIL;
    }
}
