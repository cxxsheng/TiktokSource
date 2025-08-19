package com.bytedance.android.live.revlink.link.domain.service;

import X.AbstractC20930516oe;
import X.AbstractC20975316vs;
import X.AbstractC284170AyC;
import X.AnonymousClass1700;
import X.C07VH;
import X.C0QFA;
import X.C1639270seQ;
import X.C170D;
import X.C170P;
import X.C171M;
import X.C17AR;
import X.C17F4;
import X.C183P;
import X.C20864816e3;
import X.C20868116ea;
import X.C20875616fn;
import X.C20889616i3;
import X.C20893616ih;
import X.C20900316jm;
import X.C20956516sq;
import X.C20970916vA;
import X.C20971016vB;
import X.C20971516vG;
import X.C20971816vJ;
import X.C20973116vW;
import X.C20973216vX;
import X.C20974816vn;
import X.C20975916vy;
import X.C20976116w0;
import X.C20976216w1;
import X.C20976316w2;
import X.C20976416w3;
import X.C20976516w4;
import X.C20976616w5;
import X.C20976816w7;
import X.C20976916w8;
import X.C20977616wF;
import X.C20977716wG;
import X.C20979616wZ;
import X.C21029517Ba;
import X.C21034117Cu;
import X.C21041717Fs;
import X.C21042017Fv;
import X.C21223317um;
import X.C212670184j;
import X.C212671184k;
import X.C212672184l;
import X.C212673184m;
import X.C212674184n;
import X.C212675184o;
import X.C212676184p;
import X.C212677184q;
import X.C212678184r;
import X.C212679184s;
import X.C212680184t;
import X.C212681184u;
import X.C212682184v;
import X.C284150AyA;
import X.C284180AyD;
import X.InterfaceC1487320ohL;
import X.InterfaceC1628390sMs;
import X.InterfaceC1641590siA;
import X.InterfaceC20889516i2;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20912116lg;
import X.InterfaceC20944616qv;
import X.InterfaceC20951616s3;
import X.InterfaceC20968816up;
import Y.AObjectS521S0100000_43;
import android.graphics.RectF;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.MultiDynamicManager;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.context.MultiDynamicContextImpl;
import com.bytedance.android.live.revlink.impl.multianchor.model.WindowType;
import com.bytedance.android.live.revlink.link.biz.component.AudioPunishComponent;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import com.bytedance.android.livesdk.model.RevSeiRegion;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class RevLinkDomainAudienceService implements C07VH, InterfaceC20889516i2 {
    public final C20974816vn a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC1641590siA c;
    public final InterfaceC1628390sMs d;
    public final RevLinkBizScopeAudienceLaunchService e;
    public final CompositeDisposable f;
    public final C20973116vW g;
    public final PkBaseDataContext h;
    public final C20893616ih i;
    public final C20973216vX j;
    public final C20976416w3 k;
    public AudioPunishComponent l;

    /* renamed from: m, reason: collision with root package name */
    public final MultiDynamicContextImpl f6147m;
    public final MultiDynamicManager n;

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    /* renamed from: com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAudienceService$onStart$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass3(Object obj) {
            super(0, obj, RevLinkDomainAudienceService.class, "onSwitchScene", "onSwitchScene()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RevLinkDomainAudienceService revLinkDomainAudienceService = (RevLinkDomainAudienceService) this.receiver;
            revLinkDomainAudienceService.getClass();
            if (!C20864816e3.LIZ()) {
                revLinkDomainAudienceService.n.LJIILL();
                revLinkDomainAudienceService.h.kl1();
                revLinkDomainAudienceService.n.LJIILIIL();
            }
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAudienceService$onStart$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass5(Object obj) {
            super(0, obj, PkBaseDataContext.class, "onResume", "onResume()V", 0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((PkBaseDataContext) this.receiver).onResume();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAudienceService$onStart$6, reason: invalid class name */
    public /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass6(Object obj) {
            super(0, obj, PkBaseDataContext.class, "onPause", "onPause()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PkBaseDataContext pkBaseDataContext = (PkBaseDataContext) this.receiver;
            pkBaseDataContext.y1 = true;
            if (pkBaseDataContext.cl1().LIZ()) {
                pkBaseDataContext.C1 = System.currentTimeMillis();
            }
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        this.n.q = this.a.U2();
        DisposableKt.bind(C17AR.LIZLLL(this.a.KJ0(), new AnonymousClass1(this)), this.f);
        this.f6147m.LJIILIIL();
        this.n.LJIILIIL();
        C20956516sq c20956516sq = C20956516sq.LIZ;
        c20956516sq.getClass();
        if (!((Boolean) C20956516sq.LJFF.getValue(c20956516sq, C20956516sq.LIZIZ[3])).booleanValue()) {
            this.a.LJJLJLI().LIZJ(4, "multi_anchor_link_widget_create");
        }
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.y().lF0(), new AnonymousClass2(this)), this.f);
        this.i.getChannelId().setValue(Long.valueOf(this.a.getChannelID()));
        DisposableKt.bind(C17AR.LJI(this.a.LJJIII(), new AnonymousClass3(this)), this.f);
        AudioPunishComponent audioPunishComponent = new AudioPunishComponent(this.a, this.b, this.h, null);
        this.l = audioPunishComponent;
        audioPunishComponent.LIZIZ();
        RevLinkBizScopeAudienceLaunchService revLinkBizScopeAudienceLaunchService = this.e;
        DisposableKt.bind(C17AR.LJI(revLinkBizScopeAudienceLaunchService.a.LJJIII(), new AObjectS521S0100000_43(revLinkBizScopeAudienceLaunchService, 7)), revLinkBizScopeAudienceLaunchService.c);
        revLinkBizScopeAudienceLaunchService.LIZ("startBizScope");
        DisposableKt.bind(this.a.f(new AnonymousClass4(this)), this.f);
        this.i.La().setValue(Boolean.valueOf(C21034117Cu.LIZIZ()));
        DisposableKt.bind(this.a.gd(new AnonymousClass5(this.h), new AnonymousClass6(this.h)), this.f);
    }

    @Override // X.C07VH
    public final void onStop() {
        LiveData<AbstractC20930516oe> liveDataN61;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        this.f.clear();
        MultiDynamicContextImpl multiDynamicContextImpl = this.f6147m;
        multiDynamicContextImpl.j.clear();
        multiDynamicContextImpl.f6095m.c.clear();
        C20971016vB c20971016vB = multiDynamicContextImpl.p;
        c20971016vB.f4339m.clear();
        InterfaceC20944616qv interfaceC20944616qv = c20971016vB.g;
        if (interfaceC20944616qv != null) {
            interfaceC20944616qv.LJII(c20971016vB.E);
        }
        InterfaceC20951616s3 interfaceC20951616s3 = c20971016vB.j;
        if (interfaceC20951616s3 != null) {
            interfaceC20951616s3.LJII(c20971016vB.F);
        }
        PkAnchorLauncher pkAnchorLauncherZk1 = c20971016vB.e.zk1();
        if (pkAnchorLauncherZk1 != null && (mutableLiveData2 = pkAnchorLauncherZk1.LJIJ) != null) {
            mutableLiveData2.removeObserver(c20971016vB.A);
        }
        PkAnchorLauncher pkAnchorLauncherZk12 = c20971016vB.e.zk1();
        if (pkAnchorLauncherZk12 != null && (mutableLiveData = pkAnchorLauncherZk12.LJIJJ) != null) {
            mutableLiveData.removeObserver(c20971016vB.B);
        }
        c20971016vB.e.v20().removeObserver(c20971016vB.C);
        c20971016vB.e.V00();
        C20970916vA c20970916vA = multiDynamicContextImpl.q;
        MutableLiveData<Boolean> mutableLiveData3 = c20970916vA.B;
        if (mutableLiveData3 != null) {
            mutableLiveData3.removeObserver(c20970916vA.C);
        }
        C20875616fn c20875616fnLIZIZ = c20970916vA.LIZIZ();
        if (c20875616fnLIZIZ != null) {
            InterfaceC20912116lg interfaceC20912116lg = c20970916vA.e;
            if (interfaceC20912116lg != null && (liveDataN61 = interfaceC20912116lg.n61()) != null) {
                liveDataN61.removeObserver(c20875616fnLIZIZ.h);
            }
            Disposable disposable = c20875616fnLIZIZ.f;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        InterfaceC20944616qv interfaceC20944616qv2 = c20970916vA.g;
        if (interfaceC20944616qv2 != null) {
            interfaceC20944616qv2.LJII(c20970916vA.E);
        }
        InterfaceC20951616s3 interfaceC20951616s32 = c20970916vA.i;
        if (interfaceC20951616s32 != null) {
            interfaceC20951616s32.LJII(c20970916vA.F);
        }
        this.n.LJIILL();
        AudioPunishComponent audioPunishComponent = this.l;
        if (audioPunishComponent != null) {
            audioPunishComponent.detach();
        }
        this.a.y().HD().setValue(Boolean.TRUE);
    }

    /* renamed from: com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAudienceService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<RevSeiFrame, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, RevLinkDomainAudienceService.class, "onSeiFrameChange", "onSeiFrameChange(Lcom/bytedance/android/live/revenue/common/player/vendor/link/RevSeiFrame;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RevSeiFrame revSeiFrame) {
            invoke2(revSeiFrame);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(RevSeiFrame revSeiFrame) {
            RevLinkDomainAudienceService revLinkDomainAudienceService = (RevLinkDomainAudienceService) this.receiver;
            if (revSeiFrame == null) {
                revLinkDomainAudienceService.getClass();
                return;
            }
            MultiDynamicContextImpl multiDynamicContextImpl = revLinkDomainAudienceService.f6147m;
            String str = revSeiFrame.LIZ;
            multiDynamicContextImpl.getClass();
            if (str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null)) {
                return;
            }
            C20971016vB c20971016vB = multiDynamicContextImpl.p;
            c20971016vB.getClass();
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null)) {
                c20971016vB.D = str;
            }
            C20970916vA c20970916vA = multiDynamicContextImpl.q;
            c20970916vA.getClass();
            if (str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null)) {
                return;
            }
            c20970916vA.p = str;
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAudienceService$onStart$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C20977716wG, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, RevLinkDomainAudienceService.class, "onInteractStatusUpdate", "onInteractStatusUpdate(Lcom/bytedance/android/live/datacenter/InteractStatus;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C20977716wG c20977716wG) {
            invoke2(c20977716wG);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C20977716wG c20977716wG) {
            List<RevSeiRegion> listLIZLLL;
            boolean z;
            AbstractC20975316vs c20976316w2;
            String strLIZIZ;
            Integer numValueOf;
            String strLIZIZ2;
            String strLIZIZ3;
            String strLIZIZ4;
            String strLIZIZ5;
            String strLIZIZ6;
            String strLIZIZ7;
            String strLIZIZ8;
            String strLIZIZ9;
            String strLIZIZ10;
            String strLIZIZ11;
            String strLIZIZ12;
            String strLIZIZ13;
            String strLIZIZ14;
            String strLIZIZ15;
            String strLIZIZ16;
            String interactId;
            C20971516vG c20971516vG;
            int windowType;
            IBaseUser user;
            String strLIZ;
            RevLinkDomainAudienceService revLinkDomainAudienceService = (RevLinkDomainAudienceService) this.receiver;
            if (c20977716wG == null) {
                revLinkDomainAudienceService.getClass();
                return;
            }
            if (revLinkDomainAudienceService.k.e) {
                return;
            }
            Lazy<RevSeiFrame> lazy = RevSeiFrame.LJJIIJ;
            RevSeiFrame revSeiFrameLIZ = C284150AyA.LIZ(c20977716wG.LIZJ, false, 6);
            C21042017Fv c21042017FvLIZ = revSeiFrameLIZ.LIZ();
            if (c21042017FvLIZ == null) {
                return;
            }
            C20979616wZ c20979616wZ = new C20979616wZ(c20977716wG);
            RectF rectF = c20977716wG.LIZIZ;
            C20973116vW c20973116vW = revLinkDomainAudienceService.g;
            c20973116vW.getClass();
            if (C20956516sq.LIZ.LIZIZ() && revSeiFrameLIZ.LJI()) {
                listLIZLLL = c21042017FvLIZ.LJI();
            } else {
                listLIZLLL = c21042017FvLIZ.LIZLLL();
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
            Iterator<T> it = listLIZLLL.iterator();
            int i = 0;
            while (true) {
                String str = "";
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RevSeiRegion revSeiRegion = (RevSeiRegion) next;
                RectF rectF2 = new RectF(C21029517Ba.LIZ(new RectF((float) revSeiRegion.getX(), (float) revSeiRegion.getY(), (float) (revSeiRegion.getX() + revSeiRegion.getWidth()), (float) (revSeiRegion.getY() + revSeiRegion.getHeight())), revSeiFrameLIZ.LJFF()));
                c20979616wZ.LIZ.LIZ.mapRect(rectF2);
                RectF rectF3 = new RectF(RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(rectF2.left, 0.0f), c20973116vW.a.LJIJJLI()), RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(rectF2.top, 0.0f), c20973116vW.a.getContainerHeight()), RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(rectF2.right, 0.0f), c20973116vW.a.LJIJJLI()), RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(rectF2.bottom, 0.0f), c20973116vW.a.getContainerHeight()));
                String interactId2 = revSeiRegion.getInteractId();
                IAnchorLinkUser guestInfo = C20900316jm.LJJIIZ(c20973116vW).getGuestInfo(null, revSeiRegion.getInteractId());
                if (guestInfo != null && (user = guestInfo.getUser()) != null && (strLIZ = C1639270seQ.LIZ(user)) != null) {
                    str = strLIZ;
                }
                int i3 = (int) rectF3.left;
                int i4 = (int) rectF3.top;
                int iWidth = (int) rectF3.width();
                int iHeight = (int) rectF3.height();
                boolean zIsLocal = revSeiRegion.isLocal();
                if (c21042017FvLIZ.getVersion() == 2 && i > 0) {
                    windowType = WindowType.Guest.ordinal();
                } else {
                    windowType = revSeiRegion.getWindowType();
                }
                arrayList.add(new C20971516vG(interactId2, str, i3, i4, iWidth, iHeight, zIsLocal, true, windowType, 512, 0));
                i = i2;
            }
            Integer numLJIIL = revSeiFrameLIZ.LJIIL();
            if (numLJIIL != null && numLJIIL.intValue() == 2) {
                IAnchorLinkUser guestInfo2 = revLinkDomainAudienceService.a.LJJLJLI().getGuestInfo(revLinkDomainAudienceService.a.LLZLL(), null);
                if (guestInfo2 == null || (interactId = guestInfo2.getInteractId()) == null) {
                    interactId = "";
                }
                if ((!C20956516sq.LIZ.LIZIZ() || !revSeiFrameLIZ.LJI()) && (c20971516vG = (C20971516vG) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) != null) {
                    C20971516vG c20971516vG2 = new C20971516vG(interactId, revLinkDomainAudienceService.a.LLZLL(), RangesKt___RangesKt.coerceAtLeast(0, (int) rectF.left), c20971516vG.LIZLLL, c20971516vG.LJ, c20971516vG.LJFF, true, true, 0, 256, 0);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(c20971516vG2);
                    arrayList2.addAll(arrayList);
                    arrayList = arrayList2;
                }
            }
            boolean z2 = true;
            if (revLinkDomainAudienceService.a.getRoom().getStreamType() == LiveMode.SCREEN_RECORD) {
                z = true;
            } else {
                z = false;
            }
            AbstractC284170AyC abstractC284170AyCLJIIZILJ = revSeiFrameLIZ.LJIIZILJ(z, revLinkDomainAudienceService.i.La().getValue().booleanValue());
            if (!Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212675184o.LJ) && !Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212678184r.LJ) && !Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212682184v.LJ)) {
                if (Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212671184k.LJ)) {
                    C21041717Fs c21041717FsLJ = c21042017FvLIZ.LJ();
                    if (c21041717FsLJ == null || (strLIZIZ16 = c21041717FsLJ.LIZIZ()) == null || (strLIZIZ14 = C20889616i3.LIZIZ(revLinkDomainAudienceService, strLIZIZ16)) == null) {
                        strLIZIZ14 = "";
                    }
                    C21041717Fs c21041717FsLJ2 = c21042017FvLIZ.LJ();
                    if (c21041717FsLJ2 == null || (strLIZIZ15 = c21041717FsLJ2.LIZIZ()) == null) {
                        strLIZIZ15 = "";
                    }
                    c20976316w2 = new C20975916vy(strLIZIZ14, strLIZIZ15, IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom, IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown);
                } else if (Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212673184m.LJ)) {
                    C21041717Fs c21041717FsLJ3 = c21042017FvLIZ.LJ();
                    if (c21041717FsLJ3 == null || (strLIZIZ13 = c21041717FsLJ3.LIZIZ()) == null || (strLIZIZ11 = C20889616i3.LIZIZ(revLinkDomainAudienceService, strLIZIZ13)) == null) {
                        strLIZIZ11 = "";
                    }
                    C21041717Fs c21041717FsLJ4 = c21042017FvLIZ.LJ();
                    if (c21041717FsLJ4 == null || (strLIZIZ12 = c21041717FsLJ4.LIZIZ()) == null) {
                        strLIZIZ12 = "";
                    }
                    c20976316w2 = new C20976216w1(strLIZIZ11, strLIZIZ12, IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom, IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown);
                } else if (Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212670184j.LJ)) {
                    C21041717Fs c21041717FsLJ5 = c21042017FvLIZ.LJ();
                    if (c21041717FsLJ5 == null || (strLIZIZ10 = c21041717FsLJ5.LIZIZ()) == null || (strLIZIZ8 = C20889616i3.LIZIZ(revLinkDomainAudienceService, strLIZIZ10)) == null) {
                        strLIZIZ8 = "";
                    }
                    C21041717Fs c21041717FsLJ6 = c21042017FvLIZ.LJ();
                    if (c21041717FsLJ6 == null || (strLIZIZ9 = c21041717FsLJ6.LIZIZ()) == null) {
                        strLIZIZ9 = "";
                    }
                    c20976316w2 = new C20976116w0(true, strLIZIZ8, strLIZIZ9);
                } else if (Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212674184n.LJ)) {
                    C21041717Fs c21041717FsLJ7 = c21042017FvLIZ.LJ();
                    if (c21041717FsLJ7 == null || (strLIZIZ7 = c21041717FsLJ7.LIZIZ()) == null || (strLIZIZ5 = C20889616i3.LIZIZ(revLinkDomainAudienceService, strLIZIZ7)) == null) {
                        strLIZIZ5 = "";
                    }
                    C21041717Fs c21041717FsLJ8 = c21042017FvLIZ.LJ();
                    if (c21041717FsLJ8 == null || (strLIZIZ6 = c21041717FsLJ8.LIZIZ()) == null) {
                        strLIZIZ6 = "";
                    }
                    c20976316w2 = new C20976116w0(false, strLIZIZ5, strLIZIZ6);
                } else if (Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212676184p.LJ)) {
                    c20976316w2 = C20976916w8.LJ;
                } else if (Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212677184q.LJ)) {
                    String strLLZLL = revLinkDomainAudienceService.a.LLZLL();
                    String strLIZLLL = C20900316jm.LJJLIIIIJ(revLinkDomainAudienceService).LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    c20976316w2 = new C20976616w5(false, false, strLLZLL, strLIZLLL);
                } else if (!Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212680184t.LJ) && !Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212681184u.LJ)) {
                    if (Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212679184s.LJ)) {
                        c20976316w2 = C20976816w7.LJ;
                    } else if (Intrinsics.areEqual(abstractC284170AyCLJIIZILJ, C212672184l.LJ)) {
                        C21041717Fs c21041717FsLJ9 = c21042017FvLIZ.LJ();
                        if (c21041717FsLJ9 == null || (strLIZIZ4 = c21041717FsLJ9.LIZIZ()) == null || (strLIZIZ2 = C20889616i3.LIZIZ(revLinkDomainAudienceService, strLIZIZ4)) == null) {
                            strLIZIZ2 = "";
                        }
                        C21041717Fs c21041717FsLJ10 = c21042017FvLIZ.LJ();
                        if (c21041717FsLJ10 == null || (strLIZIZ3 = c21041717FsLJ10.LIZIZ()) == null) {
                            strLIZIZ3 = "";
                        }
                        c20976316w2 = new C20975916vy(strLIZIZ2, strLIZIZ3, IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom, IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown);
                    } else if (abstractC284170AyCLJIIZILJ instanceof C284180AyD) {
                        c20976316w2 = new AbstractC20975316vs(abstractC284170AyCLJIIZILJ) { // from class: X.16w6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(abstractC284170AyCLJIIZILJ, "common", IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom, IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown);
                                Intrinsics.checkNotNullParameter(abstractC284170AyCLJIIZILJ, "index");
                            }

                            @Override // X.AbstractC20975316vs
                            public final boolean LIZ(AbstractC20975316vs uiLayout) {
                                Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
                                if ((uiLayout instanceof C20976716w6) && this.LIZ.LIZJ == uiLayout.LIZ.LIZJ) {
                                    return true;
                                }
                                return false;
                            }
                        };
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (((Number) revSeiFrameLIZ.LJIJI.getValue()).intValue() == 0) {
                        z2 = false;
                    }
                    c20976316w2 = new C20976316w2(z2);
                }
            } else {
                c20976316w2 = C20976816w7.LJ;
            }
            RectF rectFLJ = C20976516w4.LJ(arrayList);
            C170D c170d = new C170D(RangesKt___RangesKt.coerceAtMost((int) rectFLJ.width(), revLinkDomainAudienceService.a.LJIJJLI()), RangesKt___RangesKt.coerceAtMost((int) rectFLJ.height(), revLinkDomainAudienceService.a.getContainerHeight()), (int) rectFLJ.left, RangesKt___RangesKt.coerceAtLeast((int) rectFLJ.top, 0));
            RectF rectF4 = new RectF(RangesKt___RangesKt.coerceAtLeast(rectF.left, 0.0f), RangesKt___RangesKt.coerceAtLeast(rectF.top, 0.0f), RangesKt___RangesKt.coerceAtMost(rectF.right, revLinkDomainAudienceService.a.LJIJJLI()), RangesKt___RangesKt.coerceAtMost(rectF.bottom, revLinkDomainAudienceService.a.getContainerHeight()));
            C20973216vX c20973216vX = revLinkDomainAudienceService.j;
            C21041717Fs c21041717FsLJ11 = c21042017FvLIZ.LJ();
            if (c21041717FsLJ11 != null) {
                strLIZIZ = c21041717FsLJ11.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            c20973216vX.LIZ = strLIZIZ;
            C20973216vX c20973216vX2 = revLinkDomainAudienceService.j;
            C21041717Fs c21041717FsLJ12 = c21042017FvLIZ.LJ();
            if (c21041717FsLJ12 != null) {
                numValueOf = Integer.valueOf(c21041717FsLJ12.LIZJ());
            } else {
                numValueOf = null;
            }
            c20973216vX2.LIZIZ = numValueOf;
            revLinkDomainAudienceService.i.cd().setValue(new C20971816vJ(arrayList, revSeiFrameLIZ.LIZ, c170d));
            revLinkDomainAudienceService.a.getUiLayout().setValue(c20976316w2);
            revLinkDomainAudienceService.a.LIZ().W1().setValue(new C20977616wF(arrayList, rectF4, rectFLJ, c20977716wG.LIZ, abstractC284170AyCLJIIZILJ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("domain layoutStatus ");
            sb.append(revLinkDomainAudienceService.a.W1().getValue());
            C21223317um.LIZJ(4, "DomainManualLayout", StringBuilderCache.release(sb), null);
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAudienceService$onStart$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<C0QFA, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, RevLinkDomainAudienceService.class, "onPlatformConfigChange", "onPlatformConfigChange(Lcom/bytedance/android/platform/PlatformConfig;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0QFA c0qfa) {
            invoke2(c0qfa);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0QFA p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((RevLinkDomainAudienceService) this.receiver).i.La().setValue(Boolean.valueOf(p0.LIZ));
        }
    }

    public RevLinkDomainAudienceService(C20974816vn context, InterfaceC1487320ohL revRoomService, InterfaceC1641590siA messageService, InterfaceC1628390sMs messageManagerService, RevLinkBizScopeAudienceLaunchService bizLauncherService) {
        C171M c171m;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        Intrinsics.checkNotNullParameter(bizLauncherService, "bizLauncherService");
        this.a = context;
        this.b = revRoomService;
        this.c = messageService;
        this.d = messageManagerService;
        this.e = bizLauncherService;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f = compositeDisposable;
        this.g = new C20973116vW(context);
        PkBaseDataContext pkBaseDataContext = new PkBaseDataContext(new AObjectS521S0100000_43(this, 8), false, context.y(), context.LLJJIJIL(), revRoomService, context, messageService, context.LLLIIIIL(), context);
        DisposableKt.bind((Disposable) C183P.LIZ(new AObjectS521S0100000_43(pkBaseDataContext, 192)).getSecond(), compositeDisposable);
        pkBaseDataContext.j.LLLLIIIILLL("PkBaseDataContext", pkBaseDataContext);
        this.h = pkBaseDataContext;
        C20893616ih c20893616ih = new C20893616ih();
        this.i = c20893616ih;
        C20973216vX c20973216vX = new C20973216vX();
        this.j = c20973216vX;
        this.k = new C20976416w3(c20973216vX, c20893616ih, context, (C17F4) C20868116ea.LIZ.getValue());
        MultiDynamicContextImpl multiDynamicContextImpl = new MultiDynamicContextImpl(new AObjectS521S0100000_43(this, 9), context.y(), revRoomService, context, pkBaseDataContext, c20893616ih, context.LJJLJLI(), c20893616ih, c20973216vX, null, null, 3584);
        this.f6147m = multiDynamicContextImpl;
        AObjectS521S0100000_43 aObjectS521S0100000_43 = new AObjectS521S0100000_43(this, 10);
        InterfaceC20968816up interfaceC20968816upN0 = context.n0();
        if (AnonymousClass1700.LIZ.LJI()) {
            c171m = multiDynamicContextImpl.q;
        } else {
            c171m = multiDynamicContextImpl.p;
        }
        MultiDynamicManager multiDynamicManager = new MultiDynamicManager(aObjectS521S0100000_43, interfaceC20968816upN0, revRoomService, c171m, C170P.LIZIZ);
        multiDynamicContextImpl.l = multiDynamicManager;
        this.n = multiDynamicManager;
    }
}
