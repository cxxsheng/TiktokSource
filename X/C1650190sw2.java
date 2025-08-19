package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTabDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopicDataStore;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sw2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650190sw2 implements InterfaceC1650280swB, C07VH {
    public final GiftTabDataStore a;
    public final C1650180sw1 b;
    public final GiftTopicDataStore c;
    public final PropListService d;
    public final C1645770sou e;
    public final C1649250suW f;
    public final InterfaceC1642330sjM g;
    public final C1643860slp h;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0096  */
    @Override // X.InterfaceC1650280swB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void clickTab(int r21, int r22, java.util.Map<java.lang.String, java.lang.String> r23, int r24, long r25) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1650190sw2.clickTab(int, int, java.util.Map, int, long):void");
    }

    public C1650190sw2(GiftTabDataStore tabDataStore, GiftDialogStateDataStore giftDialogStateDataStore, C1650180sw1 propTipService, GiftTopicDataStore giftTopicDataStore, PropListService propListService, C1645770sou giftPanelLogService, DataCenter dataCenter, C1649250suW receiverService, InterfaceC1642330sjM roomDataService, C1643860slp topicRepo) {
        Intrinsics.checkNotNullParameter(tabDataStore, "tabDataStore");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(propTipService, "propTipService");
        Intrinsics.checkNotNullParameter(giftTopicDataStore, "giftTopicDataStore");
        Intrinsics.checkNotNullParameter(propListService, "propListService");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(topicRepo, "topicRepo");
        this.a = tabDataStore;
        this.b = propTipService;
        this.c = giftTopicDataStore;
        this.d = propListService;
        this.e = giftPanelLogService;
        this.f = receiverService;
        this.g = roomDataService;
        this.h = topicRepo;
    }
}
