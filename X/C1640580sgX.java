package X;

import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import Y.ADListenerS716S0100000_32;
import android.content.Context;
import android.content.res.Resources;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftSortStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.core.interceptor.AssetsInterceptorNew;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftEventService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMessageService$initListener$1;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMessageService$initListener$2;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMessageService$initListener$3;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMessageService$initListener$4;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMessageService$initListener$5;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMessageService$initListener$6;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMessageService$initListener$7;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMessageService$initListener$8;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMessageService$initListener$9;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.InteractEffectService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftFrequencyUtils;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftConsumeRemindMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.ILightGiftMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sgX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640580sgX implements C07VH, Observer<KVData> {
    public ADListenerS716S0100000_32 A;
    public Disposable B;
    public AActionS592S0100000_32 C;
    public int D;
    public IGiftConsumeRemindMessage E;
    public boolean F;
    public final CompositeDisposable G;
    public final boolean H;
    public final Context a;
    public final DataCenter b;
    public final GiftEventService c;
    public final C1647600srr d;
    public final C1638120scZ e;
    public final InterfaceC1641580si9 f;
    public final AssetsService g;
    public final GiftExtraRepo h;
    public final InterfaceC1642330sjM i;
    public final AssetsInterceptorNew j;
    public final C21045817Hh k;
    public final InteractEffectService l;

    /* renamed from: m, reason: collision with root package name */
    public final C1643550slK f3529m;
    public final InterfaceC21103617bT n;
    public final C1647440srb o;
    public final NextLiveData<IAssetEffectUtilMessage> p;
    public final NextLiveData<IAssetMessage> q;
    public final NextLiveData<ILightGiftMessage> r;
    public final NextLiveData<InterfaceC1639940sfV> s;

    /* renamed from: t, reason: collision with root package name */
    public final NextLiveData<IGiftMessage> f3530t;
    public final NextLiveData<IGiftMessage> u;
    public final NextLiveData<IGiftMessage> v;
    public final IRoom w;
    public final Boolean x;
    public C1640590sgY y;
    public C1640620sgb z;

    @Override // X.C07VH
    public final void onStop() {
        this.b.removeObserver(this);
        Disposable disposable = this.B;
        if (disposable != null) {
            disposable.dispose();
        }
        this.G.dispose();
    }

    public final void LIZ() {
        Disposable disposable = this.B;
        if (disposable != null) {
            disposable.dispose();
        }
        this.B = Completable.timer(this.D, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(this.C);
    }

    public final boolean LIZJ() {
        boolean zIsMediaRoom;
        IRoom iRoom = this.w;
        if (iRoom != null) {
            zIsMediaRoom = iRoom.isMediaRoom();
        } else {
            zIsMediaRoom = false;
        }
        if (C1641980sin.LJIIJ()) {
            return false;
        }
        Boolean isAnchor = this.x;
        Intrinsics.checkNotNullExpressionValue(isAnchor, "isAnchor");
        if (!C671070QDu.LIZ(isAnchor.booleanValue(), zIsMediaRoom)) {
            return false;
        }
        return true;
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1641580si9 interfaceC1641580si9 = this.f;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJIIZ, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new GiftMessageService$initListener$1(this), 237)), this.G);
        RxUtilKt.LIZIZ(this.f.i91(C2481609hD.LJJIIZI, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new GiftMessageService$initListener$2(this), 237)), this.G);
        RxUtilKt.LIZIZ(this.f.i91(C2481609hD.LJJIJ, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new GiftMessageService$initListener$3(this), 237)), this.G);
        RxUtilKt.LIZIZ(this.f.i91(C2481609hD.LJJIJIIJI, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new GiftMessageService$initListener$4(this), 237)), this.G);
        RxUtilKt.LIZIZ(this.f.i91(C2481609hD.LJJIJIIJIL, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new GiftMessageService$initListener$5(this), 237)), this.G);
        RxUtilKt.LIZIZ(this.f.i91(C2481609hD.LJJIJIL, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new GiftMessageService$initListener$6(this), 237)), this.G);
        RxUtilKt.LIZIZ(this.f.i91(C2481609hD.LJJIJL, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new GiftMessageService$initListener$7(this), 237)), this.G);
        RxUtilKt.LIZIZ(this.f.i91(C2481609hD.LJJIL, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new GiftMessageService$initListener$8(this), 237)), this.G);
        RxUtilKt.LIZIZ(this.f.i91(C2481609hD.LJIIJJI, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new GiftMessageService$initListener$9(this), 237)), this.G);
        DataCenter dataCenter = this.b;
        dataCenter.observe("cmd_show_special_group_gift", this);
        dataCenter.observe("cmd_show_notify_special_gift", this);
    }

    public final void LIZIZ(IGiftSortStrategy iGiftSortStrategy) {
        if (iGiftSortStrategy == null) {
            return;
        }
        int strategyType = iGiftSortStrategy.getStrategyType();
        if (strategyType != 1) {
            if (strategyType == 2 && iGiftSortStrategy.getUpdateType() == 1) {
                LJIIJ(15);
                return;
            }
            return;
        }
        this.f3529m.LJFF(CollectionsKt__CollectionsJVMKt.listOf(iGiftSortStrategy));
        C1645650soi.LJIILIIL(iGiftSortStrategy.getScene(), iGiftSortStrategy.getEventTrack());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.android.livesdk.message.model.IGiftMessage r8) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            com.bytedance.android.livesdk.gift.model.IGift r1 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJI(r8)
            if (r1 == 0) goto L71
            int r0 = r1.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Le:
            com.bytedance.android.live.gift.GiftType r2 = com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt.LJIJ(r0)
            com.bytedance.android.live.gift.GiftType r0 = com.bytedance.android.live.gift.GiftType.MIDDLE_GIFT
            r6 = 0
            if (r2 == r0) goto L3d
            com.bytedance.android.live.gift.GiftType r0 = com.bytedance.android.live.gift.GiftType.SPECIAL_GIFT
            if (r2 == r0) goto L3d
            com.bytedance.android.live.gift.GiftType r0 = com.bytedance.android.live.gift.GiftType.STICKER_GIFT
            if (r2 == r0) goto L3d
            com.bytedance.android.live.gift.GiftType r0 = com.bytedance.android.live.gift.GiftType.INTERACT_GIFT
            if (r2 == r0) goto L3d
            com.bytedance.android.live.gift.GiftType r0 = com.bytedance.android.live.gift.GiftType.UNKNOWN
            if (r2 == r0) goto L3d
            com.bytedance.android.live.gift.GiftType r0 = com.bytedance.android.live.gift.GiftType.MULTI_INTERACT
            if (r2 != r0) goto L6f
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            long r4 = r8.getForceDisplayEffects()
            r2 = 2
            long r4 = r4 & r2
            r2 = 0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 == 0) goto L6f
        L3d:
            X.0sdG r2 = new X.0sdG
            r2.<init>()
            if (r1 != 0) goto L4e
            java.lang.Class<com.bytedance.android.livesdk.gift.model.IGift> r0 = com.bytedance.android.livesdk.gift.model.IGift.class
            X.17yo r1 = X.C21248617yr.LIZLLL(r0)
            com.bytedance.tools.kcp.modelx.runtime.FlexModel r1 = (com.bytedance.tools.kcp.modelx.runtime.FlexModel) r1
            com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol r1 = (com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol) r1
        L4e:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LIZIZ()
            if (r0 != 0) goto L5e
            java.lang.Class<com.bytedance.android.live.base.model.user.IBaseUser> r0 = com.bytedance.android.live.base.model.user.IBaseUser.class
            X.17yo r0 = X.C21248617yr.LIZLLL(r0)
            com.bytedance.tools.kcp.modelx.runtime.FlexModel r0 = (com.bytedance.tools.kcp.modelx.runtime.FlexModel) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = (com.bytedance.android.live.base.model.user.IBaseUser) r0
        L5e:
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r1 = r2.LIZ(r8, r1, r0, r6)
            boolean r0 = r1.v
            if (r0 == 0) goto L6e
            boolean r0 = X.C1641790siU.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            X.C1641790siU.LJIIL(r1)
        L6e:
            return
        L6f:
            r6 = 1
            goto L3d
        L71:
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1640580sgX.LJIIIIZZ(com.bytedance.android.livesdk.message.model.IGiftMessage):void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        Long lValueOf;
        Long lValueOf2;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            if (key.length() != 0) {
                String key2 = kVData.getKey();
                int iHashCode = key2.hashCode();
                Long lValueOf3 = null;
                if (iHashCode != -1328547149) {
                    if (iHashCode == 1055337807 && key2.equals("cmd_show_notify_special_gift")) {
                        IGiftMessage iGiftMessage = (IGiftMessage) kVData.getData();
                        if (iGiftMessage != null) {
                            lValueOf2 = Long.valueOf(iGiftMessage.getGiftId());
                        } else {
                            lValueOf2 = null;
                        }
                        String strValueOf = String.valueOf(lValueOf2);
                        if (iGiftMessage != null) {
                            lValueOf3 = Long.valueOf(iGiftMessage.getMessageId());
                        }
                        C1645650soi.LJJ("处理直播间跳转mock的礼物动画", strValueOf, String.valueOf(lValueOf3));
                        if (iGiftMessage != null) {
                            iGiftMessage.setUrgent(true);
                            LJFF(iGiftMessage, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!key2.equals("cmd_show_special_group_gift")) {
                    return;
                }
                IGiftMessage iGiftMessage2 = (IGiftMessage) kVData.getData();
                if (iGiftMessage2 != null) {
                    lValueOf = Long.valueOf(iGiftMessage2.getGiftId());
                } else {
                    lValueOf = null;
                }
                C1645650soi.LJJ("处理小礼物的连发特效", String.valueOf(lValueOf), null);
                if (iGiftMessage2 == null) {
                    return;
                }
                iGiftMessage2.setUrgent(true);
                LJFF(iGiftMessage2, false);
            }
        }
    }

    public final void LJIIJ(int i) {
        boolean zBooleanValue;
        Object objLJFF;
        IBaseUser owner;
        Boolean bool;
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
        if (iRoomLJIIIIZZ == null) {
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        int iLIZLLL = GiftUtilsKt.LIZLLL(this.o.LIZ());
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        Episode episodeUV0 = null;
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1649250suW.class);
        } else {
            objLJFF = null;
        }
        C1649250suW c1649250suW = (C1649250suW) objLJFF;
        if ((c1649250suW == null || (owner = c1649250suW.h) == null) && (owner = this.i.k6().getOwner()) == null) {
            owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        }
        String secUid = "";
        if (C1641980sin.LJIIL(owner)) {
            if (!GiftUtilsKt.LJIJJLI()) {
                long id = iRoomLJIIIIZZ.getId();
                long jLJ = C1641980sin.LJ(owner);
                if (iRoomLJIIIIZZ.getOwner() != null) {
                    IBaseUser owner2 = iRoomLJIIIIZZ.getOwner();
                    Intrinsics.checkNotNull(owner2);
                    secUid = owner2.getSecUid();
                }
                String secUid2 = owner.getSecUid();
                if (interfaceC1640640sgd != null) {
                    episodeUV0 = interfaceC1640640sgd.UV0();
                }
                GiftListRepo.LJIIIZ(id, jLJ, iLIZLLL, i, zBooleanValue, secUid, secUid2, episodeUV0);
                return;
            }
            GiftManagerKt giftManagerKt = GiftManagerKt.LIZ;
            long id2 = iRoomLJIIIIZZ.getId();
            long jLJ2 = C1641980sin.LJ(owner);
            if (iRoomLJIIIIZZ.getOwner() != null) {
                IBaseUser owner3 = iRoomLJIIIIZZ.getOwner();
                Intrinsics.checkNotNull(owner3);
                secUid = owner3.getSecUid();
            }
            String secUid3 = owner.getSecUid();
            if (interfaceC1640640sgd != null) {
                episodeUV0 = interfaceC1640640sgd.UV0();
            }
            giftManagerKt.getClass();
            GiftManagerKt.LJJIJIL(null, id2, jLJ2, iLIZLLL, i, zBooleanValue, secUid, secUid3, episodeUV0);
            return;
        }
        if (iRoomLJIIIIZZ.getOwner() != null) {
            IBaseUser owner4 = iRoomLJIIIIZZ.getOwner();
            Intrinsics.checkNotNull(owner4);
            secUid = owner4.getSecUid();
        }
        if (!GiftUtilsKt.LJIJJLI()) {
            long id3 = iRoomLJIIIIZZ.getId();
            long id4 = iRoomLJIIIIZZ.getId();
            if (interfaceC1640640sgd != null) {
                episodeUV0 = interfaceC1640640sgd.UV0();
            }
            GiftListRepo.LJIIIZ(id3, id4, iLIZLLL, i, zBooleanValue, secUid, secUid, episodeUV0);
            return;
        }
        GiftManagerKt giftManagerKt2 = GiftManagerKt.LIZ;
        long id5 = iRoomLJIIIIZZ.getId();
        long id6 = iRoomLJIIIIZZ.getId();
        if (interfaceC1640640sgd != null) {
            episodeUV0 = interfaceC1640640sgd.UV0();
        }
        giftManagerKt2.getClass();
        GiftManagerKt.LJJIJIL(null, id5, id6, iLIZLLL, i, zBooleanValue, secUid, secUid, episodeUV0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04bc  */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0sgY] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0sgb] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.InterfaceC1638720sdX r16) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1640580sgX.LJII(X.0sdX):void");
    }

    public final void LIZLLL(int i, IGiftMessage iGiftMessage) throws Resources.NotFoundException {
        boolean z;
        int iMax = Math.max(i, 1);
        long totalCount = iGiftMessage.getTotalCount();
        for (int i2 = 0; i2 < iMax; i2++) {
            Lazy lazy = GiftFrequencyUtils.LIZ;
            GiftFrequencyUtils.LIZ(iGiftMessage, Long.valueOf((totalCount - i) + i2 + 1));
            if (!C1641980sin.LJIIJ() && this.c.f) {
                z = true;
            } else {
                z = false;
            }
            LJFF(iGiftMessage, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.livesdk.message.model.IGiftMessage r15, boolean r16) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1640580sgX.LJFF(com.bytedance.android.livesdk.message.model.IGiftMessage, boolean):void");
    }

    public final void LJIIIZ(IGift iGift, long j, String str) throws JSONException {
        long id;
        int diamondCount;
        JSONObject jSONObject = new JSONObject();
        if (iGift != null) {
            id = iGift.getId();
        } else {
            id = -1;
        }
        jSONObject.put("gift_id", id);
        jSONObject.put("gift_count", j);
        if (iGift != null) {
            diamondCount = iGift.getDiamondCount();
        } else {
            diamondCount = 0;
        }
        jSONObject.put("gift_price", diamondCount);
        jSONObject.put("from_user_id", str);
        this.n.Pl(jSONObject);
    }

    public C1640580sgX(Context context, DataCenter dataCenter, GiftEventService giftEventService, C1647600srr OpenDialogService, C1638120scZ giftTrayMessageService, InterfaceC1641580si9 roomMessageService, AssetsService assetsService, GiftExtraRepo giftExtraRepo, InterfaceC1642330sjM roomDataService, AssetsInterceptorNew assetsInterceptorNew, C21045817Hh pkBattlePropCardService, InteractEffectService interactEffectService, C1643550slK giftListSortService, InterfaceC21103617bT revInteractEffectService, C1647440srb receiverService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(giftEventService, "giftEventService");
        Intrinsics.checkNotNullParameter(OpenDialogService, "OpenDialogService");
        Intrinsics.checkNotNullParameter(giftTrayMessageService, "giftTrayMessageService");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        Intrinsics.checkNotNullParameter(assetsService, "assetsService");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(assetsInterceptorNew, "assetsInterceptorNew");
        Intrinsics.checkNotNullParameter(pkBattlePropCardService, "pkBattlePropCardService");
        Intrinsics.checkNotNullParameter(interactEffectService, "interactEffectService");
        Intrinsics.checkNotNullParameter(giftListSortService, "giftListSortService");
        Intrinsics.checkNotNullParameter(revInteractEffectService, "revInteractEffectService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        this.a = context;
        this.b = dataCenter;
        this.c = giftEventService;
        this.d = OpenDialogService;
        this.e = giftTrayMessageService;
        this.f = roomMessageService;
        this.g = assetsService;
        this.h = giftExtraRepo;
        this.i = roomDataService;
        this.j = assetsInterceptorNew;
        this.k = pkBattlePropCardService;
        this.l = interactEffectService;
        this.f3529m = giftListSortService;
        this.n = revInteractEffectService;
        this.o = receiverService;
        this.p = new NextLiveData<>();
        this.q = new NextLiveData<>();
        this.r = new NextLiveData<>();
        this.s = new NextLiveData<>();
        this.f3530t = new NextLiveData<>();
        this.u = new NextLiveData<>();
        this.v = new NextLiveData<>();
        this.w = GiftUtilsKt.LJIIIIZZ();
        this.x = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        this.G = new CompositeDisposable();
        this.H = C21201217rD.LJ().getGiftMessageGiftOpt();
    }
}
