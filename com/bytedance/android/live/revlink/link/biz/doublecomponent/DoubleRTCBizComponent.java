package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.AbstractC20930516oe;
import X.C0P7B;
import X.C1615770s2W;
import X.C17AR;
import X.C17CZ;
import X.C20523015Cf;
import X.C20863616dr;
import X.C20878516gG;
import X.C20880316gY;
import X.C20892516iW;
import X.C20895516j0;
import X.C20898716jW;
import X.C20900316jm;
import X.C20914716m6;
import X.C20924616nh;
import X.C20931516oo;
import X.C20951916s6;
import X.C20958016t5;
import X.C20962216tl;
import X.C20971216vD;
import X.C20991716yW;
import X.C20993716yq;
import X.C21000716zy;
import X.C21041417Fp;
import X.C21041517Fq;
import X.C21198317qk;
import X.C21223317um;
import X.C643790P6w;
import X.C658270Pl8;
import X.C670470QBm;
import X.InterfaceC1487320ohL;
import X.InterfaceC20888816hv;
import X.InterfaceC20896516jA;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20912116lg;
import X.InterfaceC20920216mz;
import X.InterfaceC20923716nY;
import X.InterfaceC20938116ps;
import Y.AObjectS521S0100000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class DoubleRTCBizComponent extends C20914716m6 implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC20923716nY b;
    public final InterfaceC1487320ohL c;
    public final InterfaceC20896516jA d;
    public final DoublePKLaunchComponent e;
    public final C20895516j0 f;
    public final DoubleBizLifeControlOperationComponent g;
    public final InterfaceC20896516jA h;
    public final C20971216vD i;
    public final String j;
    public final Lazy k;
    public final CompositeDisposable l;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.j;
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

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJFF() {
        this.f.a.setValue(LinkState.TURN_ON_ENGINE_SUCCEED);
        this.a.getCommonService().LJIIIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("room_id", String.valueOf(this.a.getRoomID())), TuplesKt.to("channel_id", String.valueOf(this.a.getChannelID())), TuplesKt.to("module", "PK"), TuplesKt.to("linker_session_id", this.b.LLJJIJI())));
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.b.LJLILLLLZI(this);
        if (this.b.isEngineOn() && !this.f.g) {
            if (C20900316jm.LJJLL(this).LJ()) {
                this.b.LIZJ(false);
            }
            this.g.LJFF("onDestroy");
            this.f.a.setValue(LinkState.TURN_OFF_ENGINE_SUCCEED);
        }
        this.a.getCommonService().LJIIIZ(null);
        this.l.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        this.b.LLIZ(this);
        if (this.b.isEngineOn()) {
            C20951916s6 c20951916s6 = C20951916s6.LIZ;
            c20951916s6.getClass();
            if (((Boolean) C20951916s6.LJII.getValue(c20951916s6, C20951916s6.LIZIZ[5])).booleanValue()) {
                this.b.H5(true);
            }
            C0P7B.LLLIZZ.getClass();
            C0P7B c0p7b = C643790P6w.LIZJ;
            if (c0p7b != null) {
                this.b.LLJJ(new C20993716yq(c0p7b), 1, 2);
            } else {
                return;
            }
        }
        if (C20900316jm.LJJLL(this).LJ()) {
            this.b.LIZJ(true);
        }
        C20951916s6 c20951916s62 = C20951916s6.LIZ;
        c20951916s62.getClass();
        if (((Boolean) C20951916s6.LJIIIIZZ.getValue(c20951916s62, C20951916s6.LIZIZ[6])).booleanValue()) {
            this.b.LJIJI(c20951916s62.LIZ());
        }
        LJFF();
        DisposableKt.bind(C17AR.LIZLLL(this.h.Mv(), new DoubleRTCBizComponent$attach$1(this)), this.l);
        this.b.LJJJIL(new C20993716yq(this.i));
        for (Map.Entry<String, Object> entry : C20878516gG.LIZIZ(this.b.LJJIFFI().LIZLLL()).entrySet()) {
            String strLIZ = C20523015Cf.LIZ(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("consume exist remoteView for linkerID: ");
            sb.append(entry.getKey());
            C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
            if (entry.getKey() != this.a.Gc1()) {
                onUserJoined(entry.getKey());
                LLLZL(0, 0, entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LLZILL(String str) {
        String str2;
        C670470QBm chorusService;
        C20991716yW c20991716yWLJIIIIZZ;
        String str3;
        if (C1615770s2W.LIZ.LIZ() && (chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService()) != null && chorusService.LJ() && (c20991716yWLJIIIIZZ = this.b.LJJIFFI().LJIIIIZZ(str)) != null && c20991716yWLJIIIIZZ.LJIIIIZZ) {
            InterfaceC20923716nY interfaceC20923716nY = this.b;
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            interfaceC20923716nY.LJLJI(str3, 0, "reenter");
        }
        C20892516iW c20892516iWLJJJLZIJ = C20900316jm.LJJJLZIJ(this);
        if (c20892516iWLJJJLZIJ != null) {
            str2 = c20892516iWLJJJLZIJ.LIZIZ;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str, str2)) {
            this.b.LJJJIL(new C20993716yq(this.i));
        }
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void onUserJoined(String interactId) throws JSONException {
        C670470QBm chorusService;
        C20991716yW c20991716yWLJIIIIZZ;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        if (C1615770s2W.LIZ.LIZ() && (chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService()) != null && chorusService.LJ() && (c20991716yWLJIIIIZZ = this.b.LJJIFFI().LJIIIIZZ(interactId)) != null && c20991716yWLJIIIIZZ.LJIIIIZZ) {
            this.b.LJLJI(interactId, 0, "pkChorusUserJoin");
        }
        if (StringsKt__StringsJVMKt.startsWith$default(interactId, "1_", false, 2, null) && C20900316jm.LJJLIIIIJ(this).LIZJ().length() > 0 && !Intrinsics.areEqual(interactId, C20900316jm.LJJLIIIIJ(this).LIZJ())) {
            IAnchorLinkUser iAnchorLinkUserLLILLL = C20900316jm.LJJIIZ(this).LLILLL(interactId, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("non-rival anchor ");
            sb.append(interactId);
            sb.append(" joined, linkUser=");
            sb.append(iAnchorLinkUserLLILLL);
            C21223317um.LJ("ttlive_pk_anchor", StringBuilderCache.release(sb), null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("interact_id", interactId);
            Intrinsics.checkNotNullParameter(this, "<this>");
            getLinkInstanceService().LLFII().LJFF(LiveTracingMonitorKt.EventModule.PK, "crosstalk", jSONObject);
            C21000716zy c21000716zy = C21000716zy.LIZ;
            c21000716zy.getClass();
            if (((Boolean) C21000716zy.LJJIIJZLJL.getValue(c21000716zy, C21000716zy.LIZIZ[27])).booleanValue()) {
                this.b.LJIIIZ(interactId, true, "rtc_user_join_crosstalk_backup");
            } else if (c21000716zy.LJIILL() && iAnchorLinkUserLLILLL == null) {
                this.b.LJIIIZ(interactId, true, "crosstalk_backup");
            }
        }
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJJI(long j, Exception exc) {
        long j2;
        C20962216tl c20962216tlEm0;
        C21198317qk.LIZ(R.string.__res_0x7f11a2a0, 0);
        C20892516iW c20892516iWLJJJLZIJ = C20900316jm.LJJJLZIJ(this);
        if (c20892516iWLJJJLZIJ != null) {
            j2 = c20892516iWLJJJLZIJ.LIZ;
        } else {
            j2 = 0;
        }
        InterfaceC20920216mz interfaceC20920216mzLIZJ = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ != null && (c20962216tlEm0 = interfaceC20920216mzLIZJ.em0()) != null) {
            c20962216tlEm0.LIZJ(new C20931516oo(1, "rtc_error", j2, C20863616dr.LIZ(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getMultiInteractMode(), 2) ? 1 : 0));
        }
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJJIL(String str, long j) {
        AbstractC20930516oe abstractC20930516oeOv0;
        if (!Intrinsics.areEqual(str, C20900316jm.LJIJJ(this).LJ()) && !Intrinsics.areEqual(str, C20900316jm.LJJLIIIIJ(this).LIZJ())) {
            return;
        }
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && (abstractC20930516oeOv0 = interfaceC20912116lgLJJL.Ov0()) != null && (abstractC20930516oeOv0 instanceof C20958016t5)) {
            this.e.k80(true, 8, false, false);
        } else {
            this.g.LIZ("rtc_user_leaved_callback");
        }
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJII(long j, Exception exc) {
        C20962216tl c20962216tlEm0;
        C20962216tl c20962216tlEm02;
        Intrinsics.checkNotNullParameter(this, "<this>");
        boolean zLIZ = C20863616dr.LIZ(getLinkInstanceService().LLJJJJ().LIZ(), 2);
        C21198317qk.LIZ(R.string.__res_0x7f119b2d, 1);
        long channelID = this.a.getChannelID();
        if (j == 10001) {
            C20924616nh.LJIJI(C20900316jm.LJJIIJZLJL(this), "live_pk_connect_timeout", null, null, 6);
            HashMap map = new HashMap();
            IRoomBase iRoomBaseSF0 = this.c.getRoomContext().sF0();
            map.put("room_id", String.valueOf(C20880316gY.LIZ(iRoomBaseSF0)));
            map.put("channel_id", Long.valueOf(this.a.getChannelID()));
            map.put(Scene.SCENE_SERVICE, "pk");
            map.put("issue_category", "rtc");
            map.put("issue_content", "rtc_first_remote_video_fail");
            try {
                JSONObject jSONObject = new JSONObject("");
                jSONObject.put("room_scene", ((IRoom) iRoomBaseSF0).getStreamType());
                jSONObject.put("link_mic_str", C20900316jm.LJIJJ(this).LJ());
                map.put("extra_str", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev.lin.biz.dou61.dou62", "feel", "java/lang/Throwable", ProfileManager.VERSION);
                C21223317um.LIZ("LinkCrossRoomViewModel", "feedbackLog Exception = " + th);
            }
            DisposableKt.bind(C17AR.LIZ(C20900316jm.LJIL(this).feedback(map)).subscribe(), this.l);
            InterfaceC20920216mz interfaceC20920216mzLIZJ = C20900316jm.LIZJ(this);
            if (interfaceC20920216mzLIZJ != null && (c20962216tlEm02 = interfaceC20920216mzLIZJ.em0()) != null) {
                c20962216tlEm02.LIZJ(new C20931516oo(1, "first_frame_timeout", channelID, zLIZ ? 1 : 0));
                return;
            }
            return;
        }
        InterfaceC20920216mz interfaceC20920216mzLIZJ2 = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ2 != null && (c20962216tlEm0 = interfaceC20920216mzLIZJ2.em0()) != null) {
            c20962216tlEm0.LIZJ(new C20931516oo(1, "rtc_start_error", channelID, zLIZ ? 1 : 0));
        }
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
        String str;
        if (strArr != null) {
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                if (strArr != null) {
                    str = strArr[i];
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, this.a.Gc1()) && zArr != null && zArr[i]) {
                    this.a.getLiveVideoClientFactory().F();
                    return;
                }
            }
        }
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LLLZL(int i, int i2, String str, Object obj) {
        if (Intrinsics.areEqual(str, C20900316jm.LJJLIIIIJ(this).LIZJ())) {
            C20900316jm.LJJLL(this).LJFF(C20900316jm.LJJLIIIIJ(this).LIZJ(), "onFirstRemoteVideoFrameRender");
            C21000716zy c21000716zy = C21000716zy.LIZ;
            c21000716zy.getClass();
            if (((Boolean) C21000716zy.LJJJJZ.getValue(c21000716zy, C21000716zy.LIZIZ[49])).booleanValue() && this.b.LLILII()) {
                this.b.LJJJJZI("pkEnsureStart");
                C20898716jW c20898716jWLJJJZ = C20900316jm.LJJJZ(this);
                c20898716jWLJJJZ.getClass();
                c20898716jWLJJJZ.LIZLLL(0, 1, "double_pk_ensure_start_interact", null, new LinkedHashMap());
            }
        }
        if (!Intrinsics.areEqual(str, C20900316jm.LJIJJ(this).LJI()) && !Intrinsics.areEqual(str, C20900316jm.LJJLIIIIJ(this).LIZJ())) {
            return;
        }
        if (obj != null) {
            C21041517Fq c21041517FqLIZ = C21041417Fp.LIZ(2, obj, false, false, false, false, 0, false, false, null, 2044);
            this.a.y().cm0().setValue(c21041517FqLIZ);
            this.a.LLJJIJIL().Lo(c21041517FqLIZ);
        }
        this.e.LJIJ(PkDoubleAnchorDataContext.BattleOpenSource.FirstFrame);
    }

    public DoubleRTCBizComponent(InterfaceC20900716jq context, InterfaceC20923716nY rtcManager, InterfaceC1487320ohL roomService, InterfaceC20896516jA linkDataSet, DoublePKLaunchComponent pkLaunchComponent, C20895516j0 bizDataContent, DoubleBizLifeControlOperationComponent lifeControlOperationComponent, InterfaceC20896516jA linkInternalDataSet, C20971216vD streamMixManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(linkDataSet, "linkDataSet");
        Intrinsics.checkNotNullParameter(pkLaunchComponent, "pkLaunchComponent");
        Intrinsics.checkNotNullParameter(bizDataContent, "bizDataContent");
        Intrinsics.checkNotNullParameter(lifeControlOperationComponent, "lifeControlOperationComponent");
        Intrinsics.checkNotNullParameter(linkInternalDataSet, "linkInternalDataSet");
        Intrinsics.checkNotNullParameter(streamMixManager, "streamMixManager");
        this.a = context;
        this.b = rtcManager;
        this.c = roomService;
        this.d = linkDataSet;
        this.e = pkLaunchComponent;
        this.f = bizDataContent;
        this.g = lifeControlOperationComponent;
        this.h = linkInternalDataSet;
        this.i = streamMixManager;
        this.j = "DoubleRTCBizComponent";
        this.k = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 166));
        this.l = new CompositeDisposable();
    }
}
