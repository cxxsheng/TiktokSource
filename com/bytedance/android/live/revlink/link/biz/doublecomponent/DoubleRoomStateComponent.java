package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.C0AHR;
import X.C170R;
import X.C17AR;
import X.C17PT;
import X.C20891616iN;
import X.C20895016iv;
import X.C20895516j0;
import X.C20900316jm;
import X.C20971216vD;
import X.C21000716zy;
import X.C21041417Fp;
import X.C21041517Fq;
import X.C2482709hO;
import X.C2482809hP;
import X.C658270Pl8;
import X.InterfaceC1487320ohL;
import X.InterfaceC1641590siA;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20919816mv;
import X.InterfaceC20923716nY;
import X.InterfaceC20981816wv;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import android.view.View;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.serialize.Json;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class DoubleRoomStateComponent implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final C20971216vD b;
    public final InterfaceC1641590siA c;
    public final C20895516j0 d;
    public final InterfaceC20923716nY e;
    public final C20891616iN f;
    public final InterfaceC1487320ohL g;
    public final String h;
    public final CompositeDisposable i;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.h;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        InterfaceC1641590siA interfaceC1641590siA = this.c;
        C2482709hO c2482709hO = C2482709hO.LJFF;
        Lazy lazy = C2482809hP.LIZ;
        Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
        DisposableKt.bind(interfaceC1641590siA.i91((C0AHR) C2482809hP.LIZLLL.getValue(), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new DoubleRoomStateComponent$attach$1(this), 673)), this.i);
        DisposableKt.bind(this.a.gd(new DoubleRoomStateComponent$attach$2(this), new DoubleRoomStateComponent$attach$3(this)), this.i);
        DisposableKt.bind(C17AR.LJ(this.d.a, false, new AObjectS332S0100000_43(this, 356)), this.i);
        System.currentTimeMillis();
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.W1(), new DoubleRoomStateComponent$attach$5(this)), this.i);
        C20900316jm.LJJIIZ(this).LIZLLL(1, 4, "show_link_list_dialog");
        this.a.y().ES().setValue(5);
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() throws JSONException {
        View viewLIZJ;
        boolean z;
        this.i.clear();
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        if (!((Boolean) C21000716zy.LJLILLLLZI.getValue(c21000716zy, C21000716zy.LIZIZ[78])).booleanValue()) {
            viewLIZJ = this.a.getCommonService().LIZJ(this.d.i);
        } else {
            viewLIZJ = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isSwitchToAnchor", this.d.g);
        if (viewLIZJ == null) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("rematchView", z);
        getLinkInstanceService().LLFII().LJFF(LiveTracingMonitorKt.EventModule.PK, "pk_detach", jSONObject);
        if (!this.d.g) {
            InterfaceC20919816mv interfaceC20919816mvLJIIIZ = C20900316jm.LJIIIZ(this);
            if (interfaceC20919816mvLJIIIZ != null) {
                interfaceC20919816mvLJIIIZ.reset();
            }
            if (viewLIZJ == null) {
                IRoomSpecificSceneTypeInfo sceneTypeInfo = this.g.getRoomContext().sF0().getSceneTypeInfo();
                if (sceneTypeInfo != null && sceneTypeInfo.isLandscapeVerticalRoom() == 1) {
                    ((IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class)).vZ();
                }
            } else {
                this.a.It0().LJIIIZ();
            }
        }
        C20895516j0 c20895516j0 = this.d;
        C21041517Fq c21041517FqLIZ = C21041417Fp.LIZ(3, viewLIZJ, false, c20895516j0.h, c20895516j0.g, false, 0, false, false, null, 1996);
        this.a.y().cm0().setValue(c21041517FqLIZ);
        this.a.LLJJIJIL().Lo(c21041517FqLIZ);
        this.a.y().ES().setValue(0);
    }

    public static void LIZ(DoubleRoomStateComponent doubleRoomStateComponent, boolean z, String str) {
        int i;
        C20895016iv c20895016iv = new C20895016iv();
        if (z) {
            i = 100102;
        } else {
            i = 100101;
        }
        c20895016iv.LJIIIZ(i);
        String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
        currentUserId.toString();
        c20895016iv.LJFF(currentUserId);
        if (str == null) {
            str = "";
        }
        c20895016iv.LJ(str);
        c20895016iv.LJIIIIZZ();
        c20895016iv.LJI();
        c20895016iv.LJII();
        InterfaceC20981816wv interfaceC20981816wvLJIL = C20900316jm.LJIL(doubleRoomStateComponent);
        long channelID = doubleRoomStateComponent.a.getChannelID();
        String json = GsonProtectorUtils.toJson(Json.getGson(), c20895016iv);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        DisposableKt.bind(C17AR.LIZ(interfaceC20981816wvLJIL.LJIILL(channelID, json)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(168), 674), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(169), 675)), doubleRoomStateComponent.i);
    }

    public DoubleRoomStateComponent(InterfaceC20900716jq context, C20971216vD streamMixManagerService, InterfaceC1641590siA messageService, C20895516j0 bizDataContext, InterfaceC20923716nY rtcManager, C20891616iN dataContextHolder, InterfaceC1487320ohL roomService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(streamMixManagerService, "streamMixManagerService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(dataContextHolder, "dataContextHolder");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = context;
        this.b = streamMixManagerService;
        this.c = messageService;
        this.d = bizDataContext;
        this.e = rtcManager;
        this.f = dataContextHolder;
        this.g = roomService;
        this.h = "DoubleCompactComponent";
        this.i = new CompositeDisposable();
        new C170R(rtcManager);
    }
}
