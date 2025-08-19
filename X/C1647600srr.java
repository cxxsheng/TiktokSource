package X;

import Y.AConsumerS119S0100000_32;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.chatroom.event.WannaSendGiftEvent;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.GroupAnchorsLynxWrapper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.GiftDialogFragmentV3;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadResType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.ChangeReceiverSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnLocateGiftRequestReceived;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftClientAIIntegratedService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS45S0310000_32;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0srr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647600srr implements C07VH, Observer<KVData> {
    public static final /* synthetic */ int r = 0;
    public final GiftScope a;
    public final Context b;
    public final DataCenter c;
    public final C1647370srU d;
    public final GiftReceiverRepoService e;
    public final GiftPanelViewPreloadService f;
    public final InterfaceC1642330sjM g;
    public final GiftExtraRepo h;
    public final C1645850sp2 i;
    public final C1647180srB j;
    public final GiftClientAIIntegratedService k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public GroupAnchorsLynxWrapper f3534m;
    public GiftDialogFragmentV3 n;
    public LiveDialogFragment o;
    public LocateGiftInfo p;
    public final BehaviorSubject<Long> q;

    public final void LJIIIIZZ() {
        LocateGiftInfo locateGiftInfo = this.p;
        if (locateGiftInfo != null) {
            Intrinsics.checkNotNull(locateGiftInfo);
            if (locateGiftInfo.getTargetPropDefId() > 0) {
                C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
                if (c1642720sjzLIZLLL != null) {
                    LocateGiftInfo locateGiftInfo2 = this.p;
                    Intrinsics.checkNotNull(locateGiftInfo2);
                    c1642720sjzLIZLLL.LIZ(new OnLocateGiftRequestReceived(locateGiftInfo2, 1));
                }
                this.p = null;
            }
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        this.c.observe("cmd_show_gift_relay_dialog", this);
        if (((C1646710sqQ) C1646450sq0.LIZIZ.getValue(null, C1646450sq0.LIZ[0])).LIZ()) {
            this.f3534m = new GroupAnchorsLynxWrapper(this.b);
            this.e.getClass();
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable;
        LiveDialogFragment liveDialogFragment;
        GroupAnchorsLynxWrapper groupAnchorsLynxWrapper;
        GiftDialogFragmentV3 giftDialogFragmentV3;
        GiftDialogFragmentV3 giftDialogFragmentV32 = this.n;
        if (giftDialogFragmentV32 != null && giftDialogFragmentV32.isShowing() && (giftDialogFragmentV3 = this.n) != null) {
            giftDialogFragmentV3.dismiss();
        }
        if (((C1646710sqQ) C1646450sq0.LIZIZ.getValue(null, C1646450sq0.LIZ[0])).LIZ() && (groupAnchorsLynxWrapper = this.f3534m) != null) {
            C17MJ c17mj = groupAnchorsLynxWrapper.LIZIZ;
            if (c17mj != null) {
                c17mj.dispose();
            }
            groupAnchorsLynxWrapper.LIZ();
        }
        LiveDialogFragment liveDialogFragment2 = this.o;
        if (liveDialogFragment2 != null && liveDialogFragment2.isShowing() && (liveDialogFragment = this.o) != null) {
            liveDialogFragment.dismiss();
        }
        LIZ("");
        Disposable disposable2 = this.l;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.l) != null) {
            disposable.dispose();
        }
        this.c.removeObserver(this);
    }

    public final void LIZ(String str) {
        boolean z;
        if (!TextUtils.equals(str, "banner") && !TextUtils.equals(str, "top_container")) {
            z = false;
        } else {
            z = true;
        }
        GiftDialogFragmentV3 giftDialogFragmentV3 = this.n;
        if (giftDialogFragmentV3 != null && giftDialogFragmentV3.isViewValid()) {
            GiftDialogFragmentV3 giftDialogFragmentV32 = this.n;
            if (giftDialogFragmentV32 != null) {
                giftDialogFragmentV32.dismissAllowingStateLoss(z);
            }
            this.n = null;
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            if (key.length() != 0) {
                String key2 = kVData.getKey();
                if (key2.hashCode() == -171438776 && key2.equals("cmd_show_gift_relay_dialog")) {
                    LIZ("");
                }
            }
        }
    }

    public final IBaseUser LIZIZ(String str) {
        String idString;
        IBaseUser owner = null;
        if (str == null) {
            return null;
        }
        IBaseUser owner2 = this.g.k6().getOwner();
        if (owner2 != null && (idString = owner2.getIdString()) != null && Intrinsics.areEqual(idString, str)) {
            owner = this.g.k6().getOwner();
        }
        for (IBaseUser iBaseUser : this.e.LJII().LIZ) {
            if (Intrinsics.areEqual(iBaseUser.getIdString(), str)) {
                return iBaseUser;
            }
        }
        return owner;
    }

    public static void LIZJ(C1647600srr c1647600srr, long j, String source, int i) {
        GiftExtraInfo giftExtraInfoLJIIJ;
        Disposable disposable;
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            source = "";
        }
        c1647600srr.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        if (j > 0 && C1646450sq0.LJIIJJI().LJ()) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            Object objLJFF = null;
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
            }
            GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
            if (giftExtraRepo != null && (giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(j)) != null && giftExtraInfoLJIIJ.getGiftMarketingInfo() != null) {
                Disposable disposable2 = c1647600srr.l;
                if (disposable2 != null && !disposable2.isDisposed() && (disposable = c1647600srr.l) != null) {
                    disposable.dispose();
                }
                c1647600srr.l = Observable.timer(C1646450sq0.LJIIJJI().LIZLLL(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(giftExtraRepo, j, 13), 234));
            }
        }
        c1647600srr.LIZ(source);
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [T, android.content.Context] */
    public final void LJII(C1645230so2 event, boolean z, boolean z2, C1645340soD c1645340soD) {
        Object objLJFF;
        Context context;
        ?? context2;
        String str;
        boolean z3;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.isEmpty(event.LIZLLL) && !TextUtils.isEmpty(event.LJ)) {
            Object objLJFF2 = null;
            if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ, GiftInRoomService.class);
                }
                GiftInRoomService giftInRoomService = (GiftInRoomService) objLJFF2;
                if (giftInRoomService != null) {
                    giftInRoomService.LIZ(1002);
                    return;
                } else {
                    C1644670sn8.LJFF(new C1648160ssl(1002));
                    return;
                }
            }
            if (((C17PT) C658270Pl8.LIZ(C17PT.class)).interceptOperation("recharge")) {
                return;
            }
            C1647620srt c1647620srt = new C1647620srt(0);
            C17ZK.j4.getClass();
            GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
            if (giftPanelScopeLIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1645770sou.class);
            } else {
                objLJFF = null;
            }
            C1645770sou c1645770sou = (C1645770sou) objLJFF;
            if (c1645770sou != null) {
                objLJFF2 = c1645770sou.y;
            }
            String strValueOf = String.valueOf(objLJFF2);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            C1647690ss0 c1647690ss0 = c1647620srt.c;
            KProperty<Object> property = C1647620srt.d[2];
            c1647690ss0.getClass();
            Intrinsics.checkNotNullParameter(property, "property");
            c1647620srt.put(c1647690ss0.LIZ, strValueOf);
            Map<? extends String, ? extends String> map = event.LJIILLIIL;
            if (map != null) {
                c1647620srt.putAll(map);
            }
            if (C1646460sq1.LIZ() == C1646460sq1.LJ) {
                String str2 = event.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(str2, "getChargeReason(...)");
                String str3 = event.LJ;
                Intrinsics.checkNotNullExpressionValue(str3, "getChargeScene(...)");
                long j = event.LJII;
                int i = event.LJIIIZ;
                long j2 = event.LJIIIIZZ;
                long j3 = event.LJIIJ;
                long j4 = event.LJI;
                String str4 = event.LJIIJJI;
                Intrinsics.checkNotNullExpressionValue(str4, "getGiftSendType(...)");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(z2);
                if (interfaceC1641350shmLIZJ != null && (context2 = interfaceC1641350shmLIZJ.getContext()) != 0) {
                    if (context2 instanceof FragmentActivity) {
                        objectRef.element = context2;
                    }
                    if (objectRef.element != 0) {
                        this.g.isAnchor();
                        if (TextUtils.equals("gift_recharge", str3)) {
                            str = "click";
                        } else {
                            str = "call";
                        }
                        if (j4 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                        if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
                            value = "";
                        }
                        C21155217jn c21155217jn = new C21155217jn(true, str2, null, j4, z3, 0, 0, str3, str, new C21150017ix(value, str4, j3, j2, j, i, c1647620srt, c1645340soD), null, null, null, 31844);
                        GiftDialogFragmentV3 giftDialogFragmentV3 = this.n;
                        if (giftDialogFragmentV3 != null) {
                            giftDialogFragmentV3.onShowRechargePanel();
                        }
                        C2005707me.LIZ(0L, false, new ALambdaS45S0310000_32(this, (C1647600srr) objectRef, (Ref.ObjectRef<FragmentActivity>) c21155217jn, (C21155217jn) z, false), 7);
                        return;
                    }
                    return;
                }
                return;
            }
            InterfaceC1641350shm interfaceC1641350shmLIZJ2 = C1644670sn8.LIZJ(false);
            if (interfaceC1641350shmLIZJ2 == null || (context = interfaceC1641350shmLIZJ2.getContext()) == null || !(context instanceof Activity)) {
                return;
            }
            ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).openWallet((Activity) context);
            return;
        }
        ALogger.e("ttlive_gift_open_dialog", "charge_reason or charge_scene is empty!");
    }

    public final void LIZLLL(IBaseUser iBaseUser, LocateGiftInfo locateGiftInfo, long j, Bundle bundle, WannaSendGiftEvent originEvent) throws Throwable {
        boolean z;
        boolean z2;
        InterfaceC1647770ss8 interfaceC1647770ss8;
        boolean z3;
        String string;
        boolean zBooleanValue;
        InterfaceC1162204Zt<C1642320sjL> interfaceC1162204ZtWl1;
        C1642320sjL value;
        String string2;
        LiveDialogFragment liveDialogFragmentLJFF;
        Object objLJFF;
        IRoomAuthStatus.IOffReason offReason;
        String gift;
        Disposable disposable;
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        Intrinsics.checkNotNullParameter(originEvent, "originEvent");
        IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
        Disposable disposable2 = this.l;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.l) != null) {
            disposable.dispose();
        }
        if (iRoomLJIIIIZZ == null || iRoomLJIIIIZZ.getOwner() == null) {
            return;
        }
        IRoomAuthStatus roomAuthStatus = iRoomLJIIIIZZ.getRoomAuthStatus();
        if (roomAuthStatus != null && !roomAuthStatus.isEnableGift()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            IRoomAuthStatus roomAuthStatus2 = iRoomLJIIIIZZ.getRoomAuthStatus();
            if (roomAuthStatus2 != null && (offReason = roomAuthStatus2.getOffReason()) != null && (gift = offReason.getGift()) != null && gift.length() != 0) {
                C21198317qk.LIZIZ(gift, 0);
                return;
            } else {
                C21198317qk.LIZ(R.string.__res_0x7f119549, 0);
                return;
            }
        }
        LiveDialogFragment liveDialogFragment = this.o;
        if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
            C1644670sn8.LJFF(new C1647740ss5(locateGiftInfo));
            return;
        }
        GiftDialogFragmentV3 giftDialogFragmentV3 = this.n;
        if (giftDialogFragmentV3 != null && giftDialogFragmentV3.isShowing() && 1 != 0) {
            C17ZK.j4.getClass();
            GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
            if (giftPanelScopeLIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, GiftSearchDataStore.class);
            } else {
                objLJFF = null;
            }
            GiftSearchDataStore giftSearchDataStore = (GiftSearchDataStore) objLJFF;
            if (C1646760sqV.LIZIZ() && giftSearchDataStore != null && giftSearchDataStore.LJIILIIL()) {
                giftSearchDataStore.back();
            }
            C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
            if (c1642720sjzLIZLLL != null) {
                c1642720sjzLIZLLL.LIZ(new OnLocateGiftRequestReceived(locateGiftInfo, 2));
            }
        }
        if (locateGiftInfo.getTargetPageType() == 100) {
            return;
        }
        if (((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().childrenManagerForbidWalletFunctions()) {
            C1478810oTc.LIZ(this.b, R.string.__res_0x7f119372);
            return;
        }
        if (((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).isNeedProtectUnderage()) {
            C21198317qk.LIZ(R.string.__res_0x7f11a3fc, 0);
            return;
        }
        ((InterfaceC1617460s5F) C658270Pl8.LIZ(InterfaceC1617460s5F.class)).qB0(((C937350aOI) C1646460sq1.LIZIZ.getValue(null, C1646460sq1.LIZ[0])).LIZLLL);
        Context context = this.b;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1647940ssP c1647940ssP = (C1647940ssP) ViewModelProviders.of((FragmentActivity) context).get(C1647940ssP.class);
        c1647940ssP.al1(this.b, this.c);
        C1644670sn8.LJFF(C1647780ss9.LIZIZ);
        if (iBaseUser != null) {
            this.j.LIZIZ(iBaseUser, ChangeReceiverSource.Other);
        } else if (this.d.LJIIIIZZ()) {
            String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
            List<IBaseUser> list = this.e.LJII().LIZ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(((IBaseUserBase) obj).getIdString(), idString)) {
                    arrayList.add(obj);
                }
            }
            this.d.LIZIZ(arrayList);
        }
        if (C1644670sn8.LIZJ(false) != null && (this.b instanceof FragmentActivity)) {
            LiveDialogFragment liveDialogFragment2 = this.o;
            if (liveDialogFragment2 != null) {
                liveDialogFragment2.dismiss();
            }
            InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
            if (interfaceC1641350shmLIZJ != null) {
                liveDialogFragmentLJFF = interfaceC1641350shmLIZJ.LJFF(this.b, locateGiftInfo, c1647940ssP, this.c);
            } else {
                liveDialogFragmentLJFF = null;
            }
            this.o = liveDialogFragmentLJFF;
            if (liveDialogFragmentLJFF != null) {
                Intrinsics.checkNotNull(liveDialogFragmentLJFF);
                Context context2 = this.b;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager = ((FragmentActivity) context2).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                liveDialogFragmentLJFF.show(supportFragmentManager, "ReplaceGiftDialog");
                return;
            }
        }
        this.c.lambda$put$1("data_gift_group_id", Long.valueOf(j));
        if (this.b instanceof FragmentActivity) {
            if (this.e.LJIL()) {
                this.e.LJJIIJZLJL();
            }
            GiftDialogFragmentV3 giftDialogFragmentV32 = this.n;
            if (giftDialogFragmentV32 != null && giftDialogFragmentV32.isShowing()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (bundle != null && (string2 = bundle.getString("gift_show_from")) != null && !Intrinsics.areEqual(string2, "bottom_tab") && !Intrinsics.areEqual(string2, "recharge_panel")) {
                    HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> map = GiftPreloadManager.LIZ;
                    GiftPreloadManager.LIZIZ(C1647790ssA.LIZ);
                }
                IBaseUser iBaseUserLJIIIIZZ = this.j.LJIIIIZZ();
                if (iBaseUserLJIIIIZZ == null) {
                    iBaseUserLJIIIIZZ = this.i.LIZIZ();
                }
                C1647670sry c1647670sry = GiftExtraRepo.r;
                c1647670sry.getClass();
                if (GiftExtraRepo.u.getValue(c1647670sry, C1647670sry.LIZ[1]).booleanValue()) {
                    this.h.LJJ(CollectionsKt__CollectionsKt.emptyList(), "giftPanelOpen", iBaseUserLJIIIIZZ, AFLambdaS330S0000000_32.get$arr$(139));
                }
                GiftListRepo.LIZ.getClass();
                if (((Boolean) GiftListRepo.LJIIIIZZ.getValue()).booleanValue()) {
                    ReceiverType receiverTypeLJII = this.j.LJII(iBaseUserLJIIIIZZ);
                    Boolean bool = (Boolean) this.c.get("data_is_anchor", (String) Boolean.FALSE);
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    int iLIZLLL = GiftUtilsKt.LIZLLL(receiverTypeLJII);
                    long targetGiftId = locateGiftInfo.getTargetGiftId();
                    if (targetGiftId == -1) {
                        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                        if (giftContextLIZIZ != null && (interfaceC1162204ZtWl1 = giftContextLIZIZ.wl1()) != null && (value = interfaceC1162204ZtWl1.getValue()) != null) {
                            targetGiftId = value.LIZ;
                        } else {
                            targetGiftId = -1;
                        }
                    }
                    C1641010shE.LIZ(3, this.g.k6(), zBooleanValue, iLIZLLL, targetGiftId, iBaseUserLJIIIIZZ, null);
                }
                GiftDialogFragmentV3 giftDialogFragmentV33 = this.n;
                if (giftDialogFragmentV33 != null) {
                    giftDialogFragmentV33.dismiss();
                }
                this.n = null;
                C1647830ssE c1647830ssE = GiftDialogFragmentV3.Companion;
                Context context3 = this.b;
                boolean zLJIIJ = C1641980sin.LJIIJ();
                boolean zLJII = C1641980sin.LJII();
                DataCenter liveDataCenter = this.c;
                GiftScope scope = this.a;
                c1647830ssE.getClass();
                Intrinsics.checkNotNullParameter(context3, "context");
                Intrinsics.checkNotNullParameter(liveDataCenter, "liveDataCenter");
                Intrinsics.checkNotNullParameter(scope, "scope");
                GiftDialogFragmentV3 giftDialogFragmentV34 = new GiftDialogFragmentV3();
                giftDialogFragmentV34.mContext = context3;
                giftDialogFragmentV34.setVertical(zLJIIJ);
                giftDialogFragmentV34.mLocateGiftInfo = locateGiftInfo;
                giftDialogFragmentV34.mIsAnchor = zLJII;
                if (zLJIIJ && (zLJII || DigHoleScreenUtil.LIZIZ(context3, zLJIIJ, zLJII))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                giftDialogFragmentV34.mIsNeedShowStatusBar = z3;
                giftDialogFragmentV34.mLiveDataCenter = liveDataCenter;
                giftDialogFragmentV34.giftScope = scope;
                giftDialogFragmentV34.logExtra = bundle;
                giftDialogFragmentV34.panelTriggerAt = originEvent.createTs;
                if (bundle != null) {
                    string = bundle.getString("gift_show_from");
                } else {
                    string = null;
                }
                giftDialogFragmentV34.fromPreview = TextUtils.equals(string, "icon_feed");
                this.n = giftDialogFragmentV34;
                FragmentManager supportFragmentManager2 = ((FragmentActivity) this.b).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                giftDialogFragmentV34.show(supportFragmentManager2, "GiftDialogFragmentV3");
            }
            RxBus.LIZJ().LIZ(new C1480090oVg(1, 2));
            String string3 = null;
            C1649330sue.LJJIJIIJIL.setValue(null, C1649330sue.LIZ[33], Boolean.TRUE);
            if (bundle != null) {
                string3 = bundle.getString("gift_show_from");
            }
            if (TextUtils.equals(string3, "icon_feed") && (interfaceC1647770ss8 = (InterfaceC1647770ss8) C658270Pl8.LIZ(InterfaceC1647770ss8.class)) != null) {
                interfaceC1647770ss8.showInteractionMask(iRoomLJIIIIZZ.getIdStr());
            }
        }
    }

    public C1647600srr(GiftScope scope, Context context, DataCenter dataCenter, C1647370srU allMicService, GiftReceiverRepoService receiverRepoService, GiftPanelViewPreloadService panelPreloadService, InterfaceC1642330sjM roomDataService, GiftExtraRepo giftExtraRepo, C1645850sp2 recommendReceiverService, C1647180srB selectReceiverService, GiftClientAIIntegratedService giftClientAiIntegratedService) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(receiverRepoService, "receiverRepoService");
        Intrinsics.checkNotNullParameter(panelPreloadService, "panelPreloadService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(recommendReceiverService, "recommendReceiverService");
        Intrinsics.checkNotNullParameter(selectReceiverService, "selectReceiverService");
        Intrinsics.checkNotNullParameter(giftClientAiIntegratedService, "giftClientAiIntegratedService");
        this.a = scope;
        this.b = context;
        this.c = dataCenter;
        this.d = allMicService;
        this.e = receiverRepoService;
        this.f = panelPreloadService;
        this.g = roomDataService;
        this.h = giftExtraRepo;
        this.i = recommendReceiverService;
        this.j = selectReceiverService;
        this.k = giftClientAiIntegratedService;
        BehaviorSubject<Long> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.q = behaviorSubjectCreate;
    }

    public static void LJFF(C1647600srr c1647600srr, int i, long j, String toUserId, Bundle bundle, int i2, JSONObject jSONObject, String str, boolean z, String str2, long j2, int i3) throws Throwable {
        LocateGiftInfo locateGiftInfoLIZIZ;
        IBaseUser user;
        GiftContext giftContextLIZIZ;
        InterfaceC1162704Zy<Bundle> interfaceC1162704ZyNl1;
        long j3 = j2;
        String refId = str2;
        boolean z2 = z;
        if ((i3 & 128) != 0) {
            z2 = false;
        }
        String str3 = "";
        if ((i3 & 256) != 0) {
            refId = "";
        }
        if ((i3 & 512) != 0) {
            j3 = -1;
        }
        c1647600srr.getClass();
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Object objLJFF = null;
        if (j > 0) {
            IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(j, null);
            if (str != null) {
                str3 = str;
            }
            locateGiftInfoLIZIZ = locateGiftInfo;
            LocateGiftInfo locateGiftInfo = new LocateGiftInfo(i, j, "", 2, true, i2, str3, "", refId);
            if (iGiftLJIIIIZZ == null || !iGiftLJIIIIZZ.isDisplayedOnPanel()) {
                c1647600srr.p = locateGiftInfoLIZIZ;
            }
        } else if (j3 > 0) {
            locateGiftInfoLIZIZ = new LocateGiftInfo(i, "", 2, true, j3);
            GiftManagerKt.LIZ.getClass();
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, PropListService.class);
            }
            PropListService propListService = (PropListService) objLJFF;
            if (propListService == null || propListService.LIZJ(Long.valueOf(j3)) == null) {
                c1647600srr.p = locateGiftInfoLIZIZ;
            }
        } else {
            LocateGiftInfo.Companion.getClass();
            locateGiftInfoLIZIZ = C1647710ss2.LIZIZ(i);
            C1643210skm c1643210skm = c1647600srr.k.b;
            if (c1643210skm != null && c1643210skm.LIZ > 0 && c1643210skm.LIZJ > 0 && System.currentTimeMillis() - c1643210skm.LIZIZ < c1643210skm.LIZJ) {
                locateGiftInfoLIZIZ = new LocateGiftInfo(0, c1643210skm.LIZ, "寻找礼物失败啦～重新打开礼物栏试试", 0, true, 0);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openGiftDialog giftId=");
        sb.append(j);
        sb.append(" extra=");
        sb.append(bundle);
        sb.append(", ");
        sb.append(jSONObject);
        sb.append(" syncOpen=");
        sb.append(z2);
        C21223317um.LIZ("ttlive_gift_open_dialog", StringBuilderCache.release(sb));
        if (z2) {
            WannaSendGiftEvent wannaSendGiftEvent = new WannaSendGiftEvent((IBaseUser) null, locateGiftInfoLIZIZ, bundle, toUserId, i, jSONObject);
            Bundle giftLogExtra = wannaSendGiftEvent.getGiftLogExtra();
            if (giftLogExtra != null && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1162704ZyNl1 = giftContextLIZIZ.nl1()) != null) {
                interfaceC1162704ZyNl1.setValue(giftLogExtra);
            }
            if (wannaSendGiftEvent.isPreferUseUserId()) {
                user = c1647600srr.LIZIZ(wannaSendGiftEvent.getUserId());
                if (user == null) {
                    user = wannaSendGiftEvent.getUser();
                }
            } else {
                user = wannaSendGiftEvent.getUser();
                if (user == null) {
                    user = c1647600srr.LIZIZ(wannaSendGiftEvent.getUserId());
                }
            }
            LocateGiftInfo locateGiftInfo2 = wannaSendGiftEvent.getLocateGiftInfo();
            Intrinsics.checkNotNullExpressionValue(locateGiftInfo2, "getLocateGiftInfo(...)");
            c1647600srr.LIZLLL(user, locateGiftInfo2, wannaSendGiftEvent.getGroupId(), wannaSendGiftEvent.getGiftLogExtra(), wannaSendGiftEvent);
            c1647600srr.c.lambda$put$1("data_gift_send_extra", wannaSendGiftEvent.getGiftSendExtra());
            return;
        }
        RxBus.LIZJ().LIZ(new WannaSendGiftEvent((IBaseUser) null, locateGiftInfoLIZIZ, bundle, toUserId, i, jSONObject));
    }
}
