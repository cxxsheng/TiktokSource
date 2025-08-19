package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.utils.report.DeleteFrom;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712100uXt extends AbstractC1712090uXs {
    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
    public final List<InterfaceC1727360uwV> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C1712140uXx(this.LJI));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1712100uXt(DeleteFrom deleteFrom, SessionInfo sessionInfo, Message msg) {
        super("delete_message", deleteFrom.getValue(), sessionInfo, msg);
        Intrinsics.checkNotNullParameter(deleteFrom, "deleteFrom");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
