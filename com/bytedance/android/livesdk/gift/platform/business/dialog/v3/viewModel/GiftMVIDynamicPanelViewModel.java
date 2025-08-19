package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC21113517d4;
import X.C07VH;
import X.C1643770slg;
import X.C1646760sqV;
import X.C1647430sra;
import X.C1649250suW;
import X.C1650010svk;
import X.C1651030sxO;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.C21196417qR;
import X.C21200317r4;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDefaultLocationInfoDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftMVICarnivalDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftOperationDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftScrollDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTabDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopicDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDynamicPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopVisibleChanged;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTopViewSource;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListRepository;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMostlyUsedDataStore;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMonitorService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS1017S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIDynamicPanelViewModel extends AbstractC21113517d4<GiftPanelState, GiftDynamicPanelState, GiftAction> implements C07VH {
    public final C1649250suW A;
    public final C1647430sra B;
    public final C1651030sxO C;
    public final GiftListSortDataStore D;
    public final GiftMVICarnivalDataStore E;
    public final GiftListPanelRepository F;
    public final GiftPanelMonitorService G;
    public final GiftOperationDataStore H;
    public final GiftTopicDataStore I;

    /* renamed from: J, reason: collision with root package name */
    public final GiftScrollDataStore f6490J;
    public final PropListService K;
    public final C1650010svk L;
    public final GiftSearchDataStore M;
    public final GiftMostlyUsedDataStore N;

    /* renamed from: O, reason: collision with root package name */
    public final GiftTabDataStore f6491O;
    public final GiftDefaultLocationInfoDataStore P;
    public HashMap<Integer, Boolean> Q;
    public boolean R;
    public final Lazy S;
    public final CompositeDisposable T;
    public IGift U;
    public LocateGiftInfo V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public final Set<BaseMVIDataStore<?>> f6492X;
    public final C1643770slg u;
    public final GiftListRepository v;
    public final GiftDialogStateDataStore w;
    public final GiftExtraRepo x;
    public final C21196417qR y;
    public final C21200317r4 z;

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.f6492X;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.T.clear();
    }

    public final boolean LJJIJL() {
        return ((Boolean) this.S.getValue()).booleanValue();
    }

    @Override // X.C07VH
    public final void onStart() {
        boolean z;
        if (!C1646760sqV.LIZ()) {
            return;
        }
        if (this.L.h.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        this.W = z;
        DisposableKt.bind(this.w.x.subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 345), 201)), this.T);
        DisposableKt.bind(this.w.observeSelectedGift().subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 346), 201)), this.T);
        DisposableKt.bind(this.I.observeTopicDataChange().subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 347), 201)), this.T);
        DisposableKt.bind(this.H.i.subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 348), 201)), this.T);
        DisposableKt.bind(this.f6491O.n.subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 349), 201)), this.T);
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftPanelState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(79);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    public final boolean LJJIJLIJ(int i) {
        List<IProp> list = this.K.b;
        if (i != 5 || !LJJIJL() || (list != null && !list.isEmpty())) {
            return false;
        }
        return true;
    }

    public final void LJJIJIL(UpdateTopViewSource updateTopViewSource) {
        if (LJJIJL()) {
            GiftDialogStateDataStore giftDialogStateDataStore = this.w;
            giftDialogStateDataStore.getClass();
            if (Intrinsics.areEqual(this.Q.get(Integer.valueOf(giftDialogStateDataStore.E)), Boolean.FALSE)) {
                LJJIL(false, updateTopViewSource);
            } else {
                LJJIL(true, updateTopViewSource);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02b8 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02da A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02f3 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0332 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x033f A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x034f A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03b7 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0413 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0464 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0482 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00db A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0104 A[Catch: all -> 0x04a7, TRY_ENTER, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0155 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0163 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0177 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a5 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f6 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0219 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02a2 A[Catch: all -> 0x04a7, TryCatch #0 {all -> 0x04a7, blocks: (B:3:0x0012, B:5:0x004b, B:7:0x004f, B:8:0x0053, B:11:0x0069, B:13:0x0078, B:20:0x0084, B:22:0x008a, B:24:0x0090, B:26:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00ab, B:33:0x00af, B:35:0x00b5, B:36:0x00bb, B:38:0x00c7, B:39:0x00cb, B:54:0x0104, B:55:0x011a, B:57:0x0155, B:58:0x0159, B:60:0x0163, B:61:0x0167, B:63:0x0177, B:64:0x0180, B:68:0x01a5, B:70:0x01ab, B:71:0x01b0, B:73:0x01b6, B:74:0x01bb, B:76:0x01c1, B:78:0x01c7, B:80:0x01cf, B:81:0x01d4, B:83:0x01f6, B:84:0x01fa, B:86:0x0219, B:87:0x0222, B:89:0x0266, B:91:0x026c, B:92:0x0281, B:95:0x0296, B:97:0x029c, B:100:0x02a6, B:102:0x02b8, B:103:0x02ba, B:105:0x02da, B:106:0x02e3, B:108:0x02f3, B:110:0x02f7, B:111:0x02fb, B:113:0x0301, B:115:0x0309, B:117:0x0311, B:119:0x0317, B:121:0x031f, B:123:0x0325, B:124:0x0329, B:125:0x032c, B:127:0x0332, B:128:0x0337, B:130:0x033f, B:131:0x0343, B:133:0x034f, B:134:0x0354, B:136:0x0360, B:138:0x0368, B:139:0x036d, B:141:0x03b3, B:159:0x041f, B:161:0x044e, B:163:0x0454, B:165:0x045a, B:166:0x045e, B:168:0x0464, B:170:0x0476, B:171:0x047a, B:173:0x0482, B:174:0x0499, B:143:0x03b7, B:145:0x03cc, B:147:0x03d2, B:148:0x03e1, B:150:0x03e7, B:155:0x0400, B:157:0x0413, B:158:0x0418, B:99:0x02a2, B:40:0x00db, B:42:0x00e1, B:44:0x00e7, B:46:0x00ef, B:50:0x00f8, B:176:0x049f, B:177:0x04a6), top: B:182:0x0012 }] */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.anya.MVIState LJII(X.C1651970syu r18) {
        /*
            Method dump skipped, instructions count: 1235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIDynamicPanelViewModel.LJII(X.0syu):com.bytedance.android.anya.MVIState");
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState state) {
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        if (C1646760sqV.LIZ()) {
            c21109317cO.LJ(this.x.LJIJ(), new ALambdaS969S0100000_32(this, 35));
            c21109317cO.LIZLLL(this.f6490J.LJIIIIZZ(), this.f6490J.LJIIIZ(), new ALambdaS1017S0100000_32(this, 3));
            c21109317cO.LJ(this.N.LJIILIIL(), new ALambdaS969S0100000_32(this, 36));
        }
    }

    public final void LJJIL(boolean z, UpdateTopViewSource updateTopViewSource) {
        boolean z2 = z;
        if (!LJJIJL() && !this.M.LJIILIIL()) {
            return;
        }
        if (LJJIJLIJ(this.w.LJIILIIL()) || (this.w.LJIILIIL() == 17 && LJJIJL() && this.N.LJIILJJIL())) {
            z2 = false;
        }
        GiftDialogStateDataStore giftDialogStateDataStore = this.w;
        boolean zLJIILIIL = this.M.LJIILIIL();
        if (!Intrinsics.areEqual(giftDialogStateDataStore.B.getValue(), Boolean.valueOf(z2)) || zLJIILIIL) {
            giftDialogStateDataStore.B.onNext(Boolean.valueOf(z2));
        }
        GiftDialogStateDataStore giftDialogStateDataStore2 = this.w;
        giftDialogStateDataStore2.getClass();
        int i = giftDialogStateDataStore2.E;
        GiftDialogStateDataStore giftDialogStateDataStore3 = this.w;
        giftDialogStateDataStore3.getClass();
        LJJIIJZLJL(new GiftTopVisibleChanged(z2, i, giftDialogStateDataStore3.D, updateTopViewSource, this.M.LJIILIIL()));
    }

    public GiftMVIDynamicPanelViewModel(C1643770slg giftListService, GiftListRepository giftListRepository, LocateGiftInfo locateGiftInfo, GiftDialogStateDataStore giftDialogStateDataStore, GiftExtraRepo extraDataStore, C21196417qR rechargeDataStore, C21200317r4 profitDataStore, C1649250suW giftPanelReceiverService, C1647430sra giftReceiverModeService, C1651030sxO fansClubDataStore, GiftListSortDataStore listSortDataStore, GiftMVICarnivalDataStore giftMVICarnivalDataStore, GiftListPanelRepository giftListPanelRepository, GiftPanelMonitorService giftPanelMonitorService, GiftOperationDataStore operationDataStore, GiftTopicDataStore topicDataStore, GiftScrollDataStore giftScrollDataStore, PropListService propListService, C1650010svk preloaderService, GiftSearchDataStore giftSearchDataStore, GiftMostlyUsedDataStore giftMostlyUsedDataStore, GiftTabDataStore giftTabDataStore, GiftDefaultLocationInfoDataStore defaultLocationInfoDataStore) {
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(extraDataStore, "extraDataStore");
        Intrinsics.checkNotNullParameter(rechargeDataStore, "rechargeDataStore");
        Intrinsics.checkNotNullParameter(profitDataStore, "profitDataStore");
        Intrinsics.checkNotNullParameter(giftPanelReceiverService, "giftPanelReceiverService");
        Intrinsics.checkNotNullParameter(giftReceiverModeService, "giftReceiverModeService");
        Intrinsics.checkNotNullParameter(fansClubDataStore, "fansClubDataStore");
        Intrinsics.checkNotNullParameter(listSortDataStore, "listSortDataStore");
        Intrinsics.checkNotNullParameter(giftMVICarnivalDataStore, "giftMVICarnivalDataStore");
        Intrinsics.checkNotNullParameter(giftListPanelRepository, "giftListPanelRepository");
        Intrinsics.checkNotNullParameter(giftPanelMonitorService, "giftPanelMonitorService");
        Intrinsics.checkNotNullParameter(operationDataStore, "operationDataStore");
        Intrinsics.checkNotNullParameter(topicDataStore, "topicDataStore");
        Intrinsics.checkNotNullParameter(giftScrollDataStore, "giftScrollDataStore");
        Intrinsics.checkNotNullParameter(propListService, "propListService");
        Intrinsics.checkNotNullParameter(preloaderService, "preloaderService");
        Intrinsics.checkNotNullParameter(giftSearchDataStore, "giftSearchDataStore");
        Intrinsics.checkNotNullParameter(giftMostlyUsedDataStore, "giftMostlyUsedDataStore");
        Intrinsics.checkNotNullParameter(giftTabDataStore, "giftTabDataStore");
        Intrinsics.checkNotNullParameter(defaultLocationInfoDataStore, "defaultLocationInfoDataStore");
        this.u = giftListService;
        this.v = giftListRepository;
        this.w = giftDialogStateDataStore;
        this.x = extraDataStore;
        this.y = rechargeDataStore;
        this.z = profitDataStore;
        this.A = giftPanelReceiverService;
        this.B = giftReceiverModeService;
        this.C = fansClubDataStore;
        this.D = listSortDataStore;
        this.E = giftMVICarnivalDataStore;
        this.F = giftListPanelRepository;
        this.G = giftPanelMonitorService;
        this.H = operationDataStore;
        this.I = topicDataStore;
        this.f6490J = giftScrollDataStore;
        this.K = propListService;
        this.L = preloaderService;
        this.M = giftSearchDataStore;
        this.N = giftMostlyUsedDataStore;
        this.f6491O = giftTabDataStore;
        this.P = defaultLocationInfoDataStore;
        this.Q = new HashMap<>();
        this.R = true;
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(144));
        this.T = new CompositeDisposable();
        this.f6492X = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{operationDataStore, giftDialogStateDataStore, extraDataStore, giftScrollDataStore, giftSearchDataStore, giftMostlyUsedDataStore});
    }
}
