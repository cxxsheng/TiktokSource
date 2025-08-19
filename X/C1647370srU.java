package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.ChangeReceiverSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverSwitchHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeAllMic;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeMultiSendReceiver;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftLogService;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0srU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647370srU implements C07VH, InterfaceC1647360srT {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final GiftReceiverRepoService a;
    public final GiftScope b;
    public final GiftLogService c;
    public final InterfaceC1642330sjM d;
    public List<? extends IBaseUser> e;
    public final C1647380srV f;

    public final List<IBaseUser> LJII() {
        if (!LJIIIIZZ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return this.e;
    }

    @Override // X.C07VH
    public final void onStop() {
        GiftReceiverRepoService giftReceiverRepoService = this.a;
        giftReceiverRepoService.getClass();
        ((ArrayList) giftReceiverRepoService.n).remove(this);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1647370srU.class, "allMicScene", "getAllMicScene()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        g = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final boolean LJFF() {
        return getValue(this, g[0]).booleanValue();
    }

    public final boolean LJIIIIZZ() {
        if (!this.a.LIZLLL(2) || this.a.LIZLLL(4)) {
            return false;
        }
        return LJFF();
    }

    public final void LIZLLL() {
        this.e = CollectionsKt__CollectionsKt.emptyList();
        boolean zLJFF = LJFF();
        setValue(this, g[0], Boolean.FALSE);
        C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
        if (c1642720sjzLIZLLL != null) {
            c1642720sjzLIZLLL.LIZ(new ChangeAllMic(zLJFF, LJFF()));
        }
    }

    @Override // X.InterfaceC1647360srT
    public final void LIZ() {
        if (LJFF()) {
            List<IBaseUser> list = this.a.LJII().LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((IBaseUserBase) it.next()).getIdString());
            }
            List<? extends IBaseUser> list2 = this.e;
            if (list2 != null && !list2.isEmpty()) {
                List<? extends IBaseUser> list3 = this.e;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list3) {
                    if (arrayList.contains(((IBaseUserBase) obj).getIdString())) {
                        arrayList2.add(obj);
                    }
                }
                this.e = arrayList2;
            } else {
                this.e = list;
            }
            C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
            if (c1642720sjzLIZLLL != null) {
                c1642720sjzLIZLLL.LIZ(new ChangeMultiSendReceiver(this.e));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C07VH
    public final void onStart() {
        GiftReceiverRepoService giftReceiverRepoService = this.a;
        giftReceiverRepoService.getClass();
        ((ArrayList) giftReceiverRepoService.n).add(this);
        if (GiftReceiverSwitchHelper.LIZIZ()) {
            Boolean bool = (Boolean) ((C651402Zh) C1649330sue.LJJI.getValue(null, C1649330sue.LIZ[23])).get(String.valueOf(this.d.k6().getRoomId()));
            if (bool != null) {
                setValue(this, g[0], Boolean.valueOf(bool.booleanValue()));
            }
            C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
            if (c1642720sjzLIZLLL != null) {
                c1642720sjzLIZLLL.LIZ(new ChangeAllMic(LJFF(), LJFF()));
            }
        }
    }

    public final void LIZIZ(List<? extends IBaseUser> receiverList) {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(receiverList, "receiverList");
        this.e = receiverList;
        boolean zLJFF = LJFF();
        setValue(this, g[0], Boolean.TRUE);
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1649250suW.class);
        } else {
            objLJFF = null;
        }
        C1649250suW c1649250suW = (C1649250suW) objLJFF;
        if (c1649250suW != null) {
            c1649250suW.LJIIIZ(c1649250suW.h);
        }
        C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
        if (c1642720sjzLIZLLL != null) {
            c1642720sjzLIZLLL.LIZ(new ChangeAllMic(zLJFF, LJFF()));
        }
        C1642720sjz c1642720sjzLIZLLL2 = C1641900sif.LIZLLL();
        if (c1642720sjzLIZLLL2 != null) {
            c1642720sjzLIZLLL2.LIZ(new ChangeMultiSendReceiver(this.e));
        }
    }

    public final void LIZJ(List<String> userIds) {
        Object objLJFF;
        String idString;
        InterfaceC1162704Zy<IRoom> interfaceC1162704ZyFl1;
        IBaseUser iBaseUser;
        Intrinsics.checkNotNullParameter(userIds, "userIds");
        List<IBaseUser> list = this.a.LJII().LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (userIds.contains(((IBaseUserBase) obj).getIdString())) {
                arrayList.add(obj);
            }
        }
        IRoom value = null;
        if (!arrayList.isEmpty()) {
            boolean zLJIIIIZZ = LJIIIIZZ();
            C17ZK.j4.getClass();
            GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
            if (giftPanelScopeLIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1649250suW.class);
            } else {
                objLJFF = null;
            }
            C1649250suW c1649250suW = (C1649250suW) objLJFF;
            if (c1649250suW == null || (iBaseUser = c1649250suW.h) == null || (idString = iBaseUser.getIdString()) == null) {
                idString = "";
            }
            LIZIZ(arrayList);
            GiftReceiverRepoService giftReceiverRepoService = this.a;
            IBaseUser owner = this.d.k6().getOwner();
            if (owner == null) {
                owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
            }
            ReceiverType receiverType = ReceiverType.AllMic;
            giftReceiverRepoService.LJJIJIIJIL(owner, receiverType);
            String strChangeMode2String = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(C20866216eH.LIZ());
            GiftLogService giftLogService = this.c;
            String idString2 = ((IBaseUserBase) arrayList.get(0)).getIdString();
            int size = arrayList.size();
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyFl1 = giftContextLIZIZ.Fl1()) != null) {
                value = interfaceC1162704ZyFl1.getValue();
            }
            giftLogService.LJIIJ(idString, idString2, zLJIIIIZZ, size, value, strChangeMode2String, this.a.LJII().LIZ, receiverType, !zLJIIIIZZ, ChangeReceiverSource.ReceiverPanel, arrayList);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0srV] */
    public C1647370srU(GiftReceiverRepoService giftReceiverRepoService, GiftScope scope, GiftLogService logService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(giftReceiverRepoService, "giftReceiverRepoService");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(logService, "logService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = giftReceiverRepoService;
        this.b = scope;
        this.c = logService;
        this.d = roomDataService;
        this.e = CollectionsKt__CollectionsKt.emptyList();
        final Boolean bool = Boolean.FALSE;
        this.f = new ObservableProperty<Boolean>(bool) { // from class: X.0srV
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) throws Throwable {
                Intrinsics.checkNotNullParameter(property, "property");
                if (bool2.booleanValue() != bool3.booleanValue()) {
                    final C1647370srU c1647370srU = this;
                    c1647370srU.getClass();
                    if (GiftReceiverSwitchHelper.LIZIZ()) {
                        final String strValueOf = String.valueOf(c1647370srU.d.k6().getRoomId());
                        Single.create(new SingleOnSubscribe() { // from class: X.0seN
                            @Override // io.reactivex.SingleOnSubscribe
                            public final void subscribe(SingleEmitter<Object> it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                Preference preference = C1649330sue.LJJI;
                                KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
                                C651402Zh c651402Zh = (C651402Zh) preference.getValue(null, kPropertyArr[23]);
                                c651402Zh.put(strValueOf, Boolean.valueOf(c1647370srU.LJFF()));
                                preference.setValue(null, kPropertyArr[23], c651402Zh);
                            }
                        }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
                    }
                }
            }
        };
    }
}
