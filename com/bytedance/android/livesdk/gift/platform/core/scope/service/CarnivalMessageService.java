package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C1645850sp2;
import X.C1647180srB;
import X.C21230317vu;
import X.C2481609hD;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC1649530suy;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.model.IGiftPanelTopBar;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.message.model.DisplayPosition;
import com.bytedance.android.livesdk.message.model.ICarnivalTouchMessage;
import com.bytedance.android.livesdk.message.model.IComboTrayInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CarnivalMessageService implements InterfaceC1649530suy {
    public final InterfaceC1641580si9 a;
    public final GiftReceiverRepoService b;
    public final C1647180srB c;
    public final C1645850sp2 d;
    public final InterfaceC1642330sjM e;
    public final CompositeDisposable f;
    public final Map<String, ICarnivalTouchMessage> g;
    public final Map<String, IGiftPanelTopBar> h;
    public final Map<String, IComboTrayInfo> i;
    public final PublishSubject<IComboTrayInfo> j;
    public final PublishSubject<IGiftPanelTopBar> k;
    public final PublishSubject<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final PublishSubject<Unit> f6550m;
    public final PublishSubject<C21230317vu> n;
    public final PublishSubject<C21230317vu> o;
    public String p;

    @Override // X.InterfaceC1649530suy
    public final PublishSubject<C21230317vu> H01() {
        return this.o;
    }

    @Override // X.InterfaceC1649530suy
    public final PublishSubject NN() {
        return this.j;
    }

    @Override // X.InterfaceC1649530suy
    public final PublishSubject<C21230317vu> bw() {
        return this.n;
    }

    @Override // X.InterfaceC1649530suy
    public final String getScene() {
        return this.p;
    }

    @Override // X.InterfaceC1649530suy
    public final PublishSubject<String> ou() {
        return this.l;
    }

    @Override // X.InterfaceC1649530suy
    public final PublishSubject q61() {
        return this.k;
    }

    @Override // X.InterfaceC1649530suy
    public final PublishSubject<Unit> xv() {
        return this.f6550m;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.f.dispose();
    }

    @Override // X.InterfaceC1649530suy
    public final ICarnivalTouchMessage IG0() {
        return (ICarnivalTouchMessage) ((LinkedHashMap) this.g).get(LIZ());
    }

    @Override // X.InterfaceC1649530suy
    public final IComboTrayInfo getComboTrayInfo() {
        return (IComboTrayInfo) ((LinkedHashMap) this.i).get(LIZ());
    }

    @Override // X.InterfaceC1649530suy
    public final IGiftPanelTopBar getGiftPanelTopBar() {
        return (IGiftPanelTopBar) ((LinkedHashMap) this.h).get(LIZ());
    }

    public final String LIZ() {
        String idString;
        String anchorId = this.e.k6().getAnchorId();
        IBaseUser iBaseUserLJIIIIZZ = this.c.LJIIIIZZ();
        if ((iBaseUserLJIIIIZZ == null || (idString = iBaseUserLJIIIIZZ.getIdString()) == null) && (idString = this.d.LIZIZ().getIdString()) == null) {
            Intrinsics.checkNotNull(anchorId);
            return anchorId;
        }
        return idString;
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1641580si9 interfaceC1641580si9 = this.a;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJJJL, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new AnonymousClass1(this), 226)), this.f);
    }

    /* renamed from: com.bytedance.android.livesdk.gift.platform.core.scope.service.CarnivalMessageService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, CarnivalMessageService.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            List listListOf;
            Intrinsics.checkNotNullParameter(p0, "p0");
            CarnivalMessageService carnivalMessageService = (CarnivalMessageService) this.receiver;
            carnivalMessageService.getClass();
            if (p0 instanceof ICarnivalTouchMessage) {
                String strLIZ = carnivalMessageService.LIZ();
                String anchorId = carnivalMessageService.e.k6().getAnchorId();
                try {
                    List<IBaseUser> list = carnivalMessageService.b.LJII().LIZ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((IBaseUserBase) it.next()).getIdString());
                    }
                    listListOf = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    Intrinsics.checkNotNull(anchorId);
                    listListOf.add(0, anchorId);
                } catch (ConcurrentModificationException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.sco.se.car21", "gcuavarec4li", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(anchorId);
                }
                for (Object obj : listListOf) {
                    ICarnivalTouchMessage iCarnivalTouchMessage = (ICarnivalTouchMessage) p0;
                    if (Intrinsics.areEqual(iCarnivalTouchMessage.getCurrentAnchor().getIdString(), obj)) {
                        ICarnivalTouchMessage iCarnivalTouchMessage2 = (ICarnivalTouchMessage) ((LinkedHashMap) carnivalMessageService.g).get(obj);
                        if (iCarnivalTouchMessage2 != null && new Timestamp(iCarnivalTouchMessage2.getTimeStamp()).after(new Timestamp(iCarnivalTouchMessage.getTimeStamp()))) {
                            return;
                        }
                        if ((iCarnivalTouchMessage.getDisplayPosition() & DisplayPosition.GiftPanelTopBar.getValue()) != 0) {
                            carnivalMessageService.h.put(obj, iCarnivalTouchMessage.getGiftPanelTopBar());
                            if (Intrinsics.areEqual(strLIZ, obj)) {
                                carnivalMessageService.k.onNext(iCarnivalTouchMessage.getGiftPanelTopBar());
                            }
                        } else if ((iCarnivalTouchMessage.getDisplayPosition() & DisplayPosition.ComboTray.getValue()) != 0) {
                            carnivalMessageService.i.put(obj, iCarnivalTouchMessage.getComboTrayInfo());
                            carnivalMessageService.j.onNext(iCarnivalTouchMessage.getComboTrayInfo());
                        }
                        carnivalMessageService.g.put(obj, p0);
                        carnivalMessageService.p = iCarnivalTouchMessage.getScene();
                    }
                }
            }
        }
    }

    public CarnivalMessageService(InterfaceC1641580si9 roomMessageService, GiftReceiverRepoService giftReceiverRepoService, C1647180srB giftSelectReceiverService, C1645850sp2 giftRecommendReceiverService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        Intrinsics.checkNotNullParameter(giftReceiverRepoService, "giftReceiverRepoService");
        Intrinsics.checkNotNullParameter(giftSelectReceiverService, "giftSelectReceiverService");
        Intrinsics.checkNotNullParameter(giftRecommendReceiverService, "giftRecommendReceiverService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomMessageService;
        this.b = giftReceiverRepoService;
        this.c = giftSelectReceiverService;
        this.d = giftRecommendReceiverService;
        this.e = roomDataService;
        this.f = new CompositeDisposable();
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        PublishSubject<IComboTrayInfo> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.j = publishSubjectCreate;
        PublishSubject<IGiftPanelTopBar> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.k = publishSubjectCreate2;
        PublishSubject<String> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.l = publishSubjectCreate3;
        PublishSubject<Unit> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.f6550m = publishSubjectCreate4;
        PublishSubject<C21230317vu> publishSubjectCreate5 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate5, "create(...)");
        this.n = publishSubjectCreate5;
        PublishSubject<C21230317vu> publishSubjectCreate6 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate6, "create(...)");
        this.o = publishSubjectCreate6;
    }
}
