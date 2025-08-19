package com.bytedance.android.livesdk.arch.data;

import X.AbstractC1623410sEq;
import X.C1621880sCN;
import X.C1622230sCw;
import X.C1622240sCx;
import X.C1622830sDu;
import X.C1622850sDw;
import X.C1622960sE7;
import X.C1883907Ji;
import X.C1888507Lc;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616940s4P;
import X.InterfaceC1621890sCO;
import X.InterfaceC1622890sE0;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.arch.data.TbRoomDataPsContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarPlatformService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentSkin;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes27.dex */
public final class TbDataProcessService implements InterfaceC1616940s4P, OnMessageListener {
    public final MiddlewareRoomContext a;
    public final DataCenter b;
    public Context c;
    public boolean f;
    public C1622830sDu h;
    public final CompositeDisposable d = new CompositeDisposable();
    public final Map<Integer, IToolbarComponentSkin> e = new LinkedHashMap();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 65));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 66));

    public final List<C1888507Lc> LIZ() {
        InterfaceC1702406ep<List<C1888507Lc>> interfaceC1702406epLIZ;
        List<C1888507Lc> value;
        InterfaceC1622890sE0 interfaceC1622890sE0LIZ = C1622960sE7.LIZ(this.b, 2);
        if (interfaceC1622890sE0LIZ != null && (interfaceC1702406epLIZ = interfaceC1622890sE0LIZ.LIZ()) != null && (value = interfaceC1702406epLIZ.getValue()) != null && TypeIntrinsics.isMutableList(value)) {
            return value;
        }
        return new ArrayList();
    }

    @Override // X.InterfaceC1616940s4P
    public final void J1(DataCenter dataCenter) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        this.c = null;
        InterfaceC1591810rPs interfaceC1591810rPsLIZIZ = C1622960sE7.LIZIZ(dataCenter);
        if (interfaceC1591810rPsLIZIZ != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS916S0100000_32(this, 131));
        }
        this.f = true;
        this.d.clear();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IRoom iRoomLJ;
        Context context = this.c;
        MiddlewareRoomContext middlewareRoomContext = this.a;
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            iRoomLJ = C1883907Ji.LJ(dataCenter);
        } else {
            iRoomLJ = null;
        }
        C1622850sDw c1622850sDw = new C1622850sDw(context, middlewareRoomContext, iRoomLJ, this.b, iMessage, null);
        Iterator it = ((List) this.i.getValue()).iterator();
        while (it.hasNext()) {
            ((AbstractC1623410sEq) it.next()).LIZ(c1622850sDw);
            Intrinsics.checkNotNull(c1622850sDw, "null cannot be cast to non-null type com.bytedance.android.livesdk.arch.data.TbMsgPsContext");
            c1622850sDw = c1622850sDw;
            if (c1622850sDw.LJII) {
                return;
            }
        }
    }

    @Override // X.InterfaceC1616940s4P
    public final void LJL(final IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        final DataCenter dataCenter = this.b;
        if (dataCenter == null) {
            return;
        }
        final TbRoomDataPsContext tbRoomDataPsContext = new TbRoomDataPsContext(this.c, this.a, room, dataCenter, TbDataFromType.Unknown, null, TbRoomDataPsContext.PipeType.Unknown);
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.arch.data.ParseRoomDataPs$process$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<TbRoomDataPsContext> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                IToolbarPlatformService iToolbarPlatformService = (IToolbarPlatformService) ServiceManager.getService(IToolbarPlatformService.class);
                if (iToolbarPlatformService != null) {
                    iToolbarPlatformService.doubleCheckToolbarData(room, dataCenter, new ALambdaS608S0200000_32(tbRoomDataPsContext, (TbRoomDataPsContext) it, (ObservableEmitter<TbRoomDataPsContext>) 3));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        RxUtilKt.LIZIZ(observableCreate.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 130), 101), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(80), 101)), this.d);
    }

    @Override // X.InterfaceC1616940s4P
    public final void H1(int i) {
        Object next;
        C1622830sDu c1622830sDu;
        Iterator<T> it = LIZ().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (((C1888507Lc) next).LIZ != i);
        C1888507Lc c1888507Lc = (C1888507Lc) next;
        if (c1888507Lc == null) {
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
            if (interfaceC1621890sCOLIZ != null) {
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comp_id", Integer.valueOf(i)));
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZJ("refreshExistComponent,刷新失败，获取不到toolbarModel");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry : mapMapOf.entrySet()) {
                        simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                C1622230sCw c1622230sCw = new C1622230sCw("refreshExistComponent,刷新失败，获取不到toolbarModel");
                if (mapMapOf != null && (true ^ mapMapOf.isEmpty())) {
                    for (Map.Entry entry2 : mapMapOf.entrySet()) {
                        c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
                return;
            }
            return;
        }
        if (!this.f && (c1622830sDu = this.h) != null) {
            c1888507Lc.LJIIJJI.LIZ = Boolean.FALSE;
            c1622830sDu.LJIIJ(c1888507Lc);
        }
    }

    public TbDataProcessService(MiddlewareRoomContext middlewareRoomContext, DataCenter dataCenter) {
        this.a = middlewareRoomContext;
        this.b = dataCenter;
    }

    @Override // X.InterfaceC1616940s4P
    public final void I1(Context context, RoomContext roomContext, DataCenter dataCenter) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
        this.f = false;
        this.h = new C1622830sDu(context, roomContext, dataCenter);
        InterfaceC1591810rPs interfaceC1591810rPsLIZIZ = C1622960sE7.LIZIZ(dataCenter);
        if (interfaceC1591810rPsLIZIZ != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS916S0100000_32(this, 132));
        }
    }
}
