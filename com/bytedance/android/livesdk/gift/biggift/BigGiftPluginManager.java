package com.bytedance.android.livesdk.gift.biggift;

import X.AbstractC1642130sj2;
import X.C07VH;
import X.C1486800ogV;
import X.C1643770slg;
import X.C1644440sml;
import X.C1644460smn;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1645690som;
import X.C1645720sop;
import X.C1646440spz;
import X.C1646450sq0;
import X.C1647160sr9;
import X.C1647460srd;
import X.C1648930su0;
import X.C1649690svE;
import X.C1651930syq;
import X.C17ZJ;
import X.C17ZK;
import X.InterfaceC1616790s4A;
import X.InterfaceC1649530suy;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.biggift.BigGiftPluginManager;
import com.bytedance.android.livesdk.gift.biggift.view.BigGiftComboDialog;
import com.bytedance.android.livesdk.gift.biggift.viewModel.BigGiftViewModel;
import com.bytedance.android.livesdk.gift.model.ComboHintInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class BigGiftPluginManager extends AbstractC1642130sj2 implements C07VH {
    public final BigGiftViewModel e;
    public final C1647460srd f;
    public final InterfaceC1649530suy g;
    public final C1643770slg h;
    public final GiftExtraRepo i;
    public BigGiftComboDialog j;
    public Disposable k;
    public C1648930su0 l;

    /* renamed from: m, reason: collision with root package name */
    public final GiftPluginType f6450m;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.AbstractC1642130sj2
    public final GiftPluginType LJIL() {
        return this.f6450m;
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        Disposable disposableSubscribe;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        C1647460srd c1647460srd = this.f;
        c1647460srd.getClass();
        c1647460srd.LJIIIIZZ(this, LJIL(), c1647460srd.a);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) giftContextLIZIZ.f6537J.LIZ(giftContextLIZIZ, GiftContext.p2[39])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null) {
            disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 272), 178));
        } else {
            disposableSubscribe = null;
        }
        this.k = disposableSubscribe;
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
    public final void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.d.get() == null) {
            this.d = new WeakReference<>(context);
        }
    }

    public final boolean LJJ(Long l) {
        C1648930su0 c1648930su0 = this.l;
        if (c1648930su0 == null) {
            return true;
        }
        long j = c1648930su0.LIZ;
        if (l == null || j != l.longValue() || System.currentTimeMillis() - c1648930su0.LIZIZ > 2000) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final void LIZJ(long j, Integer num) {
        if (LJJ(Long.valueOf(j)) && C1646440spz.LJI().LIZ()) {
            LJJI(j, num);
        }
    }

    public final void LJJI(long j, Integer num) {
        IGift iGiftLJIIIIZZ;
        if (!((Boolean) C1647160sr9.LIZIZ.getValue(null, C1647160sr9.LIZ[0])).booleanValue()) {
            return;
        }
        this.l = new C1648930su0(j, System.currentTimeMillis());
        if (this.h != null && (iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(j, num)) != null && iGiftLJIIIIZZ.getType() != 4) {
            Iterator<T> it = iGiftLJIIIIZZ.getAssetIds().iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                AssetsService assetsService = (AssetsService) C1486800ogV.LIZ(AssetsService.class);
                assetsService.u60(assetsService.Wa(jLongValue), null, 1000, AssetDownloadPriority.LOCAL);
            }
        }
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final boolean LJIIIIZZ(AbsPanel<?> absPanel, SelectedStatus selectedStatus, Integer num) {
        Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
        if (absPanel != null && LJJ(Long.valueOf(absPanel.LIZJ()))) {
            LJJI(absPanel.LIZJ(), num);
            return false;
        }
        return false;
    }

    public final int LJJIFFI(long j, DIYGiftCardInfo dIYGiftCardInfo, IGiftBuffInfo iGiftBuffInfo) {
        ComboHintInfo comboHintInfo;
        if (iGiftBuffInfo != null) {
            GiftExtraInfo giftExtraInfoLJIIJ = this.i.LJIIJ(iGiftBuffInfo.getBuffGiftId());
            if (giftExtraInfoLJIIJ == null || (comboHintInfo = giftExtraInfoLJIIJ.getComboHintInfo()) == null) {
                return 0;
            }
            return comboHintInfo.getButtonStyle();
        }
        if (dIYGiftCardInfo != null) {
            ComboHintInfo comboHintInfo2 = dIYGiftCardInfo.getComboHintInfo();
            if (comboHintInfo2 == null) {
                return 0;
            }
            return comboHintInfo2.getButtonStyle();
        }
        GiftExtraInfo giftExtraInfoLJIIJ2 = this.i.LJIIJ(j);
        if (giftExtraInfoLJIIJ2 == null) {
            return 0;
        }
        return giftExtraInfoLJIIJ2.getGiftSelectedStyle();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigGiftPluginManager(BigGiftViewModel viewModel, C1647460srd giftInternalScopeService, InterfaceC1649530suy carnivalMessageService, C1643770slg giftListService, DataCenter dataCenter, Context context, GiftExtraRepo giftExtraRepo, C1644460smn livePetGiftPlugin) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(giftInternalScopeService, "giftInternalScopeService");
        Intrinsics.checkNotNullParameter(carnivalMessageService, "carnivalMessageService");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(livePetGiftPlugin, "livePetGiftPlugin");
        this.e = viewModel;
        this.f = giftInternalScopeService;
        this.g = carnivalMessageService;
        this.h = giftListService;
        this.i = giftExtraRepo;
        this.f6450m = GiftPluginType.TYPE_BIG_GIFT;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
    
        if (r2.getType() == 15) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6 A[PHI: r6
      0x00c6: PHI (r6v1 java.util.ArrayList<com.bytedance.android.livesdk.gift.model.PluginInfo>) = 
      (r6v0 java.util.ArrayList<com.bytedance.android.livesdk.gift.model.PluginInfo>)
      (r6v3 java.util.ArrayList<com.bytedance.android.livesdk.gift.model.PluginInfo>)
     binds: [B:43:0x00c2, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ(final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel<?> r27, int r28, final int r29, final com.bytedance.android.live.base.model.user.IBaseUser r30, final boolean r31, final java.util.List<? extends com.bytedance.android.live.base.model.user.IBaseUser> r32, final boolean r33, final X.C1644440sml r34, final X.C1645690som r35, final X.C1645690som r36, final com.bytedance.android.livesdk.gift.model.IGiftBuffInfo r37, final com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r38, final java.lang.String r39, final java.lang.String r40, final X.C1645720sop r41) {
        /*
            r26 = this;
            r9 = r28
            java.lang.String r0 = "toUser"
            r7 = r30
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "showInfo"
            r1 = r34
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r4 = 0
            r5 = r27
            if (r5 != 0) goto L16
            return r4
        L16:
            r21 = r37
            if (r21 == 0) goto L24
            boolean r0 = X.C1646450sq0.LJIILLIIL()
            if (r0 == 0) goto L24
            int r9 = r21.getBuffLevel()
        L24:
            r20 = r38
            if (r20 == 0) goto Lc0
            boolean r0 = X.C1646450sq0.LJIIZILJ()
            if (r0 == 0) goto Lc0
            java.util.ArrayList r6 = X.C1651930syq.LJFF(r20)
        L32:
            boolean r0 = X.C1646450sq0.LJIIZILJ()
            if (r0 == 0) goto Lc6
            java.lang.String r15 = r20.getCardName()
        L3c:
            if (r20 == 0) goto Lbd
            boolean r0 = X.C1646450sq0.LJIIZILJ()
            if (r0 == 0) goto Lbd
            long r12 = r20.getConfigId()
        L48:
            T r2 = r5.LJII
            boolean r0 = r2 instanceof com.bytedance.android.livesdk.gift.model.IGift
            if (r0 == 0) goto La6
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.bytedance.android.livesdk.gift.model.IGift r2 = (com.bytedance.android.livesdk.gift.model.IGift) r2
            java.lang.String r24 = r2.getSortExtra()
        L59:
            boolean r0 = X.C1649690svE.LIZJ(r5)
            if (r0 != 0) goto Lca
            boolean r0 = X.C1649690svE.LIZIZ(r5)
            r3 = 1
            if (r0 != 0) goto L78
            T r2 = r5.LJII
            boolean r0 = r2 instanceof com.bytedance.android.livesdk.gift.model.IGift
            if (r0 == 0) goto Lca
            com.bytedance.android.livesdk.gift.model.IGift r2 = (com.bytedance.android.livesdk.gift.model.IGift) r2
            if (r2 == 0) goto Lca
            int r2 = r2.getType()
            r0 = 15
            if (r2 != r0) goto Lca
        L78:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r2.<init>(r0)
            java.lang.String r0 = "BigGiftPluginManager_onSendGift"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r2, r0)
            X.0stn r4 = new X.0stn
            r0 = r4
            r25 = r41
            r23 = r40
            r22 = r39
            r19 = r36
            r16 = r33
            r11 = r32
            r10 = r31
            r14 = r29
            r18 = r35
            r8 = r26
            r17 = r1
            r4.<init>()
            r2.post(r0)
            return r3
        La6:
            boolean r0 = r2 instanceof com.bytedance.android.livesdk.gift.model.IProp
            if (r0 == 0) goto Lba
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.bytedance.android.livesdk.gift.model.IProp r2 = (com.bytedance.android.livesdk.gift.model.IProp) r2
            com.bytedance.android.livesdk.gift.model.IGift r0 = r2.getGift()
            java.lang.String r24 = r0.getSortExtra()
            goto L59
        Lba:
            java.lang.String r24 = ""
            goto L59
        Lbd:
            long r12 = r5.LJI
            goto L48
        Lc0:
            java.util.ArrayList<com.bytedance.android.livesdk.gift.model.PluginInfo> r6 = r5.LIZIZ
            if (r20 == 0) goto Lc6
            goto L32
        Lc6:
            java.lang.String r15 = r5.LIZJ
            goto L3c
        Lca:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.biggift.BigGiftPluginManager.LJIIIZ(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel, int, int, com.bytedance.android.live.base.model.user.IBaseUser, boolean, java.util.List, boolean, X.0sml, X.0som, X.0som, com.bytedance.android.livesdk.gift.model.IGiftBuffInfo, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo, java.lang.String, java.lang.String, X.0sop):boolean");
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final boolean LJII(final AbsPanel<?> absPanel, int i, final int i2, final IBaseUser toUser, final boolean z, final List<? extends IBaseUser> list, final C1644440sml showInfo, final C1645690som c1645690som, final C1645690som c1645690som2, final IGiftBuffInfo iGiftBuffInfo, final DIYGiftCardInfo dIYGiftCardInfo, final String str, final int i3, final String str2, final C1645720sop c1645720sop) {
        ArrayList<PluginInfo> arrayListLJFF;
        String cardName;
        long configId;
        final String sortExtra;
        final int buffLevel = i;
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        if (absPanel == null) {
            return false;
        }
        if (iGiftBuffInfo != null && C1646450sq0.LJIILLIIL()) {
            buffLevel = iGiftBuffInfo.getBuffLevel();
        }
        if (dIYGiftCardInfo != null && C1646450sq0.LJIIZILJ()) {
            arrayListLJFF = C1651930syq.LJFF(dIYGiftCardInfo);
        } else {
            arrayListLJFF = absPanel.LIZIZ;
        }
        if (dIYGiftCardInfo != null && C1646450sq0.LJIIZILJ()) {
            cardName = dIYGiftCardInfo.getCardName();
        } else {
            cardName = absPanel.LIZJ;
        }
        if (dIYGiftCardInfo != null && C1646450sq0.LJIIZILJ()) {
            configId = dIYGiftCardInfo.getConfigId();
        } else {
            configId = absPanel.LJI;
        }
        T t2 = absPanel.LJII;
        if (t2 instanceof IGift) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
            sortExtra = ((IGift) t2).getSortExtra();
        } else if (t2 instanceof IProp) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp");
            sortExtra = ((IProp) t2).getGift().getSortExtra();
        } else {
            sortExtra = "";
        }
        if (!C1649690svE.LIZIZ(absPanel)) {
            return false;
        }
        long jLIZJ = absPanel.LIZJ();
        boolean z2 = absPanel.LJII instanceof IGift;
        AbsPanel.GiftPanelIconSource giftPanelIconSource = absPanel.LJFF;
        Intrinsics.checkNotNullExpressionValue(giftPanelIconSource, "getGiftPanelIconSource(...)");
        C1645650soi.LJJIIJZLJL(jLIZJ, z2, true, giftPanelIconSource, absPanel.LIZJ, absPanel.LIZIZ, toUser);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        Object objLJFF = null;
        if (((Boolean) C1646440spz.LJJJJI.getValue(null, C1646440spz.LIZ[43])).booleanValue()) {
            intRef.element = i2;
        } else {
            intRef.element = 1;
        }
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, GiftSearchDataStore.class);
        }
        final GiftSearchDataStore giftSearchDataStore = (GiftSearchDataStore) objLJFF;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BigGiftPluginManager_onSendGroupGift");
        final long j = configId;
        final String str3 = cardName;
        final ArrayList<PluginInfo> arrayList = arrayListLJFF;
        transmitHandler.post(new Runnable() { // from class: X.0stq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jIsAwemeFreeGift;
                List<IBaseUser> list2;
                boolean zLJIILIIL;
                String strLJIIJJI;
                String str4;
                long jLIZJ2 = absPanel.LIZJ();
                T t3 = absPanel.LJII;
                boolean z3 = t3 instanceof IProp;
                if (z3) {
                    Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp");
                    jIsAwemeFreeGift = ((IProp) t3).isAwemeFreeGift();
                } else {
                    jIsAwemeFreeGift = 0;
                }
                absPanel.getClass();
                if (z) {
                    list2 = list;
                } else {
                    list2 = null;
                }
                int i4 = intRef.element;
                int iLJJIFFI = this.LJJIFFI(absPanel.LIZJ(), dIYGiftCardInfo, iGiftBuffInfo);
                GiftSearchDataStore giftSearchDataStore2 = giftSearchDataStore;
                if (giftSearchDataStore2 != null) {
                    zLJIILIIL = giftSearchDataStore2.LJIILIIL();
                } else {
                    zLJIILIIL = false;
                }
                GiftSearchDataStore giftSearchDataStore3 = giftSearchDataStore;
                String str5 = "";
                if (giftSearchDataStore3 == null || (strLJIIJJI = giftSearchDataStore3.LJIIJJI()) == null) {
                    strLJIIJJI = "";
                }
                GiftSearchDataStore giftSearchDataStore4 = giftSearchDataStore;
                if (giftSearchDataStore4 != null && (str4 = giftSearchDataStore4.j) != null) {
                    str5 = str4;
                }
                BigGiftPluginManager.LJJII(this, jLIZJ2, z3, jIsAwemeFreeGift, buffLevel, i2, null, null, null, "gift_panel", toUser, null, arrayList, false, z, list2, j, 0, null, null, null, false, i3, str3, null, null, null, null, false, null, showInfo, i4, false, true, c1645690som, c1645690som2, dIYGiftCardInfo, iLJJIFFI, str, str2, sortExtra, zLJIILIIL, strLJIIJJI, str5, null, c1645720sop, -1616968480, 2048);
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04be  */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [com.bytedance.android.livesdk.gift.model.IGiftBuffInfo] */
    /* JADX WARN: Type inference failed for: r24v2, types: [com.bytedance.android.livesdk.gift.model.IGiftBuffInfo] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v6, types: [X.0sty] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJII(com.bytedance.android.livesdk.gift.biggift.BigGiftPluginManager r90, long r91, boolean r93, long r94, int r96, int r97, java.lang.String r98, java.lang.String r99, com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource r100, java.lang.String r101, com.bytedance.android.live.base.model.user.IBaseUser r102, java.lang.String r103, java.util.ArrayList r104, boolean r105, boolean r106, java.util.List r107, long r108, int r110, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r111, java.lang.Long r112, java.lang.String r113, boolean r114, int r115, java.lang.String r116, java.util.List r117, com.bytedance.android.livesdk.gift.platform.core.model.SeriesSendType r118, java.lang.String r119, java.lang.String r120, boolean r121, kotlin.jvm.functions.Function1 r122, X.C1644440sml r123, int r124, boolean r125, boolean r126, X.C1645690som r127, X.C1645690som r128, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r129, int r130, java.lang.String r131, java.lang.String r132, java.lang.String r133, boolean r134, java.lang.String r135, java.lang.String r136, java.util.Map r137, X.C1645720sop r138, int r139, int r140) {
        /*
            Method dump skipped, instructions count: 1574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.biggift.BigGiftPluginManager.LJJII(com.bytedance.android.livesdk.gift.biggift.BigGiftPluginManager, long, boolean, long, int, int, java.lang.String, java.lang.String, com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource, java.lang.String, com.bytedance.android.live.base.model.user.IBaseUser, java.lang.String, java.util.ArrayList, boolean, boolean, java.util.List, long, int, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType, java.lang.Long, java.lang.String, boolean, int, java.lang.String, java.util.List, com.bytedance.android.livesdk.gift.platform.core.model.SeriesSendType, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function1, X.0sml, int, boolean, boolean, X.0som, X.0som, com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo, int, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.util.Map, X.0sop, int, int):void");
    }
}
