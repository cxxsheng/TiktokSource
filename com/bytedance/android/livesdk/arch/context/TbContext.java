package com.bytedance.android.livesdk.arch.context;

import X.AbstractC1621970sCW;
import X.AbstractC1622330sD6;
import X.C079C;
import X.C1606520rnb;
import X.C1621960sCV;
import X.C1622250sCy;
import X.C1622280sD1;
import X.C1622290sD2;
import X.C1622410sDE;
import X.C1627510sLS;
import X.C183Q;
import X.C1883907Ji;
import X.InterfaceC1616940s4P;
import X.InterfaceC1618680s7D;
import X.InterfaceC1621950sCU;
import X.InterfaceC1622060sCf;
import X.InterfaceC1622440sDH;
import X.InterfaceC1622450sDI;
import X.InterfaceC1622720sDj;
import X.InterfaceC1623330sEi;
import Y.AActionS592S0100000_32;
import Y.AObjectS511S0100000_32;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.api.base.ObservableData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.arch.record.TbRecordManager;
import com.bytedance.android.livesdk.arch.state.source.TbRecordState;
import com.bytedance.android.livesdk.arch.task.TbTaskFlower;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.ComponentConfigManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TbContext extends C1627510sLS implements InterfaceC1622060sCf {
    public static final /* synthetic */ int o = 0;
    public final MiddlewareRoomContext b;
    public final DataCenter c;
    public InterfaceC1616940s4P d;
    public final Function0<InterfaceC1616940s4P> e;
    public final HashMap<AbstractC1621970sCW, ObservableData<InterfaceC1621950sCU<AbstractC1622330sD6>>> f;
    public final CompositeDisposable g;
    public final TbTaskFlower h;
    public final HashMap<AbstractC1621970sCW, InterfaceC1622720sDj<AbstractC1622330sD6>> i;
    public final C1622410sDE j;
    public final C1622290sD2 k;
    public final HashMap<AbstractC1621970sCW, Function0<ILivePreviewBusinessBridge>> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6233m;
    public final Lazy n;

    @Override // X.InterfaceC1622060sCf
    public final TbTaskFlower Ia1() {
        return this.h;
    }

    @Override // X.InterfaceC1622060sCf
    public final InterfaceC1622450sDI Ud() {
        return this.k;
    }

    @Override // X.InterfaceC1622060sCf
    public final ComponentConfigManager gn() {
        return (ComponentConfigManager) this.n.getValue();
    }

    @Override // X.InterfaceC1622060sCf
    public final InterfaceC1618680s7D oc() {
        return (InterfaceC1618680s7D) this.f6233m.getValue();
    }

    @Override // X.InterfaceC1622060sCf
    public final void La0(InterfaceC1616940s4P dataPsService) {
        Intrinsics.checkNotNullParameter(dataPsService, "dataPsService");
        this.d = dataPsService;
    }

    @Override // X.InterfaceC1622060sCf
    public final ILivePreviewBusinessBridge Ca1(AbstractC1621970sCW type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Function0<ILivePreviewBusinessBridge> function0 = this.l.get(type);
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // X.InterfaceC1622060sCf
    public final InterfaceC1622720sDj<AbstractC1622330sD6> LX0(AbstractC1621970sCW type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap<AbstractC1621970sCW, InterfaceC1622720sDj<AbstractC1622330sD6>> map = this.i;
        InterfaceC1622720sDj<AbstractC1622330sD6> tbRecordManager = map.get(type);
        if (tbRecordManager == null) {
            tbRecordManager = new TbRecordManager(this.b, this.c);
            map.put(type, tbRecordManager);
        }
        return tbRecordManager;
    }

    @Override // X.InterfaceC1622060sCf
    public final void XY0(AObjectS511S0100000_32 provide) {
        C1621960sCV type = C1621960sCV.LIZJ;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(provide, "provide");
        this.l.put(type, provide);
    }

    @Override // X.InterfaceC1622060sCf
    public final InterfaceC1621950sCU<AbstractC1622330sD6> l40(AbstractC1621970sCW type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return Zk1(type, null).LIZ();
    }

    @Override // X.InterfaceC1622060sCf
    public final void Ok(boolean z) {
        if (!z) {
            ((ComponentConfigManager) this.n.getValue()).LIZIZ();
            InterfaceC1623330sEi interfaceC1623330sEiZ6 = ((InterfaceC1618680s7D) this.f6233m.getValue()).z6();
            if (interfaceC1623330sEiZ6 != null) {
                interfaceC1623330sEiZ6.LIZLLL();
            }
            Lazy lazy = ToolbarComponentCheckManager.LIZ;
            ToolbarComponentCheckManager.LIZJ(this.c);
        }
        Iterator it = ((ArrayList) this.j.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1622440sDH) it.next()).LIZ();
        }
    }

    public final C1606520rnb<InterfaceC1621950sCU<AbstractC1622330sD6>> Zk1(AbstractC1621970sCW abstractC1621970sCW, InterfaceC1621950sCU<AbstractC1622330sD6> interfaceC1621950sCU) {
        HashMap<AbstractC1621970sCW, ObservableData<InterfaceC1621950sCU<AbstractC1622330sD6>>> map = this.f;
        ObservableData<InterfaceC1621950sCU<AbstractC1622330sD6>> c1606520rnb = map.get(abstractC1621970sCW);
        if (c1606520rnb == null) {
            c1606520rnb = new C1606520rnb<>(interfaceC1621950sCU);
            map.put(abstractC1621970sCW, c1606520rnb);
        }
        Intrinsics.checkNotNull(c1606520rnb, "null cannot be cast to non-null type com.bytedance.android.live.room.api.base.PublishData<com.bytedance.android.livesdk.arch.container.ITbContainer<com.bytedance.android.livesdk.arch.comp.AbsTbComp>>");
        return (C1606520rnb) c1606520rnb;
    }

    @Override // X.InterfaceC1622060sCf
    public final void fe0(AbstractC1621970sCW type, InterfaceC1621950sCU<AbstractC1622330sD6> container) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(container, "container");
        Zk1(type, container).LIZJ(container);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, io.reactivex.disposables.Disposable] */
    @Override // X.InterfaceC1622060sCf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.disposables.Disposable TX(X.AbstractC1621970sCW r6, kotlin.jvm.functions.Function1<? super X.InterfaceC1621950sCU<X.AbstractC1622330sD6>, kotlin.Unit> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            r0 = 0
            X.0rnb r1 = r5.Zk1(r6, r0)
            java.lang.Object r0 = r1.LIZ()
            if (r0 == 0) goto L23
            r7.invoke(r0)
            io.reactivex.disposables.Disposable r0 = io.reactivex.disposables.Disposables.empty()
            if (r0 != 0) goto L3d
        L23:
            io.reactivex.Observable<T> r3 = r1.LIZIZ
            if (r3 == 0) goto L3d
            kotlin.jvm.internal.ALambdaS505S0200000_32 r2 = new kotlin.jvm.internal.ALambdaS505S0200000_32
            r0 = 30
            r2.<init>(r4, r7, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 100
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            if (r0 == 0) goto L3d
            r4.element = r0
        L3d:
            T r0 = r4.element
            io.reactivex.disposables.Disposable r0 = (io.reactivex.disposables.Disposable) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.arch.context.TbContext.TX(X.0sCW, kotlin.jvm.functions.Function1):io.reactivex.disposables.Disposable");
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0sD2] */
    public TbContext(Context context, MiddlewareRoomContext roomContext, DataCenter dataCenter) {
        String idStr;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = roomContext;
        this.c = dataCenter;
        this.e = new ALambdaS863S0100000_32(this, 64);
        this.f = new HashMap<>();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.g = compositeDisposable;
        this.h = new TbTaskFlower(this);
        this.i = new HashMap<>();
        C1622410sDE c1622410sDE = new C1622410sDE(this, dataCenter);
        this.j = c1622410sDE;
        this.k = new InterfaceC1622450sDI() { // from class: X.0sD2
            public final C1606520rnb<C1622310sD4> LIZIZ = C07YO.LIZ();
            public final C1606520rnb<TbRecordState> LIZJ = C07YO.LIZ();
            public final C1606520rnb<C1622460sDJ> LIZLLL = C07YO.LIZ();
            public final C1606520rnb<C969290bDo> LJ = C07YO.LIZ();
            public final C1606520rnb<C1621910sCQ> LJFF = C07YO.LIZ();

            @Override // X.InterfaceC1622450sDI
            public final C1606520rnb LIZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1622450sDI
            public final C1606520rnb LIZIZ() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC1622450sDI
            public final C1606520rnb LIZJ() {
                return this.LJ;
            }

            @Override // X.InterfaceC1622450sDI
            public final C1606520rnb content() {
                return this.LJFF;
            }

            @Override // X.InterfaceC1622450sDI
            public final C1606520rnb lifecycle() {
                return this.LIZIZ;
            }
        };
        this.l = new HashMap<>();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 63));
        this.f6233m = lazy;
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(54));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TbContext");
        sb.append('_');
        sb.append(roomContext.hashCode());
        C183Q.LIZ(StringBuilderCache.release(sb), this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TbContext");
        sb2.append('_');
        sb2.append(dataCenter.hashCode());
        C183Q.LIZ(StringBuilderCache.release(sb2), this);
        C1622250sCy c1622250sCy = C1622250sCy.LIZIZ;
        c1622250sCy.getClass();
        Map<String, C1622280sD1> map = C1622250sCy.LJI;
        C1622280sD1 c1622280sD1 = (C1622280sD1) ((LinkedHashMap) map).get(C1622250sCy.LJ(dataCenter));
        if (c1622280sD1 != null) {
            c1622250sCy.getClass();
            C1622250sCy.LIZLLL(c1622280sD1);
        }
        String strLJ = C1622250sCy.LJ(dataCenter);
        IRoom iRoomLJ = C1883907Ji.LJ(dataCenter);
        String anchorId = null;
        if (iRoomLJ != null) {
            idStr = iRoomLJ.getIdStr();
            anchorId = iRoomLJ.getAnchorId();
        } else {
            idStr = null;
        }
        C079C.LIZ(dataCenter, false);
        C1622280sD1 c1622280sD12 = new C1622280sD1(strLJ, idStr, anchorId);
        map.put(strLJ, c1622280sD12);
        C1622250sCy.LJII = c1622280sD12;
        InterfaceC1623330sEi interfaceC1623330sEiZ6 = ((InterfaceC1618680s7D) lazy.getValue()).z6();
        if (interfaceC1623330sEiZ6 != null) {
            interfaceC1623330sEiZ6.clear();
        }
        IMiddlewareRoomService iMiddlewareRoomService = (IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class);
        if (iMiddlewareRoomService != null) {
            iMiddlewareRoomService.doOnToolbarViewModelInit(dataCenter);
        }
        ALogger.i("NewToolbarLog", "ViewModel init finish");
        c1622410sDE.LIZ();
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS592S0100000_32(this, 8)), compositeDisposable);
    }
}
