package X;

import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vbZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752820vbZ extends IMMobEvent {
    public final String LJI;
    public String LJII;

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf("to_status");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
    public final void report() {
        LIZJ("cell_type", this.LJII);
        super.report();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent
    public final List<String> LJFF() {
        if (Intrinsics.areEqual(this.LIZIZ, "chat")) {
            return CollectionsKt__CollectionsJVMKt.listOf("click_btn");
        }
        if (!Intrinsics.areEqual(this.LIZIZ, "message") && !Intrinsics.areEqual(this.LIZIZ, "message_service")) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf("long_press");
    }

    public final void LJII() {
        if (C1748690vUu.LIZ(this.LIZIZ)) {
            C559630LqQ.LJFF("chat mute illegal state already set", false, false, false, 14);
        }
        LJ(C1754270vdu.LIZIZ().LJFF(this.LJI));
        this.LIZIZ = "chat_setting";
        this.LIZJ = "click_btn";
    }

    public final void LJIIIIZZ() {
        if (C1748690vUu.LIZ(this.LIZIZ)) {
            C559630LqQ.LJFF("chat mute illegal state already set", false, false, false, 14);
        }
        LJ(C1754270vdu.LIZIZ().LJII(this.LJI));
        this.LIZIZ = "message";
        this.LIZJ = "long_press";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1752820vbZ(String cid) {
        super("chat_top_click", null, null, 6);
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LJI = cid;
        this.LJII = "chat";
    }

    public final void LJI(String cellType) {
        Intrinsics.checkNotNullParameter(cellType, "cellType");
        if (C1748690vUu.LIZ(this.LIZIZ)) {
            C559630LqQ.LJFF("chat mute illegal state already set", false, false, false, 14);
        }
        this.LIZIZ = "message";
        this.LIZJ = "long_press";
        LIZJ("conversation_id", this.LJI);
        LIZJ("group_user_cnt", "0");
        LIZJ("to_user_id", "0");
        LIZJ("group_category", "0");
        LIZJ("chat_type", "other_type");
        this.LJII = cellType;
    }
}
