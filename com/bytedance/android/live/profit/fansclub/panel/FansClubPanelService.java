package com.bytedance.android.live.profit.fansclub.panel;

import X.C07VH;
import X.C17WM;
import X.C17WV;
import X.InterfaceC1644100smD;
import X.InterfaceC21084317Wc;
import X.InterfaceC957220auL;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS142S0101000_43;
import kotlin.jvm.internal.ALambdaS90S0201000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes39.dex */
public final class FansClubPanelService implements C07VH {
    public final C17WM a;
    public final InterfaceC1644100smD b;
    public boolean c;
    public final List<C17WV<?>> d;
    public final List<InterfaceC21084317Wc> e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c = true;
        ((ArrayList) this.d).clear();
    }

    public final void LIZ(InterfaceC21084317Wc filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        if (this.c) {
            return;
        }
        ((ArrayList) this.e).add(filter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC957220auL LIZIZ(FansClubEntranceParams params) {
        PaidInteractEntry paidInteractEntry;
        int iOrdinal;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJI) {
            paidInteractEntry = PaidInteractEntry.CONTROL_ENTRY_SUBSCRIBE;
        } else {
            paidInteractEntry = PaidInteractEntry.CONTROL_ENTRY_FANCLUB;
        }
        if (!this.b.oU0(paidInteractEntry)) {
            return null;
        }
        FansClubEntranceParams.Page page = params.LIZ;
        if (page == FansClubEntranceParams.Page.FansGroup) {
            iOrdinal = FansClubPanelTypes.Redirect.ordinal();
        } else if (!params.LIZIZ && this.a.LIZ(page) != null && ((Number) this.a.b.g.c).intValue() == 1) {
            iOrdinal = FansClubPanelTypes.Lynx.ordinal();
        } else {
            iOrdinal = FansClubPanelTypes.Web.ordinal();
        }
        return (InterfaceC957220auL) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.d), new ALambdaS142S0101000_43(iOrdinal, params, 3)), new ALambdaS90S0201000_43(iOrdinal, params, this, 1)));
    }

    public FansClubPanelService(C17WM lynxConfigService, InterfaceC1644100smD paidLiveService) {
        Intrinsics.checkNotNullParameter(lynxConfigService, "lynxConfigService");
        Intrinsics.checkNotNullParameter(paidLiveService, "paidLiveService");
        this.a = lynxConfigService;
        this.b = paidLiveService;
        this.d = new ArrayList();
        this.e = new ArrayList();
    }
}
