package X;

import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396200FYp extends IMMobEvent {
    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent
    public final List<String> LJFF() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"click_confirm_clear", "click_cancel_clear"});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C396200FYp(String cid, String enterMethod) {
        super("im_clear_chat_history_confirm_click", "chat_setting", enterMethod);
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LJ(C1754270vdu.LIZIZ().LJFF(cid));
    }
}
