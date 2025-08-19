package com.bytedance.android.live.revlink.link.domain.anchorimpl;

import X.C14P7;
import X.C17AR;
import X.C17IH;
import X.C20908016l1;
import X.C20914716m6;
import X.C20931516oo;
import X.C20971216vD;
import X.C20974716vm;
import X.C21223317um;
import X.C967820bBR;
import X.InterfaceC1487320ohL;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20920216mz;
import X.InterfaceC20923716nY;
import X.InterfaceC20957416sz;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService;
import com.bytedance.android.livesdk.link.model.bridge.ILinkLeaveResultBridge;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DomainLaunchTask extends C20914716m6 implements InterfaceC20957416sz, InterfaceC20888816hv {
    public final InterfaceC20923716nY a;
    public final C20974716vm b;
    public final PushModeManagerService c;
    public final AnchorUILayoutManager d;
    public final InterfaceC1487320ohL e;
    public final String f;
    public final CompositeDisposable g;

    @Override // X.InterfaceC20957416sz
    public final void E(C20908016l1 leaveParams, Throwable th) {
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
    }

    @Override // X.InterfaceC20957416sz
    public final void G(C20908016l1 leaveParams, ExtraResponse<ILinkLeaveResultBridge, Extra> extraResponse) {
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20957416sz
    public final void LLZZLLIL(C20931516oo finishParams, Throwable th) {
        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
    }

    @Override // X.InterfaceC20957416sz
    public final void d(C20931516oo finishParams) {
        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
    }

    @Override // X.InterfaceC20957416sz
    public final void o(C14P7 joinChannelParams, Throwable th) {
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.b;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.b;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.b;
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJFF() {
        this.b.Yx0().setValue(C967820bBR.LIZJ);
        this.b.It0().LJIILIIL();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        LJIILL();
        InterfaceC20920216mz interfaceC20920216mzLJZ = this.b.LJZ();
        if (interfaceC20920216mzLJZ != null) {
            interfaceC20920216mzLJZ.hC(1, this);
        }
        InterfaceC20920216mz interfaceC20920216mzLJZ2 = this.b.LJZ();
        if (interfaceC20920216mzLJZ2 != null) {
            interfaceC20920216mzLJZ2.hC(7, this);
        }
        this.a.LLIZ(this);
        DisposableKt.bind(C17AR.LJI(this.b.LJJIII(), new DomainLaunchTask$attach$1(this)), this.g);
    }

    public final void LJIILL() {
        this.b.cI();
        if (this.b.oE0() && !this.a.isEngineOn()) {
            C21223317um.LIZJ(4, "RevenueLinkAnchorComponent", "rtc start wrong", null);
        }
        if (this.a.isEngineOn()) {
            LJFF();
        } else {
            this.b.cI();
        }
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        InterfaceC20920216mz interfaceC20920216mzLJZ = this.b.LJZ();
        if (interfaceC20920216mzLJZ != null) {
            interfaceC20920216mzLJZ.Xd1(1, this);
        }
        InterfaceC20920216mz interfaceC20920216mzLJZ2 = this.b.LJZ();
        if (interfaceC20920216mzLJZ2 != null) {
            interfaceC20920216mzLJZ2.Xd1(7, this);
        }
        this.a.LJLILLLLZI(this);
        this.g.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c1 A[PHI: r4
      0x00c1: PHI (r4v1 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r4v0 java.util.Map<java.lang.Long, java.lang.String>)
      (r4v9 java.util.Map<java.lang.Long, java.lang.String>)
      (r4v9 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:47:0x00bd, B:13:0x002a, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c6 A[PHI: r4 r5
      0x00c6: PHI (r4v2 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r4v1 java.util.Map<java.lang.Long, java.lang.String>)
      (r4v8 java.util.Map<java.lang.Long, java.lang.String>)
      (r4v8 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:50:0x00c2, B:18:0x0038, B:20:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r5v1 java.util.Map<java.lang.Long, java.lang.String>) = 
      (r5v0 java.util.Map<java.lang.Long, java.lang.String>)
      (r5v5 java.util.Map<java.lang.Long, java.lang.String>)
      (r5v5 java.util.Map<java.lang.Long, java.lang.String>)
     binds: [B:50:0x00c2, B:18:0x0038, B:20:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC20957416sz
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
            DATA r0 = r11.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge) r0
            com.bytedance.android.livesdk.link.model.IMultiAnchorLinkmicRtcLiveCoreData r0 = X.C0AUU.LIZ(r0)
            r7 = 0
            if (r0 != 0) goto Lcb
            r2 = r7
        L16:
            com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService r3 = r9.c
            if (r2 == 0) goto Lbc
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r0 = r2.LIZ
            if (r0 == 0) goto Lbc
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge r0 = r0.getMultiAnchorLinkMicRtcInfo()
            if (r0 == 0) goto Lbc
            java.util.Map r4 = r0.getPushStreamModeRTCMap()
        L28:
            com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge r0 = r2.LIZIZ
            if (r0 == 0) goto Lc1
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge r0 = r0.getMultiAnchorLiveCoreInfo()
            if (r0 == 0) goto Lc1
            java.util.Map r5 = r0.getPushStreamModeLiveCoreMap()
        L36:
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r0 = r2.LIZ
            if (r0 == 0) goto Lc6
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge r0 = r0.getMultiAnchorLinkMicRtcInfo()
            if (r0 == 0) goto Lc6
            java.util.Map r6 = r0.getRtcInfoMap()
        L44:
            com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge r0 = r2.LIZIZ
            if (r0 == 0) goto L52
            com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge r0 = r0.getMultiAnchorLiveCoreInfo()
            if (r0 == 0) goto L52
            java.util.Map r7 = r0.getLiveCoreExtInfoMap()
        L52:
            java.lang.String r8 = "joinChannelSuccess"
            com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService.LIZJ(r3, r4, r5, r6, r7, r8)
            X.16vr r2 = new X.16vr
            DATA r0 = r11.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge) r0
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge r0 = r0.getAnchorLayOutInfo()
            r1 = 0
            if (r0 == 0) goto Lba
            int r3 = r0.getUiLayout()
        L68:
            DATA r0 = r11.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge) r0
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge r0 = r0.getAnchorLayOutInfo()
            if (r0 == 0) goto Lb8
            int r4 = r0.getRange()
        L76:
            com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent$UpdateAnchorLayoutType r0 = com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown
            int r5 = r0.ordinal()
            DATA r0 = r11.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge) r0
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge r0 = r0.getAnchorLayOutInfo()
            if (r0 == 0) goto Lb6
            boolean r6 = r0.isOrientation()
        L8a:
            X.16vm r0 = r9.b
            java.lang.String r7 = r0.Y5()
            X.0AKV r8 = new X.0AKV
            DATA r0 = r11.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge) r0
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge r0 = r0.getAnchorLayOutInfo()
            if (r0 == 0) goto La2
            java.util.Map r0 = r0.getLayoutDetails()
            if (r0 != 0) goto La8
        La2:
            kotlin.Pair[] r0 = new kotlin.Pair[r1]
            java.util.Map r0 = com.bytedance.revenue.platform.api.core.MapKt.kmpMapOf(r0)
        La8:
            r8.<init>(r0)
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager r1 = r9.d
            java.lang.String r0 = "bizOptLink"
            r1.LJFF(r2, r0)
            return
        Lb6:
            r6 = 0
            goto L8a
        Lb8:
            r4 = 0
            goto L76
        Lba:
            r3 = 0
            goto L68
        Lbc:
            r4 = r7
            if (r2 == 0) goto Lc1
            goto L28
        Lc1:
            r5 = r7
            if (r2 == 0) goto Lc6
            goto L36
        Lc6:
            r6 = r7
            if (r2 == 0) goto L52
            goto L44
        Lcb:
            X.16l3 r2 = new X.16l3
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r1 = r0.getRtcInfo()
            com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge r0 = r0.getLiveCoreInfo()
            r2.<init>(r1, r0)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.domain.anchorimpl.DomainLaunchTask.F(X.14P7, com.bytedance.android.live.network.response.ExtraResponse):void");
    }

    public DomainLaunchTask(InterfaceC20923716nY anchorRtcManager, C17IH linkInManger, C20974716vm context, PushModeManagerService pushManager, AnchorUILayoutManager uiLayoutManager, InterfaceC1487320ohL revRoomService, C20971216vD streamMixManager) {
        Intrinsics.checkNotNullParameter(anchorRtcManager, "anchorRtcManager");
        Intrinsics.checkNotNullParameter(linkInManger, "linkInManger");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushManager, "pushManager");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(streamMixManager, "streamMixManager");
        this.a = anchorRtcManager;
        this.b = context;
        this.c = pushManager;
        this.d = uiLayoutManager;
        this.e = revRoomService;
        this.f = "DomainLaunchTask";
        this.g = new CompositeDisposable();
    }
}
