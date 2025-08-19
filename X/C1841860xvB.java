package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841860xvB extends IMMobEvent {
    public final InterfaceC1844650xzg LJI;
    public final String LJII;

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
    public final List<InterfaceC1727360uwV> LIZ() {
        final InterfaceC1844650xzg interfaceC1844650xzg = this.LJI;
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1727340uwT(interfaceC1844650xzg) { // from class: X.0xzf
            public final InterfaceC1844650xzg LIZ;

            {
                Intrinsics.checkNotNullParameter(interfaceC1844650xzg, "pickerLogic");
                this.LIZ = interfaceC1844650xzg;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                String str;
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("inspire_friends_show", String.valueOf(this.LIZ.LJIIJ()));
                pairArr[1] = TuplesKt.to("inspire_friends_pick", String.valueOf(this.LIZ.LJIIJJI()));
                pairArr[2] = TuplesKt.to("no_inspire_friends_pick", String.valueOf(this.LIZ.LJIIIIZZ()));
                if (this.LIZ.LJIIIZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[3] = TuplesKt.to("is_inspire", str);
                return MapsKt__MapsKt.mapOf(pairArr);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
    public final void report() {
        LIZJ("action_type", this.LJII);
        super.report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1841860xvB(InterfaceC1844650xzg pickerLogic, String actionType) {
        super("inspire_group_create_panel", "message", "message_page_inspire_group");
        Intrinsics.checkNotNullParameter(pickerLogic, "pickerLogic");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LJI = pickerLogic;
        this.LJII = actionType;
    }
}
