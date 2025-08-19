package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ved, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754720ved extends IMMobEvent {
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
        if (Intrinsics.areEqual(this.LIZIZ, "message")) {
            return CollectionsKt__CollectionsJVMKt.listOf("long_press");
        }
        return CollectionsKt__CollectionsKt.emptyList();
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
        this.LIZIZ = "folding_box";
        this.LIZJ = "long_press";
    }

    public final void LJIIIZ() {
        if (C1748690vUu.LIZ(this.LIZIZ)) {
            C559630LqQ.LJFF("chat mute illegal state already set", false, false, false, 14);
        }
        LJ(C1754270vdu.LIZIZ().LJII(this.LJI));
        this.LIZIZ = "message";
        this.LIZJ = "long_press";
    }

    public final void LJIIJ(boolean z) {
        String str;
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        LIZJ("to_status", str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1754720ved(String cid) {
        super("chat_mute_click", null, null, 6);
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
        LIZJ("group_user_cnt", "0");
        LIZJ("to_user_id", "0");
        LIZJ("group_category", "0");
        LIZJ("conversation_id", this.LJI);
        LIZJ("chat_type", "other_type");
        this.LJII = cellType;
    }

    public final void LJIIJJI(List list) {
        ArrayList arrayList;
        boolean z;
        String str;
        String str2 = null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((C1434605cj) obj).LIZIZ, ProfileManager.VERSION)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && arrayList.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && arrayList != null) {
            if (arrayList.size() == 2) {
                str = "only_important";
            } else {
                C1434605cj c1434605cj = (C1434605cj) CollectionsKt___CollectionsKt.first((List) arrayList);
                if (c1434605cj != null) {
                    str2 = c1434605cj.LIZ;
                }
                if (Intrinsics.areEqual(str2, "mentioned_by_user")) {
                    str = "only_at";
                } else {
                    str = "only_group_owner";
                }
            }
            LIZJ("to_status", str);
            return;
        }
        LIZJ("to_status", "off");
    }
}
