package X;

import Y.AConsumerS129S0100000_42;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS331S0100000_42;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.revlink.impl.multianchor.presenter.MultiLinkAudienceControlPresenter;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkerEnterContent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.16fA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20871716fA extends AbstractC20995816zB implements InterfaceC20870916f2, InterfaceC20879816gT {
    public IRoom a;
    public MultiLinkAudienceControlPresenter b;
    public AnchorLinkUserCenterV2 c;
    public final String d = "ttlive_anchor_link_control";
    public final C20868416ed e = new C20868316ec() { // from class: X.16ed
        @Override // X.C20868316ec, X.InterfaceC20939616q7
        public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) {
            Intrinsics.checkNotNullParameter(list, "list");
        }
    };
    public final CompositeDisposable f = new CompositeDisposable();

    @Override // X.InterfaceC20872216fF
    @Deprecated(message = "拆分空实现！ 勿用！ 全量后删除")
    public final void Fg(int i, Function0<Unit> function0, boolean z, String reqSrc, boolean z2) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
    }

    @Override // X.AbstractC20995816zB, X.AbstractC670800QCt, X.C0QCL, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC20901816k1 th() {
        return (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class));
    }

    @Override // X.C0QCL, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.f.clear();
        MultiLinkAudienceControlPresenter multiLinkAudienceControlPresenter = this.b;
        if (multiLinkAudienceControlPresenter != null) {
            multiLinkAudienceControlPresenter.g.clear();
            multiLinkAudienceControlPresenter.a = null;
        }
    }

    @Override // X.InterfaceC20872216fF
    public final InterfaceC20941316qO getLinkUserCenter() {
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2 = this.c;
        if (anchorLinkUserCenterV2 == null) {
            return new AnchorLinkUserCenterV2(C20868716eg.LIZ(), (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class)), (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class)), (InterfaceC1641590siA) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class)));
        }
        return anchorLinkUserCenterV2;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IRoom iRoom;
        long id;
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LIZ;
        C20875916fq c20875916fqJ2;
        InterfaceC1702406ep<AnchorLinkUserCenterV2> interfaceC1702406epAl1;
        C17G4 roomContext;
        IRoomBase iRoomBaseSF0;
        super.onCreate();
        C21223317um.LIZJ(4, this.d, "MultiLinkAudienceControlWidget onCreate", null);
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) Kg(Reflection.getOrCreateKotlinClass(InterfaceC1487320ohL.class));
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (iRoomBaseSF0 = roomContext.sF0()) != null) {
            iRoom = (IRoom) iRoomBaseSF0;
        } else {
            iRoom = null;
        }
        this.a = iRoom;
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 201));
        ((C20876016fr) pairLIZ.getFirst()).Zk1().LIZLLL(this);
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        C20871916fC.LIZ(C20876016fr.d);
        C20974516vk.LIZ(c1627510sLS, "MultiLinkControlContext", th());
        C20876016fr c20876016fr = (C20876016fr) pairLIZ.getFirst();
        IRoom iRoom2 = this.a;
        if (iRoom2 != null) {
            id = iRoom2.getId();
        } else {
            id = 0;
        }
        c20876016fr.al1(id);
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), this.f);
        InterfaceC20901816k1 interfaceC20901816k1Th = th();
        if (interfaceC20901816k1Th == null || (c20875916fqJ2 = interfaceC20901816k1Th.j2()) == null || (interfaceC1702406epAl1 = c20875916fqJ2.al1()) == null || (anchorLinkUserCenterV2LIZ = interfaceC1702406epAl1.getValue()) == null) {
            anchorLinkUserCenterV2LIZ = C20872016fD.LIZ();
        }
        this.c = anchorLinkUserCenterV2LIZ;
        anchorLinkUserCenterV2LIZ.LJIJ(this.e);
        MultiLinkAudienceControlPresenter multiLinkAudienceControlPresenter = new MultiLinkAudienceControlPresenter(this.a, this.c, C20868716eg.LIZ(), (InterfaceC20901816k1) Jg(Reflection.getOrCreateKotlinClass(InterfaceC20901816k1.class)), (InterfaceC1641590siA) Lg(Reflection.getOrCreateKotlinClass(InterfaceC1641590siA.class)));
        this.b = multiLinkAudienceControlPresenter;
        multiLinkAudienceControlPresenter.LIZ(this);
        KClass kClass = Reflection.getOrCreateKotlinClass(InterfaceC20896116j6.class);
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        ((InterfaceC20896116j6) C1486680ogJ.LIZ(JvmClassMappingKt.getJavaClass(kClass))).syncMultiAnchorList();
    }

    @Override // X.InterfaceC20879816gT
    public final void Ha(final long j, final String str, final boolean z) {
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        Observable observableLJIJJ;
        Disposable disposableSubscribe;
        String str2 = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try launch multi anchor link from sei, channel id = ");
        sb.append(j);
        C20902216k5 c20902216k5A2 = null;
        C21223317um.LIZJ(4, str2, StringBuilderCache.release(sb), null);
        long id = 0;
        if (j != 0) {
            InterfaceC20901816k1 interfaceC20901816k1Th = th();
            if (interfaceC20901816k1Th != null) {
                c20902216k5A2 = interfaceC20901816k1Th.A2();
            }
            if ((c20902216k5A2 != null && c20902216k5A2.LJ()) || !this.isViewValid || this.widgetCallback == null) {
                return;
            }
            IRoom iRoom = this.a;
            if (iRoom != null) {
                id = iRoom.getId();
            }
            InterfaceC20901816k1 interfaceC20901816k1Th2 = th();
            if (interfaceC20901816k1Th2 == null || (interfaceC20981816wvLLZ = interfaceC20901816k1Th2.LLZ()) == null || (observableLJIJJ = interfaceC20981816wvLLZ.LJIJJ(j, 2L, 7, false, "multi_anchor_sei_back_up", id)) == null) {
                return;
            }
            Scheduler schedulerIo = Schedulers.io();
            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
            Observable observableSubscribeOn = observableLJIJJ.subscribeOn(schedulerIo);
            if (observableSubscribeOn == null) {
                return;
            }
            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
            Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
            if (observableObserveOn == null || (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.16fM
                /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
                
                    X.C21223317um.LIZJ(4, r1.d, "sei backup intercepted, list invalid", null);
                    r0 = 3;
                 */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invoke(java.lang.Object r25) {
                    /*
                        Method dump skipped, instructions count: 409
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20872916fM.invoke(java.lang.Object):java.lang.Object");
                }
            }, 736), new AConsumerS129S0100000_42((Object) new AObjectS331S0100000_42(this, 13), 116))) == null) {
                return;
            }
            DisposableKt.bind(disposableSubscribe, this.f);
        }
    }

    @Override // X.InterfaceC20870916f2
    public final void I5(long j, AbstractC20871316f6 reqSrc, ILinkerEnterContent iLinkerEnterContent, String str) {
        InterfaceC20887716hk interfaceC20887716hkO;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        String str2 = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkAudienceControlWidget try load MultiLinkAudienceWidget ");
        sb.append(j);
        sb.append(" from ");
        sb.append(reqSrc.LIZ);
        C21223317um.LIZJ(4, str2, StringBuilderCache.release(sb), null);
        InterfaceC20901816k1 interfaceC20901816k1Th = th();
        if (interfaceC20901816k1Th != null && (interfaceC20887716hkO = interfaceC20901816k1Th.O()) != null) {
            interfaceC20887716hkO.Od(64, C20894016il.LIZIZ(7, j, reqSrc, str, iLinkerEnterContent));
        }
    }
}
