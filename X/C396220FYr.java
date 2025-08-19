package X;

import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396220FYr extends IMMobEvent {
    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent
    public final List<String> LJFF() {
        return CollectionsKt__CollectionsJVMKt.listOf("click_cell");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C396220FYr(String cid) {
        super("im_clear_chat_history_cell_click", "chat_setting", "click_cell");
        Intrinsics.checkNotNullParameter(cid, "cid");
        LJ(C1754270vdu.LIZIZ().LJFF(cid));
    }
}
