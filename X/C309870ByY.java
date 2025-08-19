package X;

import Y.AObjectS146S0100000_6;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ByY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309870ByY extends C0CHT {
    public final DataCenter LIZIZ;
    public Boolean LIZJ;
    public final AObjectS146S0100000_6 LIZLLL;

    @Override // X.C0CHM
    public final void LIZIZ() {
        this.LIZIZ.observe("data_big_party_support_send_gift_to_linker", this.LIZLLL);
    }

    @Override // X.C0CHM
    public final void detach() {
        this.LIZIZ.removeObserver("data_big_party_support_send_gift_to_linker", this.LIZLLL);
    }

    public C309870ByY(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZIZ = dataCenter;
        this.LIZJ = (Boolean) dataCenter.get("data_big_party_support_send_gift_to_linker", (String) Boolean.FALSE);
        this.LIZLLL = new AObjectS146S0100000_6(this, 32);
    }

    @Override // X.C0CHT, X.C0CHM
    public final C315210CHc LIZ(List<C0CI6> oldMergeDataList) {
        C0CI6 c0ci6LIZ;
        String idString;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        boolean z = false;
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            if (Intrinsics.areEqual(Boolean.valueOf(c0ci62.LIZ.isOpenSendGift()), this.LIZJ)) {
                c0ci6LIZ = c0ci62;
            } else {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridgeCopy = ILinkPlayerInfoBridgeKt.copy(c0ci62.LIZ);
                Boolean mIsSupportSendGift = this.LIZJ;
                Intrinsics.checkNotNullExpressionValue(mIsSupportSendGift, "mIsSupportSendGift");
                iLinkPlayerInfoBridgeCopy.setOpenSendGift(mIsSupportSendGift.booleanValue());
                c0ci6LIZ = C0CI6.LIZ(c0ci62, iLinkPlayerInfoBridgeCopy, null, null, null, 14);
                z = true;
            }
            IBaseUser user = c0ci6LIZ.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci62) {
                c0ci6 = c0ci6LIZ;
            }
            arrayList.add(c0ci6LIZ);
        }
        return new C315210CHc(z, arrayList, c0ci6);
    }
}
