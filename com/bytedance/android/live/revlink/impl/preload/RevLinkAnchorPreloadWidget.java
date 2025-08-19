package com.bytedance.android.live.revlink.impl.preload;

import X.AnonymousClass1701;
import X.AnonymousClass1770;
import X.AnonymousClass1788;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1627510sLS;
import X.C17G4;
import X.C183P;
import X.C183Q;
import X.C20864816e3;
import X.C20868716eg;
import X.C20877716g8;
import X.C20885116hK;
import X.C20885316hM;
import X.C20891516iM;
import X.C20901916k2;
import X.C20934316pG;
import X.C20934416pH;
import X.C20954716sY;
import X.C20955316se;
import X.C20955516sg;
import X.C20955616sh;
import X.C20955716si;
import X.C20982316x0;
import X.C210166176b;
import X.C210174176j;
import X.C210175176k;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1616790s4A;
import X.InterfaceC1642330sjM;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC20877816g9;
import X.InterfaceC20885016hJ;
import X.InterfaceC20896516jA;
import X.InterfaceC20920216mz;
import X.InterfaceC20983216x9;
import X.InterfaceC20984116xI;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.preload.RevLinkAnchorPreloadWidget;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUser;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class RevLinkAnchorPreloadWidget extends LiveWidget implements AnonymousClass1788, InterfaceC20983216x9 {
    public IRoom b;
    public long c;
    public long d;
    public LiveMode e;
    public boolean f;
    public TransmitHandler k;
    public C20955316se l;
    public final CompositeDisposable a = new CompositeDisposable();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(123));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(124));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(125));
    public final InterfaceC20920216mz j = C20901916k2.LIZ();

    /* renamed from: m, reason: collision with root package name */
    public final C20934416pH f6131m = new C20934316pG() { // from class: X.16pH
        @Override // X.C20934316pG, X.InterfaceC20957316sy
        public final void LLILZLL(C20986916xk params) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.a.Ig();
        }

        @Override // X.C20934316pG, X.InterfaceC20957316sy
        public final void LLLLLZIL(C20987116xm params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (params.LJ == 1) {
                this.a.Ig();
            }
        }

        @Override // X.C20934316pG, X.InterfaceC20957316sy
        public final void x3(C20987616xr params, IAnchorApplyData applyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(applyResult, "applyResult");
            super.x3(params, applyResult, j, abstractC20957716t2);
            this.a.Ig();
        }
    };

    @Override // X.InterfaceC20983216x9
    public final void D8(AutoMatchSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC20983216x9
    public final void Gc(ILinkAutoMatchModel iLinkAutoMatchModel, boolean z, String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
    }

    @Override // X.InterfaceC20983216x9
    public final void J6(InterfaceC20984116xI autoMatch, String activityName, C20954716sY c20954716sY) {
        Intrinsics.checkNotNullParameter(autoMatch, "autoMatch");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
    }

    @Override // X.InterfaceC20983216x9
    public final void LLIIIJ(int i, int i2) {
    }

    @Override // X.InterfaceC20983216x9
    public final void LLLIILIL(long j, long j2, IAutoMatchPreviewUser previewUser) {
        Intrinsics.checkNotNullParameter(previewUser, "previewUser");
    }

    @Override // X.InterfaceC20983216x9
    public final void Y8(ILinkerMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC20983216x9
    public final void rf(boolean z, boolean z2, AutoMatchSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC20983216x9
    public final void v5() {
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.preload.RevLinkAnchorPreloadWidget$onCreate$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<C20885116hK> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(0, C20885116hK.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final C20885116hK invoke() {
            return new C20885116hK();
        }
    }

    @Override // X.AnonymousClass1788
    public final void hb() {
        ((C20955516sg) this.i.getValue()).LIZLLL = false;
    }

    @Override // X.AnonymousClass1788
    public final void kf() {
        ((C20955516sg) this.i.getValue()).LIZLLL = true;
    }

    @Override // X.InterfaceC20983216x9
    public final void k7() {
        InterfaceC1702406ep<C210174176j> interfaceC1702406epBl1;
        C210174176j value;
        C210166176b.s.getClass();
        C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
        if (c210166176bLIZIZ != null && (interfaceC1702406epBl1 = c210166176bLIZIZ.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null) {
            value.LJIIL();
        }
    }

    public final void Ig() {
        InterfaceC1702406ep<InterfaceC20885016hJ> interfaceC1702406epZk1;
        InterfaceC20885016hJ value;
        if (((Boolean) this.g.getValue()).booleanValue() || ((Boolean) this.h.getValue()).booleanValue()) {
            C20885316hM c20885316hM = C20885116hK.d;
            Long lValueOf = Long.valueOf(this.c);
            c20885316hM.getClass();
            C20885116hK c20885116hKLIZ = C20885316hM.LIZ(lValueOf);
            if (c20885116hKLIZ != null && (interfaceC1702406epZk1 = c20885116hKLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
                if (((Boolean) this.g.getValue()).booleanValue()) {
                    value.LIZLLL();
                }
                if (((Boolean) this.h.getValue()).booleanValue()) {
                    value.LIZJ(4);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1702406ep<InterfaceC20885016hJ> interfaceC1702406epZk1;
        InterfaceC20885016hJ value;
        InterfaceC1702406ep<C210174176j> interfaceC1702406epBl1;
        C210174176j value2;
        TransmitHandler transmitHandler;
        Looper looper;
        MessageQueue queue;
        super.onDestroy();
        C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
        if (c20955616shLJJJLIIL != null) {
            c20955616shLJJJLIIL.LJFF(3, false);
        }
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        if (anonymousClass1701.LJFF().getEnable()) {
            C20955316se c20955316se = this.l;
            if (c20955316se != null && (transmitHandler = this.k) != null && (looper = transmitHandler.getLooper()) != null && (queue = looper.getQueue()) != null) {
                queue.removeIdleHandler(c20955316se);
            }
            this.l = null;
            TransmitHandler transmitHandler2 = this.k;
            if (transmitHandler2 != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler2, null);
            }
        }
        C20955516sg c20955516sg = (C20955516sg) this.i.getValue();
        c20955516sg.getClass();
        if (anonymousClass1701.LJ().getEnable()) {
            c20955516sg.LIZ.dispose();
        }
        this.a.dispose();
        InterfaceC20920216mz interfaceC20920216mz = this.j;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(1, this.f6131m);
        }
        InterfaceC20920216mz interfaceC20920216mz2 = this.j;
        if (interfaceC20920216mz2 != null) {
            interfaceC20920216mz2.tG0(7, this.f6131m);
        }
        C210166176b.s.getClass();
        C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
        if (c210166176bLIZIZ != null && (interfaceC1702406epBl1 = c210166176bLIZIZ.bl1()) != null && (value2 = interfaceC1702406epBl1.getValue()) != null) {
            value2.LIZJ("clear");
        }
        C20982316x0 c20982316x0LJI = C20901916k2.LJI();
        if (c20982316x0LJI != null && ((ArrayList) c20982316x0LJI.LIZIZ).contains(this)) {
            ((ArrayList) c20982316x0LJI.LIZIZ).remove(this);
        }
        C20885316hM c20885316hM = C20885116hK.d;
        Long lValueOf = Long.valueOf(this.c);
        c20885316hM.getClass();
        C20885116hK c20885116hKLIZ = C20885316hM.LIZ(lValueOf);
        if (c20885116hKLIZ != null && (interfaceC1702406epZk1 = c20885116hKLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            value.LIZ("anchor_detach");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IRoom room;
        long roomId;
        boolean zQv;
        InterfaceC1616790s4A<Pair<String, C210175176k>> interfaceC1616790s4AAl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1702406ep<C210174176j> interfaceC1702406epBl1;
        C210174176j value;
        InterfaceC20920216mz interfaceC20920216mz;
        NextLiveData<LiveMode> liveMode;
        C17G4 roomContext;
        super.onCreate();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        LiveMode value2 = null;
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        this.b = room;
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        this.c = roomId;
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            zQv = roomContext.Qv();
        } else {
            zQv = false;
        }
        this.f = zQv;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (liveMode = interfaceC20896516jALIZ.getLiveMode()) != null) {
            value2 = liveMode.getValue();
        }
        this.e = value2;
        if (!C20864816e3.LIZ() && (interfaceC20920216mz = this.j) != null) {
            interfaceC20920216mz.gx0(C20891516iM.LIZ(), this.f6131m);
        }
        InterfaceC20920216mz interfaceC20920216mz2 = this.j;
        if (interfaceC20920216mz2 != null) {
            interfaceC20920216mz2.gx0(7, this.f6131m);
        }
        Pair pairLIZ = C183P.LIZ(new AObjectS46S0000000_43(122));
        C183Q.LIZ(InterfaceC20877816g9.class, (C1627510sLS) pairLIZ.getFirst());
        ((C210166176b) pairLIZ.getFirst()).bl1().LIZLLL(new C210174176j());
        this.a.add((Disposable) pairLIZ.getSecond());
        Pair pairLIZ2 = C183P.LIZ(AnonymousClass3.INSTANCE);
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ2.getFirst();
        C20885316hM c20885316hM = C20885116hK.d;
        long j = this.c;
        c20885316hM.getClass();
        C183Q.LIZ(C20885316hM.LIZIZ(j), c1627510sLS);
        InterfaceC1702406ep<InterfaceC20885016hJ> interfaceC1702406epZk1 = ((C20885116hK) pairLIZ2.getFirst()).Zk1();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        interfaceC1702406epZk1.LIZLLL(new AnonymousClass1770(context));
        C20885116hK c20885116hK = (C20885116hK) pairLIZ2.getFirst();
        ((InterfaceC1702506eq) c20885116hK.c.LIZ(c20885116hK, C20885116hK.e[1])).LIZLLL(this);
        this.a.add((Disposable) pairLIZ2.getSecond());
        if (this.e == LiveMode.VIDEO) {
            Kg("init");
            C210166176b.s.getClass();
            C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
            if (c210166176bLIZIZ != null && (interfaceC1702406epBl1 = c210166176bLIZIZ.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null) {
                value.LJIIJJI("live");
            }
            C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
            if (c20955616shLJJJLIIL != null) {
                c20955616shLJJJLIIL.LJFF(0, false);
            }
            C20982316x0 c20982316x0LJI = C20901916k2.LJI();
            if (c20982316x0LJI != null) {
                c20982316x0LJI.LIZ(this);
            }
        }
        C20877716g8 c20877716g8 = C210166176b.s;
        c20877716g8.getClass();
        C210166176b c210166176bLIZIZ2 = C20877716g8.LIZIZ();
        if (c210166176bLIZIZ2 != null) {
            c210166176bLIZIZ2.Zk1(this.context);
        }
        C20955516sg c20955516sg = (C20955516sg) this.i.getValue();
        c20955516sg.getClass();
        if (AnonymousClass1701.LIZ.LJ().getEnable()) {
            c20877716g8.getClass();
            C210166176b c210166176bLIZIZ3 = C20877716g8.LIZIZ();
            if (c210166176bLIZIZ3 != null && (interfaceC1616790s4AAl1 = c210166176bLIZIZ3.al1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AAl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c20955516sg, 62), 224))) != null) {
                c20955516sg.LIZ.add(disposableSubscribe);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.16se, android.os.MessageQueue$IdleHandler] */
    public final void Kg(final String str) {
        Looper looper;
        MessageQueue queue;
        TransmitHandler transmitHandler;
        Looper looper2;
        MessageQueue queue2;
        if (!AnonymousClass1701.LIZ.LJFF().getEnable()) {
            return;
        }
        if (this.k == null) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "RevLinkAnchorPreloadWidget_initAiTask_handler");
            this.k = transmitHandler2;
        }
        C20955316se c20955316se = this.l;
        if (c20955316se != null && (transmitHandler = this.k) != null && (looper2 = transmitHandler.getLooper()) != null && (queue2 = looper2.getQueue()) != null) {
            queue2.removeIdleHandler(c20955316se);
        }
        ?? r1 = new MessageQueue.IdleHandler() { // from class: X.16se
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() throws JSONException {
                String str2 = str;
                final RevLinkAnchorPreloadWidget revLinkAnchorPreloadWidget = this;
                InterfaceC1643200skl interfaceC1643200skl = (InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("anchor_id", String.valueOf(C1639270seQ.LIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser())));
                jSONObject.put("room_id", String.valueOf(revLinkAnchorPreloadWidget.c));
                jSONObject.put("prediction_interval", String.valueOf(AnonymousClass1701.LIZ.LJFF().getPredictInterval()));
                interfaceC1643200skl.hE(jSONObject);
                if (Intrinsics.areEqual(str2, "init")) {
                    interfaceC1643200skl.SF0(new InterfaceC912090ZjY() { // from class: X.16sf
                        @Override // X.InterfaceC912090ZjY
                        public final JSONObject onMessage(String methodName, JSONObject jSONObject2) {
                            Intrinsics.checkNotNullParameter(methodName, "methodName");
                            revLinkAnchorPreloadWidget.Jg(jSONObject2);
                            return null;
                        }
                    });
                    return false;
                }
                return false;
            }
        };
        TransmitHandler transmitHandler3 = this.k;
        if (transmitHandler3 != null && (looper = transmitHandler3.getLooper()) != null && (queue = looper.getQueue()) != 0) {
            queue.addIdleHandler(r1);
        }
        this.l = r1;
    }

    public final void Jg(JSONObject jSONObject) {
        InterfaceC1702406ep<C210174176j> interfaceC1702406epBl1;
        C210174176j value;
        InterfaceC1702406ep<C210174176j> interfaceC1702406epBl12;
        C210174176j value2;
        if (!C20955716si.LIZ()) {
            return;
        }
        if (C20955716si.LIZJ() && ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPerfManager().LIZLLL()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.d < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return;
        }
        this.d = jCurrentTimeMillis;
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("need_load", false);
            C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
            if (c20955616shLJJJLIIL != null) {
                c20955616shLJJJLIIL.LJFF(2, zOptBoolean);
            }
            if (zOptBoolean) {
                C210166176b.s.getClass();
                C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
                if (c210166176bLIZIZ != null && (interfaceC1702406epBl12 = c210166176bLIZIZ.bl1()) != null && (value2 = interfaceC1702406epBl12.getValue()) != null) {
                    value2.LJIIJJI("ai");
                    return;
                }
                return;
            }
            C210166176b.s.getClass();
            C210166176b c210166176bLIZIZ2 = C20877716g8.LIZIZ();
            if (c210166176bLIZIZ2 == null || (interfaceC1702406epBl1 = c210166176bLIZIZ2.bl1()) == null || (value = interfaceC1702406epBl1.getValue()) == null) {
                return;
            }
            value.LJIIL();
        }
    }
}
