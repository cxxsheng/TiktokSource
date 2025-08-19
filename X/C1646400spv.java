package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0spv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646400spv implements C07VH {
    public final GiftReceiverRepoService a;
    public final C1647370srU b;
    public final AssetsService c;
    public final C1650130svw d;
    public final GiftExtraRepo e;
    public final C1642790sk6 f;
    public final C1647440srb g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZJ(com.bytedance.android.live.base.model.user.IBaseUser r11, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r12, java.util.List<? extends com.bytedance.android.live.base.model.user.IBaseUser> r13) {
        /*
            r10 = this;
            r5 = r12
            java.lang.String r0 = "receiver"
            r2 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel r1 = X.C1648290ssy.LIZLLL()
            boolean r0 = r1 instanceof X.AbstractC1648400st9
            r8 = 0
            if (r0 == 0) goto L3e
            T r3 = r1.LJII
            boolean r0 = r3 instanceof com.bytedance.android.livesdk.gift.model.IGift
            if (r0 == 0) goto L30
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            com.bytedance.android.livesdk.gift.model.IGift r3 = (com.bytedance.android.livesdk.gift.model.IGift) r3
            r4 = r8
        L1e:
            r1 = r10
            if (r5 != 0) goto L27
            X.0srb r0 = r1.g
            com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r5 = r0.LIZ()
        L27:
            com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource r7 = com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource.GiftDialog
            r6 = r13
            r9 = r8
            int r0 = r1.LIZ(r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
        L30:
            boolean r0 = r3 instanceof com.bytedance.android.livesdk.gift.model.IProp
            if (r0 == 0) goto L3e
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            com.bytedance.android.livesdk.gift.model.IProp r3 = (com.bytedance.android.livesdk.gift.model.IProp) r3
            r4 = r3
            r3 = r8
            goto L1e
        L3e:
            r3 = r8
            r4 = r8
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1646400spv.LIZJ(com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType, java.util.List):int");
    }

    public final int LJFF(IBaseUser iBaseUser, ReceiverType receiverType, Boolean bool) {
        if ((!this.a.LIZLLL(2) && receiverType != ReceiverType.Guest) || (((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).isMicRoomHost(iBaseUser.getIdString()) && this.a.LJIIJ(5))) {
            return 0;
        }
        if (!this.a.LJIIJ(1)) {
            C21198317qk.LIZ(R.string.__res_0x7f11af13, 0);
            return 521;
        }
        if (!this.a.LJJI(2, iBaseUser)) {
            C21198317qk.LIZ(R.string.__res_0x7f11af12, 0);
            return 522;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C21198317qk.LIZ(R.string.__res_0x7f11a12b, 0);
            return 523;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r10.isEmpty() != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ(com.bytedance.android.livesdk.gift.model.IGift r23, com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource r24, com.bytedance.android.livesdk.gift.model.IGiftBuffInfo r25, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r26) {
        /*
            r22 = this;
            java.lang.String r1 = "sendGiftFrom"
            r0 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource r1 = com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource.GiftDialog
            r11 = 0
            if (r0 != r1) goto Lee
            if (r23 == 0) goto Lee
            r4 = 0
            r6 = r22
            if (r25 == 0) goto L6e
            boolean r1 = X.C1646450sq0.LJIILLIIL()
            if (r1 == 0) goto L6e
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo r3 = r6.e
            long r1 = r23.getId()
            com.bytedance.android.livesdk.gift.model.GiftExtraInfo r1 = r3.LJIIJ(r1)
            if (r1 == 0) goto L57
            java.util.List r1 = r1.getGiftBuffInfos()
            if (r1 == 0) goto L57
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r9 = r1.iterator()
        L34:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L51
            java.lang.Object r5 = r9.next()
            r1 = r5
            com.bytedance.android.livesdk.gift.model.IGiftBuffInfo r1 = (com.bytedance.android.livesdk.gift.model.IGiftBuffInfo) r1
            long r7 = r1.getBuffGiftId()
            long r2 = r25.getBuffGiftId()
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 != 0) goto L34
            r10.add(r5)
            goto L34
        L51:
            boolean r1 = r10.isEmpty()
            if (r1 == 0) goto L6e
        L57:
            X.0sk6 r3 = r6.f
            java.lang.String r4 = "buff_card"
            long r5 = r23.getId()
            long r1 = r25.getBuffGiftId()
            java.lang.String r8 = java.lang.String.valueOf(r1)
            r7 = r0
            r3.LIZ(r4, r5, r7, r8)
            r0 = 600(0x258, float:8.41E-43)
            return r0
        L6e:
            if (r26 == 0) goto Lee
            boolean r1 = X.C1646450sq0.LJIIZILJ()
            if (r1 == 0) goto Lee
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo r3 = r6.e
            long r1 = r23.getId()
            com.bytedance.android.livesdk.gift.model.GiftExtraInfo r1 = r3.LJIIJ(r1)
            if (r1 == 0) goto L86
            com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo r4 = r1.getDiyGiftToolbarInfo()
        L86:
            r7 = 601(0x259, float:8.42E-43)
            if (r4 != 0) goto L8b
            return r7
        L8b:
            X.0svw r3 = r6.d
            long r1 = r23.getId()
            java.util.List r1 = r3.LIZJ(r1, r4)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Iterator r4 = r1.iterator()
        La0:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Lbf
            java.lang.Object r3 = r4.next()
            r1 = r3
            com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r1 = (com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo) r1
            java.util.ArrayList r2 = X.C1651930syq.LJFF(r1)
            java.util.ArrayList r1 = X.C1651930syq.LJFF(r26)
            boolean r1 = X.C1651930syq.LJI(r2, r1)
            if (r1 == 0) goto La0
            r5.add(r3)
            goto La0
        Lbf:
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto Lee
            X.0sk6 r2 = r6.f
            java.lang.String r17 = "diy_card"
            long r18 = r23.getId()
            java.util.ArrayList r8 = X.C1651930syq.LJFF(r26)
            r9 = 0
            r12 = 0
            r1 = 138(0x8a, float:1.93E-43)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r14 = kotlin.jvm.internal.AFLambdaS390S0000000_32.get$arr$(r1)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r14 = (kotlin.jvm.internal.AFLambdaS390S0000000_32) r14
            r15 = 31
            r10 = r9
            r11 = r9
            r13 = r9
            r16 = r9
            java.lang.String r21 = kotlin.collections.CollectionsKt.joinToString$default(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r20 = r0
            r16 = r2
            r16.LIZ(r17, r18, r20, r21)
            return r7
        Lee:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1646400spv.LIZIZ(com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource, com.bytedance.android.livesdk.gift.model.IGiftBuffInfo, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo):int");
    }

    public C1646400spv(GiftReceiverRepoService receiverRepoService, C1647370srU allMicService, AssetsService assetService, C1650130svw diyDataStore, GiftExtraRepo giftExtraRepo, C1642790sk6 giftTransactionMonitor, C1647440srb receiverService) {
        Intrinsics.checkNotNullParameter(receiverRepoService, "receiverRepoService");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(assetService, "assetService");
        Intrinsics.checkNotNullParameter(diyDataStore, "diyDataStore");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(giftTransactionMonitor, "giftTransactionMonitor");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        this.a = receiverRepoService;
        this.b = allMicService;
        this.c = assetService;
        this.d = diyDataStore;
        this.e = giftExtraRepo;
        this.f = giftTransactionMonitor;
        this.g = receiverService;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZ(com.bytedance.android.live.base.model.user.IBaseUser r17, com.bytedance.android.livesdk.gift.model.IGift r18, com.bytedance.android.livesdk.gift.model.IProp r19, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r20, java.util.List r21, com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource r22, com.bytedance.android.livesdk.gift.model.IGiftBuffInfo r23, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r24) {
        /*
            Method dump skipped, instructions count: 1172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1646400spv.LIZ(com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IProp, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType, java.util.List, com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource, com.bytedance.android.livesdk.gift.model.IGiftBuffInfo, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo):int");
    }

    public static int LIZLLL(C1646400spv c1646400spv, IBaseUser receiver, IGift iGift, IProp iProp, ReceiverType receiverType, List list, SendGiftSource sendGiftSource, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, int i) {
        IGiftBuffInfo iGiftBuffInfo2 = iGiftBuffInfo;
        SendGiftSource sendGiftFrom = sendGiftSource;
        List list2 = list;
        DIYGiftCardInfo dIYGiftCardInfo2 = null;
        if ((i & 16) != 0) {
            list2 = null;
        }
        if ((i & 32) != 0) {
            sendGiftFrom = SendGiftSource.GiftDialog;
        }
        if ((i & 64) != 0) {
            iGiftBuffInfo2 = null;
        }
        if ((i & 128) == 0) {
            dIYGiftCardInfo2 = dIYGiftCardInfo;
        }
        c1646400spv.getClass();
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        Intrinsics.checkNotNullParameter(sendGiftFrom, "sendGiftFrom");
        return c1646400spv.LIZ(receiver, iGift, iProp, receiverType, list2, sendGiftFrom, iGiftBuffInfo2, dIYGiftCardInfo2);
    }
}
