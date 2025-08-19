package com.bytedance.android.live.revlink.link.biz.component;

import X.AbstractC20907416kv;
import X.AbstractC20930516oe;
import X.AnonymousClass1768;
import X.C0UVF;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C14P7;
import X.C17AR;
import X.C17G4;
import X.C20523015Cf;
import X.C20864816e3;
import X.C20867316eS;
import X.C20881316gi;
import X.C20893516ig;
import X.C20898216jR;
import X.C20899416jd;
import X.C20899516je;
import X.C20900316jm;
import X.C20905316ka;
import X.C20906116ki;
import X.C20907916l0;
import X.C20908016l1;
import X.C20908116l2;
import X.C20909616lH;
import X.C20921316nA;
import X.C20923916na;
import X.C20925916nu;
import X.C20936016pX;
import X.C20939316q4;
import X.C20962216tl;
import X.C20974916vo;
import X.C21120817eF;
import X.C21198317qk;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1162204Zt;
import X.InterfaceC1487320ohL;
import X.InterfaceC1641590siA;
import X.InterfaceC20867216eR;
import X.InterfaceC20872216fF;
import X.InterfaceC20887716hk;
import X.InterfaceC20888816hv;
import X.InterfaceC20893416if;
import X.InterfaceC20896516jA;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20907116ks;
import X.InterfaceC20908616l7;
import X.InterfaceC20912116lg;
import X.InterfaceC20920216mz;
import X.InterfaceC20923716nY;
import X.InterfaceC20941316qO;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS345S0200000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiSurvivalBattleContext;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService;
import com.bytedance.android.livesdk.link.model.bridge.ILinkLeaveResultBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class MultiBizLifeControlComponent extends C20908116l2 implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC20896516jA b;
    public final InterfaceC1487320ohL c;
    public final C20899516je d;
    public final InterfaceC1641590siA e;
    public final InterfaceC20923716nY f;
    public final PushModeManagerService g;
    public final AnchorUILayoutManager h;
    public final Function1<String, Unit> i;
    public final Function0<Unit> j;
    public final String k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public C0UVF f6135m;
    public Function0<Unit> n;
    public String o;
    public boolean p;
    public boolean q;
    public final C17G4 r;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.k;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    public final void LJI() {
        int i;
        C20962216tl c20962216tlEm0;
        long channelID = this.a.getChannelID();
        int scene = this.a.getScene();
        C20906116ki c20906116kiLJIILJJIL = C20900316jm.LJIILJJIL(this);
        if (c20906116kiLJIILJJIL != null) {
            i = c20906116kiLJIILJJIL.LIZJ;
        } else {
            i = 0;
        }
        C14P7 c14p7 = new C14P7(scene, i, 16, channelID);
        InterfaceC20920216mz interfaceC20920216mzLJZ = this.a.LJZ();
        if (interfaceC20920216mzLJZ != null && (c20962216tlEm0 = interfaceC20920216mzLJZ.em0()) != null) {
            c20962216tlEm0.LIZ(c14p7);
        }
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.q = false;
        this.l.clear();
        InterfaceC20920216mz interfaceC20920216mzLJZ = this.a.LJZ();
        if (interfaceC20920216mzLJZ != null) {
            interfaceC20920216mzLJZ.Xd1(7, this);
        }
        InterfaceC20920216mz interfaceC20920216mzLJZ2 = this.a.LJZ();
        if (interfaceC20920216mzLJZ2 != null) {
            interfaceC20920216mzLJZ2.Xd1(1, this);
        }
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        this.q = true;
        DisposableKt.bind(C17AR.LJIIIIZZ(this.b.s11(), new MultiBizLifeControlComponent$attach$1(this)), this.l);
        DisposableKt.bind(this.e.i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new MultiBizLifeControlComponent$attach$2(this), 540)), this.l);
        InterfaceC20920216mz interfaceC20920216mzLJZ2 = this.a.LJZ();
        if (interfaceC20920216mzLJZ2 != null) {
            interfaceC20920216mzLJZ2.hC(7, this);
        }
        if (C20864816e3.LIZ() && (interfaceC20920216mzLJZ = this.a.LJZ()) != null) {
            interfaceC20920216mzLJZ.hC(1, this);
        }
        this.h.LIZLLL(C20907916l0.LIZ(this.a), "multi_launch");
        if (this.f.isEngineOn()) {
            LJIIIZ("switch_scene or pre enter");
            C20900316jm.LJJZZI(this).LJIILIIL(C20900316jm.LJIILJJIL(this));
            this.d.z.setValue(Unit.INSTANCE);
        } else {
            C20906116ki c20906116kiLJIILJJIL = C20900316jm.LJIILJJIL(this);
            if (c20906116kiLJIILJJIL != null && c20906116kiLJIILJJIL.LIZIZ()) {
                C20923916na c20923916naLJJZZI = C20900316jm.LJJZZI(this);
                C20906116ki c20906116kiLJIILJJIL2 = C20900316jm.LJIILJJIL(this);
                c20923916naLJJZZI.getClass();
                C21223317um.LIZJ(4, "ttlive_anchor_link", "unexpected join_channel when should skip request", null);
                JSONObject jSONObject = new JSONObject();
                C20881316gi.LIZLLL(jSONObject, "connection_context", String.valueOf(c20906116kiLJIILJJIL2));
                C20939316q4 c20939316q4LJIILL = c20923916naLJJZZI.LJIILL();
                if (c20939316q4LJIILL != null) {
                    c20939316q4LJIILL.LJJJJJ("unexpected_join_channel", jSONObject, true);
                }
            }
            LJI();
        }
        C20906116ki c20906116kiLJIILJJIL3 = C20900316jm.LJIILJJIL(this);
        if (c20906116kiLJIILJJIL3 != null && c20906116kiLJIILJJIL3.LJ) {
            LJIIIZ("load widget: pk_to_link");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006b A[PHI: r5
      0x006b: PHI (r5v1 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r5v0 java.util.Map<java.lang.Long, java.lang.String>)
      (r5v7 java.util.Map<java.lang.Long, java.lang.String>)
      (r5v7 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:35:0x0068, B:13:0x001c, B:15:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f A[PHI: r5 r6
      0x006f: PHI (r5v2 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r5v1 java.util.Map<java.lang.Long, java.lang.String>)
      (r5v6 java.util.Map<java.lang.Long, java.lang.String>)
      (r5v6 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:38:0x006c, B:18:0x002a, B:20:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r6v1 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r6v0 java.util.Map<java.lang.Long, java.lang.String>)
      (r6v5 java.util.Map<java.lang.Long, java.lang.String>)
      (r6v5 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:38:0x006c, B:18:0x002a, B:20:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0073 A[PHI: r5 r6 r7
      0x0073: PHI (r5v3 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r5v2 java.util.Map<java.lang.Long, java.lang.String>)
      (r5v5 java.util.Map<java.lang.Long, java.lang.String>)
      (r5v5 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:41:0x0070, B:23:0x0038, B:25:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0073: PHI (r6v2 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r6v1 java.util.Map<java.lang.Long, java.lang.String>)
      (r6v4 java.util.Map<java.lang.Long, java.lang.String>)
      (r6v4 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:41:0x0070, B:23:0x0038, B:25:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0073: PHI (r7v1 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r7v0 java.util.Map<java.lang.Long, java.lang.String>)
      (r7v3 java.util.Map<java.lang.Long, java.lang.String>)
      (r7v3 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:41:0x0070, B:23:0x0038, B:25:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.String r11) {
        /*
            r10 = this;
            X.16ki r0 = X.C20900316jm.LJIILJJIL(r10)
            r2 = 0
            if (r0 != 0) goto L75
            r3 = r2
        L8:
            com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService r4 = r10.g
            if (r3 == 0) goto L67
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r0 = r3.LIZ
            if (r0 == 0) goto L67
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge r0 = r0.getMultiAnchorLinkMicRtcInfo()
            if (r0 == 0) goto L67
            java.util.Map r5 = r0.getPushStreamModeRTCMap()
        L1a:
            com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge r0 = r3.LIZIZ
            if (r0 == 0) goto L6b
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge r0 = r0.getMultiAnchorLiveCoreInfo()
            if (r0 == 0) goto L6b
            java.util.Map r6 = r0.getPushStreamModeLiveCoreMap()
        L28:
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r0 = r3.LIZ
            if (r0 == 0) goto L6f
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge r0 = r0.getMultiAnchorLinkMicRtcInfo()
            if (r0 == 0) goto L6f
            java.util.Map r7 = r0.getRtcInfoMap()
        L36:
            com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge r0 = r3.LIZIZ
            if (r0 == 0) goto L73
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge r0 = r0.getMultiAnchorLiveCoreInfo()
            if (r0 == 0) goto L73
            java.util.Map r8 = r0.getLiveCoreExtInfoMap()
        L44:
            r9 = r11
            com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService.LIZJ(r4, r5, r6, r7, r8, r9)
            com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager r1 = r10.h
            X.16ki r0 = X.C20900316jm.LJIILJJIL(r10)
            if (r0 == 0) goto L58
            com.bytedance.android.livesdk.link.model.IAnchorLayoutInfo r0 = r0.LJIJ
            if (r0 == 0) goto L58
            X.16vr r2 = X.C20907916l0.LIZIZ(r0)
        L58:
            r1.LJFF(r2, r9)
            X.16na r1 = X.C20900316jm.LJJZZI(r10)
            X.16ki r0 = X.C20900316jm.LJIILJJIL(r10)
            r1.LJIILIIL(r0)
            return
        L67:
            r5 = r2
            if (r3 == 0) goto L6b
            goto L1a
        L6b:
            r6 = r2
            if (r3 == 0) goto L6f
            goto L28
        L6f:
            r7 = r2
            if (r3 == 0) goto L73
            goto L36
        L73:
            r8 = r2
            goto L44
        L75:
            X.16l3 r3 = new X.16l3
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r1 = r0.LJIILL
            com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo r0 = r0.LJIILJJIL
            r3.<init>(r1, r0)
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.component.MultiBizLifeControlComponent.LJIIIZ(java.lang.String):void");
    }

    public final void LJIIIIZZ(String str, AbstractC20907416kv abstractC20907416kv) {
        InterfaceC1162204Zt<AbstractC20907416kv> interfaceC1162204ZtDY0;
        InterfaceC20893416if interfaceC20893416ifLJJIJL = C20900316jm.LJJIJL(this);
        if (interfaceC20893416ifLJJIJL != null && (interfaceC1162204ZtDY0 = interfaceC20893416ifLJJIJL.dY0()) != null) {
            interfaceC1162204ZtDY0.setValue(abstractC20907416kv);
        }
        InterfaceC20907116ks interfaceC20907116ksLJJIJIIJI = C20900316jm.LJJIJIIJI(this);
        if (interfaceC20907116ksLJJIJIIJI != null) {
            interfaceC20907116ksLJJIJIIJI.C9(str, abstractC20907416kv);
        }
    }

    @Override // X.C20908116l2, X.InterfaceC20957416sz
    public final void o(C14P7 joinChannelParams, Throwable th) {
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
        super.o(joinChannelParams, th);
        C21120817eF.LIZ(0L, false, true, new AObjectS521S0100000_43(this, 148), 3);
        C20900316jm.LJJJJI(this).LJJ(joinChannelParams.LIZLLL, joinChannelParams.LIZ, C20867316eS.LIZ(joinChannelParams.LJ), th);
        C20900316jm.LJJLIL(this).LIZJ("linkmic/join_channel/", new C20899416jd(0, 0, 0, 7, null, 0, 0, null, null, null, null, 4087), th, C20867316eS.LIZ(joinChannelParams.LJ));
    }

    @Override // X.C20908116l2, X.InterfaceC20957416sz
    public final void E(C20908016l1 leaveParams, Throwable th) {
        ApiException apiException;
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
        C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "onLeaveFailed", null);
        leaveParams.LJII = true;
        C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(this);
        long j = leaveParams.LIZ;
        String reqSrc = leaveParams.LIZJ;
        long jLIZ = C20867316eS.LIZ(leaveParams.LJI);
        c20939316q4LJJJJI.getClass();
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_channel_id", Long.valueOf(j));
        linkedHashMap.put("req_from", reqSrc);
        c20939316q4LJJJJI.LIZ(linkedHashMap);
        c20939316q4LJJJJI.LJJJJ("anchor_leave_channel_failed", jLIZ, th, linkedHashMap);
        if (leaveParams.LIZLLL && (th instanceof ApiServerException) && (apiException = (ApiException) th) != null && apiException.getErrorCode() == 4004266) {
            C21198317qk.LIZIZ(((ApiServerException) th).getPrompt(), 0);
            C20900316jm.LJJJJI(this).LJJIII(leaveParams.LIZJ, false, (Exception) th);
        } else {
            C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "onLeaveFailed post onLeaveSuccess", null);
            C21120817eF.LIZ(0L, false, true, new AObjectS345S0200000_43(this, leaveParams, 29), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c9 A[PHI: r4
      0x00c9: PHI (r4v1 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r4v0 java.util.Map<java.lang.Long, java.lang.String>)
      (r4v9 java.util.Map<java.lang.Long, java.lang.String>)
      (r4v9 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:47:0x00c5, B:13:0x002d, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce A[PHI: r4 r5
      0x00ce: PHI (r4v2 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r4v1 java.util.Map<java.lang.Long, java.lang.String>)
      (r4v8 java.util.Map<java.lang.Long, java.lang.String>)
      (r4v8 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:50:0x00ca, B:18:0x003b, B:20:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r5v1 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r5v0 java.util.Map<java.lang.Long, java.lang.String>)
      (r5v5 java.util.Map<java.lang.Long, java.lang.String>)
      (r5v5 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:50:0x00ca, B:18:0x003b, B:20:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C20908116l2, X.InterfaceC20957416sz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(X.C14P7 r10, com.bytedance.android.live.network.response.ExtraResponse<com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge, com.bytedance.android.live.base.model.Extra> r11) {
        /*
            r9 = this;
            java.lang.String r0 = "joinChannelParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            super.F(r10, r11)
            DATA r0 = r11.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge) r0
            com.bytedance.android.livesdk.link.model.IMultiAnchorLinkmicRtcLiveCoreData r0 = X.C0AUU.LIZ(r0)
            r7 = 0
            if (r0 != 0) goto Ld3
            r2 = r7
        L19:
            com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService r3 = r9.g
            if (r2 == 0) goto Lc4
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r0 = r2.LIZ
            if (r0 == 0) goto Lc4
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge r0 = r0.getMultiAnchorLinkMicRtcInfo()
            if (r0 == 0) goto Lc4
            java.util.Map r4 = r0.getPushStreamModeRTCMap()
        L2b:
            com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge r0 = r2.LIZIZ
            if (r0 == 0) goto Lc9
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge r0 = r0.getMultiAnchorLiveCoreInfo()
            if (r0 == 0) goto Lc9
            java.util.Map r5 = r0.getPushStreamModeLiveCoreMap()
        L39:
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r0 = r2.LIZ
            if (r0 == 0) goto Lce
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge r0 = r0.getMultiAnchorLinkMicRtcInfo()
            if (r0 == 0) goto Lce
            java.util.Map r6 = r0.getRtcInfoMap()
        L47:
            com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge r0 = r2.LIZIZ
            if (r0 == 0) goto L55
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge r0 = r0.getMultiAnchorLiveCoreInfo()
            if (r0 == 0) goto L55
            java.util.Map r7 = r0.getLiveCoreExtInfoMap()
        L55:
            java.lang.String r8 = "joinChannelSuccess"
            com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService.LIZJ(r3, r4, r5, r6, r7, r8)
            X.16vr r2 = new X.16vr
            DATA r0 = r11.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge) r0
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge r0 = r0.getAnchorLayOutInfo()
            r1 = 0
            if (r0 == 0) goto Lc2
            int r3 = r0.getUiLayout()
        L6b:
            DATA r0 = r11.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge) r0
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge r0 = r0.getAnchorLayOutInfo()
            if (r0 == 0) goto Lc0
            int r4 = r0.getRange()
        L79:
            com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent$UpdateAnchorLayoutType r0 = com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown
            int r5 = r0.ordinal()
            DATA r0 = r11.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge) r0
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge r0 = r0.getAnchorLayOutInfo()
            if (r0 == 0) goto Lbe
            boolean r6 = r0.isOrientation()
        L8d:
            X.16jq r0 = r9.a
            java.lang.String r7 = r0.Y5()
            X.0AKV r8 = new X.0AKV
            DATA r0 = r11.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge) r0
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge r0 = r0.getAnchorLayOutInfo()
            if (r0 == 0) goto La5
            java.util.Map r0 = r0.getLayoutDetails()
            if (r0 != 0) goto Lab
        La5:
            kotlin.Pair[] r0 = new kotlin.Pair[r1]
            java.util.Map r0 = com.bytedance.revenue.platform.api.core.MapKt.kmpMapOf(r0)
        Lab:
            r8.<init>(r0)
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager r1 = r9.h
            java.lang.String r0 = "joinChannelSuccess"
            r1.LJFF(r2, r0)
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r9.j
            r0.invoke()
            return
        Lbe:
            r6 = 0
            goto L8d
        Lc0:
            r4 = 0
            goto L79
        Lc2:
            r3 = 0
            goto L6b
        Lc4:
            r4 = r7
            if (r2 == 0) goto Lc9
            goto L2b
        Lc9:
            r5 = r7
            if (r2 == 0) goto Lce
            goto L39
        Lce:
            r6 = r7
            if (r2 == 0) goto L55
            goto L47
        Ld3:
            X.16l3 r2 = new X.16l3
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r1 = r0.getRtcInfo()
            com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge r0 = r0.getLiveCoreInfo()
            r2.<init>(r1, r0)
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.component.MultiBizLifeControlComponent.F(X.14P7, com.bytedance.android.live.network.response.ExtraResponse):void");
    }

    @Override // X.C20908116l2, X.InterfaceC20957416sz
    public final void G(C20908016l1 leaveParams, ExtraResponse<ILinkLeaveResultBridge, Extra> extraResponse) throws JSONException {
        long diamondCount;
        String strEZ;
        String str;
        String str2;
        boolean z;
        Object obj;
        int iOJ;
        boolean z2;
        Object obj2;
        boolean z3;
        int i;
        Object obj3;
        C20909616lH c20909616lHT90;
        String str3;
        C20909616lH c20909616lHT902;
        Integer num;
        Integer num2;
        C20909616lH c20909616lHT903;
        InterfaceC1162204Zt<String> interfaceC1162204ZtFY0;
        C20974916vo c20974916voLl0;
        PkMultiSurvivalBattleContext pkMultiSurvivalBattleContext;
        Integer num3;
        C20909616lH c20909616lHT904;
        AbstractC20930516oe abstractC20930516oeOv0;
        ILinkLeaveResultBridge iLinkLeaveResultBridge;
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
        Long lValueOf = null;
        C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "onLeaveSuccess", null);
        if (!leaveParams.LJII) {
            C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(this);
            long j = leaveParams.LIZ;
            String reqSrc = leaveParams.LIZJ;
            long jLIZ = C20867316eS.LIZ(leaveParams.LJI);
            c20939316q4LJJJJI.getClass();
            Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("req_channel_id", Long.valueOf(j));
            linkedHashMap.put("req_from", reqSrc);
            c20939316q4LJJJJI.LIZ(linkedHashMap);
            c20939316q4LJJJJI.LJII(linkedHashMap);
            c20939316q4LJJJJI.LJJJI(jLIZ, "anchor_leave_channel_success", linkedHashMap);
        }
        C20899516je c20899516je = this.d;
        long j2 = 0;
        if (extraResponse != null && (iLinkLeaveResultBridge = extraResponse.LIZJ) != null) {
            diamondCount = iLinkLeaveResultBridge.getDiamondCount();
        } else {
            diamondCount = 0;
        }
        c20899516je.s = diamondCount;
        if (!C20898216jR.LIZ(this.a)) {
            C20906116ki c20906116kiLJIILJJIL = C20900316jm.LJIILJJIL(this);
            if (c20906116kiLJIILJJIL != null && c20906116kiLJIILJJIL.LJIIZILJ > 0) {
                C20906116ki c20906116kiLJIILJJIL2 = C20900316jm.LJIILJJIL(this);
                if (c20906116kiLJIILJJIL2 != null) {
                    j2 = c20906116kiLJIILJJIL2.LJIIZILJ;
                }
            } else {
                j2 = this.d.p;
            }
            long jCurrentTimeMillis = (System.currentTimeMillis() - j2) / 1000;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            C17G4 c17g4 = this.r;
            if (c17g4 != null) {
                strEZ = c17g4.eZ();
            } else {
                strEZ = "connection_panel";
            }
            linkedHashMap2.put("enter_from", strEZ);
            int iLLILZ = C20900316jm.LJJIIZ(this).LLILZ();
            if (iLLILZ > 0) {
                linkedHashMap2.put("anchor_connect_status", String.valueOf(iLLILZ + 1));
            }
            C20893516ig c20893516igLJJIJLIJ = C20900316jm.LJJIJLIJ(this);
            if (c20893516igLJJIJLIJ != null) {
                lValueOf = Long.valueOf(c20893516igLJJIJLIJ.LIZ());
            }
            linkedHashMap2.put("channel_id", String.valueOf(lValueOf));
            linkedHashMap2.put("connection_time", String.valueOf(jCurrentTimeMillis));
            if (AnonymousClass1768.LIZLLL()) {
                str = "on";
            } else {
                str = "off";
            }
            linkedHashMap2.put("gift_guest_switch_type", str);
            linkedHashMap2.put("diamond", String.valueOf(this.d.s));
            linkedHashMap2.put("end_type", "disconnect");
            linkedHashMap2.put("invitee_list", this.o);
            if (this.d.n) {
                str2 = "active";
            } else {
                str2 = "passive";
            }
            linkedHashMap2.put("end_reason", str2);
            linkedHashMap2.put("connection_anchor_cnt", String.valueOf(this.d.o));
            InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
            if (interfaceC20912116lgLJJL != null && interfaceC20912116lgLJJL.Gh0()) {
                z = true;
            } else {
                z = false;
            }
            String str4 = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap2.put("is_npk", obj);
            linkedHashMap2.put("pk_cnt", "0");
            InterfaceC20912116lg interfaceC20912116lgLJJL2 = C20900316jm.LJJL(this);
            if (interfaceC20912116lgLJJL2 != null) {
                iOJ = interfaceC20912116lgLJJL2.oJ();
            } else {
                iOJ = 0;
            }
            linkedHashMap2.put("pk_n_cnt", String.valueOf(iOJ));
            InterfaceC20912116lg interfaceC20912116lgLJJL3 = C20900316jm.LJJL(this);
            if (interfaceC20912116lgLJJL3 != null && (abstractC20930516oeOv0 = interfaceC20912116lgLJJL3.Ov0()) != null && abstractC20930516oeOv0.LIZIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str5 = "pve";
            if (z2) {
                obj2 = "connection";
            } else {
                InterfaceC20912116lg interfaceC20912116lgLJJL4 = C20900316jm.LJJL(this);
                if (interfaceC20912116lgLJJL4 != null && interfaceC20912116lgLJJL4.LJJLI()) {
                    obj2 = "pve";
                } else {
                    obj2 = "pk";
                }
            }
            linkedHashMap2.put("room_status", obj2);
            linkedHashMap2.put("connection_type", C20900316jm.LJJLIIIJLLLLLLLZ(this).LIZJ());
            linkedHashMap2.put("is_manager", C20900316jm.LJJLIIIJLLLLLLLZ(this).LJIILIIL());
            C20900316jm.LJJLIIIJLLLLLLLZ(this).getClass();
            linkedHashMap2.put("audience_connect_cnt", String.valueOf(C20905316ka.LIZIZ()));
            C20921316nA c20921316nALJJIL = C20900316jm.LJJIL(this);
            C20906116ki c20906116kiLJIILJJIL3 = C20900316jm.LJIILJJIL(this);
            if (c20906116kiLJIILJJIL3 != null) {
                z3 = c20906116kiLJIILJJIL3.LJIIIZ;
            } else {
                z3 = false;
            }
            C20906116ki c20906116kiLJIILJJIL4 = C20900316jm.LJIILJJIL(this);
            if (c20906116kiLJIILJJIL4 != null) {
                i = c20906116kiLJIILJJIL4.LIZJ;
            } else {
                i = 0;
            }
            c20921316nALJJIL.getClass();
            linkedHashMap2.put("npk_link_type", C20921316nA.LJJIIJZLJL(i, z3, false));
            InterfaceC20908616l7 interfaceC20908616l7LJJJJLL = C20900316jm.LJJJJLL(this);
            if (interfaceC20908616l7LJJJJLL == null || (c20909616lHT904 = interfaceC20908616l7LJJJJLL.t90()) == null || !c20909616lHT904.LJFF) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            linkedHashMap2.put("is_oncemore", obj3);
            linkedHashMap2.put("is_manager", leaveParams.LJ);
            String strLJIILJJIL = C20900316jm.LJJLIIIJLLLLLLLZ(this).LJIILJJIL(0);
            String str6 = "";
            if (strLJIILJJIL == null) {
                strLJIILJJIL = "";
            }
            linkedHashMap2.put("invitee_list", strLJIILJJIL);
            linkedHashMap2.put("invite_mode", "connection");
            C20899516je c20899516je2 = this.d;
            if (c20899516je2.n && (num3 = c20899516je2.w) != null) {
                linkedHashMap2.put("anchor_connect_status", String.valueOf(num3.intValue()));
            }
            C20899516je c20899516je3 = this.d;
            if (c20899516je3.n && c20899516je3.f4313t) {
                InterfaceC20912116lg interfaceC20912116lgLJJL5 = C20900316jm.LJJL(this);
                if (interfaceC20912116lgLJJL5 == null || !interfaceC20912116lgLJJL5.LJJLI()) {
                    str5 = "pk";
                }
                linkedHashMap2.put("room_status", str5);
                String str7 = this.d.u;
                if (str7 != null) {
                    str6 = str7;
                }
                linkedHashMap2.put("invite_mode", str6);
                InterfaceC20908616l7 interfaceC20908616l7LJJJJLL2 = C20900316jm.LJJJJLL(this);
                if (interfaceC20908616l7LJJJJLL2 != null && (c20974916voLl0 = interfaceC20908616l7LJJJJLL2.ll0()) != null && (pkMultiSurvivalBattleContext = c20974916voLl0.LJFF) != null) {
                    if (pkMultiSurvivalBattleContext.LIZ(this.a.Y5())) {
                        str4 = "0";
                    }
                    linkedHashMap2.put("is_still_standing", str4);
                }
                Map<String, String> map = this.d.x;
                if (map != null) {
                    linkedHashMap2.putAll(map);
                }
            }
            InterfaceC20893416if interfaceC20893416ifLJJIJL = C20900316jm.LJJIJL(this);
            if (interfaceC20893416ifLJJIJL != null && (interfaceC1162204ZtFY0 = interfaceC20893416ifLJJIJL.FY0()) != null) {
                linkedHashMap2.put("connection_sub_type", interfaceC1162204ZtFY0.getValue());
            }
            InterfaceC20908616l7 interfaceC20908616l7LJJJJLL3 = C20900316jm.LJJJJLL(this);
            if (interfaceC20908616l7LJJJJLL3 != null && (c20909616lHT902 = interfaceC20908616l7LJJJJLL3.t90()) != null && (num = c20909616lHT902.LJI) != null && num.intValue() != 0) {
                InterfaceC20908616l7 interfaceC20908616l7LJJJJLL4 = C20900316jm.LJJJJLL(this);
                if (interfaceC20908616l7LJJJJLL4 != null && (c20909616lHT903 = interfaceC20908616l7LJJJJLL4.t90()) != null) {
                    num2 = c20909616lHT903.LJI;
                } else {
                    num2 = null;
                }
                linkedHashMap2.put("pk_time", String.valueOf(num2));
            }
            InterfaceC20908616l7 interfaceC20908616l7LJJJJLL5 = C20900316jm.LJJJJLL(this);
            if (interfaceC20908616l7LJJJJLL5 != null && (c20909616lHT90 = interfaceC20908616l7LJJJJLL5.t90()) != null && (str3 = c20909616lHT90.LJIILJJIL) != null) {
                linkedHashMap2.put("customize_pk_type", str3);
            }
            C20900316jm.LJJIZ(this).LIZLLL(linkedHashMap2);
            if (!StringsKt__StringsKt.isBlank(C20900316jm.LJJIL(this).LJIIL())) {
                linkedHashMap2.put("team_type", C20900316jm.LJJIL(this).LJIIL());
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap2);
            C20936016pX c20936016pX = new C20936016pX();
            C20900316jm.LJIJJ(this).LIZ(c20936016pX);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_over", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        Function0<Unit> function0 = this.n;
        if (function0 != null) {
            function0.invoke();
        }
        this.n = null;
        this.d.q = true;
        C21223317um.LIZJ(4, C20523015Cf.LIZ(this), "onLeaveSuccess end rtc and call onEndSuccess", null);
        if (this.f.isEngineOn()) {
            this.i.invoke("leaveSuccess");
            final String str8 = leaveParams.LIZJ;
            LJIIIIZZ("rtcEndSuccess", new AbstractC20907416kv(str8) { // from class: X.16kw
                public final String LIZIZ;

                @Override // X.AbstractC20907416kv
                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ);
                    sb.append('_');
                    sb.append(this.LIZIZ);
                    return StringBuilderCache.release(sb);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("RTCEndSuccess");
                    Intrinsics.checkNotNullParameter(str8, "reqSrc");
                    this.LIZIZ = str8;
                }
            });
        } else {
            final String str9 = leaveParams.LIZJ;
            LJIIIIZZ("rtcEndSuccess", new AbstractC20907416kv(str9) { // from class: X.16kw
                public final String LIZIZ;

                @Override // X.AbstractC20907416kv
                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ);
                    sb.append('_');
                    sb.append(this.LIZIZ);
                    return StringBuilderCache.release(sb);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("RTCEndSuccess");
                    Intrinsics.checkNotNullParameter(str9, "reqSrc");
                    this.LIZIZ = str9;
                }
            });
        }
    }

    public final void LJII(String reqSrc, String isManager, boolean z) {
        C20962216tl c20962216tlEm0;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        Intrinsics.checkNotNullParameter(isManager, "isManager");
        String strLIZ = C20523015Cf.LIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call leaveChannel from ");
        sb.append(reqSrc);
        sb.append(" and hasLeaveChannel: ");
        sb.append(this.p);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        if (this.p) {
            return;
        }
        this.p = true;
        InterfaceC20920216mz interfaceC20920216mzLJZ = this.a.LJZ();
        if (interfaceC20920216mzLJZ != null && (c20962216tlEm0 = interfaceC20920216mzLJZ.em0()) != null) {
            c20962216tlEm0.LIZIZ(new C20908016l1(this.a.getChannelID(), this.a.getScene(), reqSrc, z, isManager, C20925916nu.LIZ(reqSrc), 192));
        }
    }

    public final void LJFF(boolean z, boolean z2, final String reqSrc, Function0 function0) {
        int iLLILZ;
        InterfaceC1162204Zt<AbstractC20907416kv> interfaceC1162204ZtDY0;
        InterfaceC20941316qO linkUserCenter;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        Intrinsics.checkNotNullParameter(this, "<this>");
        InterfaceC20872216fF interfaceC20872216fFO0 = getLinkInstanceService().O0();
        if (interfaceC20872216fFO0 != null && (linkUserCenter = interfaceC20872216fFO0.getLinkUserCenter()) != null) {
            iLLILZ = linkUserCenter.LLILZ();
        } else {
            iLLILZ = 0;
        }
        this.f6135m = new C0UVF(iLLILZ, "disconnect");
        if (Intrinsics.areEqual(reqSrc, "close_icon_disconnect")) {
            this.d.LIZ(C20900316jm.LJJL(this), C20900316jm.LJJJJLL(this), z2);
            InterfaceC20908616l7 interfaceC20908616l7LJJJJLL = C20900316jm.LJJJJLL(this);
            if (interfaceC20908616l7LJJJJLL != null) {
                interfaceC20908616l7LJJJJLL.LLJJIJI();
            }
        }
        if (C20900316jm.LJJIJLIJ(this).LIZ() > 0) {
            this.n = function0;
            LJII(reqSrc, C20900316jm.LJJLIIIJLLLLLLLZ(this).LJIILIIL(), z);
            this.o = C20900316jm.LJIJJ(this).LJII();
            return;
        }
        InterfaceC20893416if interfaceC20893416ifLJJIJL = C20900316jm.LJJIJL(this);
        if (interfaceC20893416ifLJJIJL != null && (interfaceC1162204ZtDY0 = interfaceC20893416ifLJJIJL.dY0()) != null) {
            interfaceC1162204ZtDY0.setValue(new AbstractC20907416kv(reqSrc) { // from class: X.16kx
                public final String LIZIZ;

                @Override // X.AbstractC20907416kv
                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ);
                    sb.append('_');
                    sb.append(this.LIZIZ);
                    return StringBuilderCache.release(sb);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("UnExceptUnload");
                    Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
                    this.LIZIZ = reqSrc;
                }
            });
        }
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
        if (interfaceC20887716hkLJJIFFI == null) {
            return;
        }
        interfaceC20887716hkLJJIFFI.o4(64, false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MultiBizLifeControlComponent(InterfaceC20900716jq context, InterfaceC20896516jA linkInternalDataSet, InterfaceC1487320ohL interfaceC1487320ohL, C20899516je bizDataContext, InterfaceC1641590siA messageService, InterfaceC20923716nY rtcManager, PushModeManagerService pushManager, AnchorUILayoutManager uiLayoutManager, Function1<? super String, Unit> stopRtc, Function0<Unit> startRtc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(linkInternalDataSet, "linkInternalDataSet");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(pushManager, "pushManager");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(stopRtc, "stopRtc");
        Intrinsics.checkNotNullParameter(startRtc, "startRtc");
        this.a = context;
        this.b = linkInternalDataSet;
        this.c = interfaceC1487320ohL;
        this.d = bizDataContext;
        this.e = messageService;
        this.f = rtcManager;
        this.g = pushManager;
        this.h = uiLayoutManager;
        this.i = stopRtc;
        this.j = startRtc;
        this.k = "MultiBizLifeControlComponent";
        this.l = new CompositeDisposable();
        this.o = "";
        this.r = interfaceC1487320ohL.getRoomContext();
    }
}
