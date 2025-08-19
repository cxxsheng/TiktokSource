package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712110uXu extends AbstractC1712090uXs {
    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(CollectionsKt__CollectionsKt.emptyList());
        arrayList.add("button_list");
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
    public final List<InterfaceC1727360uwV> LIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1727340uwT[]{new C1712140uXx(this.LJI), new C1711810uXQ(this.LJI), new C1711760uXL(C1723450uqC.LIZ().LJII(this.LJI.getConversationId()))});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1712110uXu(Message msg, SessionInfo sessionInfo) {
        super("long_press_message_show", null, sessionInfo, msg);
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
