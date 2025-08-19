package com.bytedance.android.live.revlink.impl.multianchor.connect;

import X.AbstractC20938816pz;
import X.AbstractC20956016sl;
import X.AnonymousClass1753;
import X.C0P6E;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1614380s0H;
import X.C17G4;
import X.C20864816e3;
import X.C20868716eg;
import X.C20876516fw;
import X.C20878516gG;
import X.C20881216gh;
import X.C20881316gi;
import X.C20901916k2;
import X.C20902216k5;
import X.C20923916na;
import X.C20936416pb;
import X.C20937316pk;
import X.C20937516pm;
import X.C20937716po;
import X.C20937816pp;
import X.C20938516pw;
import X.C20939316q4;
import X.C20940616qH;
import X.C20940816qJ;
import X.C20962016tj;
import X.C20982016wx;
import X.C20987116xm;
import X.C20991216yR;
import X.C20991416yT;
import X.C20991716yW;
import X.C20993716yq;
import X.C21000516zw;
import X.C210137174y;
import X.C210138174z;
import X.C21223317um;
import X.C21248617yr;
import X.C2481609hD;
import X.C267520ATr;
import X.C658270Pl8;
import X.C785470Uko;
import X.C951570alE;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1616790s4A;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC20862716di;
import X.InterfaceC20871816fB;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20905216kZ;
import X.InterfaceC20923716nY;
import X.InterfaceC20938116ps;
import X.InterfaceC20938316pu;
import X.InterfaceC20938716py;
import X.InterfaceC20944716qw;
import X.InterfaceC20948916rc;
import X.InterfaceC406280Fpf;
import X.InterfaceC637280OsN;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS133S0000000_42;
import Y.AObjectS331S0100000_42;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfoKt;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class AnchorRtcConnectManager {
    public static final /* synthetic */ int LJIIL = 0;
    public InterfaceC20938716py LIZ;
    public final C20937516pm LIZIZ;
    public final IRoom LIZJ;
    public final InterfaceC1641580si9 LIZLLL;
    public final C17G4 LJ;
    public final CompositeDisposable LJFF;
    public boolean LJI;
    public boolean LJII;
    public final C20937816pp LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ;
    public final AnchorRtcConnectManager$configInvocation$1 LJIIJJI;

    public static InterfaceC20923716nY LJI() {
        InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
        if (interfaceC20862716diLIZLLL != null) {
            return interfaceC20862716diLIZLLL.LJLJLJ();
        }
        return null;
    }

    public final void LJ() {
        InterfaceC20923716nY interfaceC20923716nYLJI;
        C20991416yT c20991416yTLJJIFFI;
        List<C20991716yW> listLJIIIZ;
        InterfaceC20923716nY interfaceC20923716nYLJI2 = LJI();
        if (interfaceC20923716nYLJI2 != null && interfaceC20923716nYLJI2.isEngineOn() && (interfaceC20923716nYLJI = LJI()) != null && (c20991416yTLJJIFFI = interfaceC20923716nYLJI.LJJIFFI()) != null && (listLJIIIZ = c20991416yTLJJIFFI.LJIIIZ()) != null) {
            for (C20991716yW c20991716yW : listLJIIIZ) {
                Pair<Boolean, Boolean> pairLIZIZ = LIZIZ(c20991716yW.LIZ);
                boolean zBooleanValue = pairLIZIZ.getFirst().booleanValue();
                boolean zBooleanValue2 = pairLIZIZ.getSecond().booleanValue();
                if (zBooleanValue) {
                    if (!Intrinsics.areEqual(c20991716yW.LJIIJ, Boolean.valueOf(zBooleanValue2))) {
                        InterfaceC20923716nY interfaceC20923716nYLJI3 = LJI();
                        if (interfaceC20923716nYLJI3 != null) {
                            interfaceC20923716nYLJI3.LJJJJI(c20991716yW.LIZ, zBooleanValue2);
                        }
                        InterfaceC20923716nY interfaceC20923716nYLJI4 = LJI();
                        if (interfaceC20923716nYLJI4 != null) {
                            interfaceC20923716nYLJI4.LLJJJ(c20991716yW.LIZ, !zBooleanValue2, "ensureRemoteRenderStatus");
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("rtc user render status same ");
                        sb.append(c20991716yW);
                        C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", StringBuilderCache.release(sb), null);
                    }
                }
            }
        }
    }

    public final void LIZ() {
        NextLiveData<C20881216gh> nextLiveDataSk1;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        NextLiveData<Unit> nextLiveDataKw0;
        Observable observableLIZ2;
        Disposable disposableSubscribe2;
        Disposable disposableSubscribe3;
        InterfaceC1641580si9 interfaceC1641580si9 = this.LIZLLL;
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1641580si9.i91(C2481609hD.LIZJ, false, null);
            if (observableI91 != null && (disposableSubscribe3 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnchorRtcConnectManager$attach$1(this), 962))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.LJFF);
            }
        }
        if (C20864816e3.LIZ()) {
            InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
            if (interfaceC20896516jALIZ != null && (nextLiveDataKw0 = interfaceC20896516jALIZ.Kw0()) != null && (observableLIZ2 = C1614380s0H.LIZ(nextLiveDataKw0)) != null && (disposableSubscribe2 = observableLIZ2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 569), 986))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.LJFF);
            }
        } else {
            InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
            if (interfaceC20896516jALIZ2 != null && (nextLiveDataSk1 = interfaceC20896516jALIZ2.sk1()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataSk1)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 559), 964))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LJFF);
            }
        }
        C20937516pm c20937516pm = this.LIZIZ;
        C951570alE c951570alE = c20937516pm.g;
        KProperty<?>[] kPropertyArr = C20937516pm.p;
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c951570alE.LIZ(c20937516pm, kPropertyArr[1])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 561), 967)), this.LJFF);
        C20937516pm c20937516pm2 = this.LIZIZ;
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c20937516pm2.h.LIZ(c20937516pm2, kPropertyArr[2])).onEvent().subscribe(new AConsumerS130S0100000_43(this, 969)), this.LJFF);
        RxUtilKt.LIZIZ(this.LIZIZ.al1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 563), 971)), this.LJFF);
        C20937516pm c20937516pm3 = this.LIZIZ;
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c20937516pm3.i.LIZ(c20937516pm3, kPropertyArr[3])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 564), 979)), this.LJFF);
        C20937516pm c20937516pm4 = this.LIZIZ;
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c20937516pm4.l.LIZ(c20937516pm4, kPropertyArr[6])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 565), 981)), this.LJFF);
        RxUtilKt.LIZIZ(this.LIZIZ.bl1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 566), 983)), this.LJFF);
        if (C20864816e3.LIZ()) {
            RxUtilKt.LIZIZ(((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).registerOnlineListChange(new AObjectS331S0100000_42(this, 20)), this.LJFF);
        }
    }

    public final void LJIIJ(ILinkerInviteContent iLinkerInviteContent) {
        if (iLinkerInviteContent == null) {
            return;
        }
        if (!C20982016wx.LIZIZ()) {
            C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", "receive apply when not linking", null);
        } else {
            this.LIZIZ.el1(iLinkerInviteContent.getPreRtcInfo(), iLinkerInviteContent.getMultiChannelInfo(), "receiveApply");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.Boolean> LIZIZ(java.lang.String r6) {
        /*
            r5 = this;
            X.16pt r4 = X.C20905316ka.LIZ(r6)
            if (r4 != 0) goto Ld
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r0)
            return r0
        Ld:
            boolean r0 = r4.LIZ
            if (r0 == 0) goto L20
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = X.C20982016wx.LIZIZ()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        L20:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkAudienceFrameCanRender linkerID: "
            r2.append(r0)
            r2.append(r6)
            java.lang.String r0 = ", linkRoomID: "
            r2.append(r0)
            long r0 = r4.LJII
            r2.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r2 = "ttlive_anchor_connect_mgr"
            r1 = 0
            r0 = 4
            X.C21223317um.LIZJ(r0, r2, r3, r1)
            X.16pm r0 = r5.LIZIZ
            X.04Zy r0 = r0.al1()
            java.lang.Object r2 = r0.getValue()
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto L77
            long r0 = r4.LJII
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r1 = r2.get(r0)
            com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo r1 = (com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo) r1
            if (r1 == 0) goto L77
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = X.C20982016wx.LIZIZ()
            if (r0 == 0) goto L75
            boolean r1 = X.C20940616qH.LIZLLL(r1)
            r0 = 1
            if (r1 != r0) goto L75
        L6c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            return r0
        L75:
            r0 = 0
            goto L6c
        L77:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager.LIZIZ(java.lang.String):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.bytedance.android.livesdk.link.model.IAnchorApplyData r6) {
        /*
            r5 = this;
            java.lang.String r0 = "_applyResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Class<com.bytedance.android.livesdk.link.model.IAnchorApplyData> r0 = com.bytedance.android.livesdk.link.model.IAnchorApplyData.class
            X.17yn r4 = r6.castTo(r0)
            com.bytedance.android.livesdk.link.model.IAnchorApplyData r4 = (com.bytedance.android.livesdk.link.model.IAnchorApplyData) r4
            boolean r0 = X.C20982016wx.LIZIZ()
            if (r0 == 0) goto L14
            return
        L14:
            X.16pm r3 = r5.LIZIZ
            r3.getClass()
            java.lang.String r0 = "applyResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo r0 = r4.getPreRtcInfo()
            if (r0 == 0) goto L51
            boolean r1 = r0.getRtcJoinChannel()
            r0 = 1
            if (r1 != r0) goto L51
        L2b:
            r3.o = r0
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r1 = r4.getMultiRtcInfo()
            X.16pk r0 = r3.d
            r0.LJFF = r1
            com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo r1 = r4.getMultiLiveCoreInfo()
            X.16pk r0 = r3.d
            r0.LJI = r1
            com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo r1 = r4.getPreRtcInfo()
            com.bytedance.android.livesdk.link.model.IMultiChannelInfo r0 = r4.getMultiChannelInfo()
            java.lang.String r2 = "applySuccess"
            r3.el1(r1, r0, r2)
            X.16pm r0 = r5.LIZIZ
            boolean r0 = r0.o
            if (r0 != 0) goto L53
            return
        L51:
            r0 = 0
            goto L2b
        L53:
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r1 = r4.getMultiRtcInfo()
            java.lang.String r0 = ""
            java.lang.String r1 = X.C20940616qH.LIZIZ(r1, r0)
            com.bytedance.android.live.revlink.impl.model.BizType r0 = com.bytedance.android.live.revlink.impl.model.BizType.AnchorLink
            int r0 = r0.ordinal()
            r5.LJIILL(r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager.LJII(com.bytedance.android.livesdk.link.model.IAnchorApplyData):void");
    }

    public final void LJIIIIZZ(C20962016tj params) {
        AbstractC20956016sl value;
        LiveData<AbstractC20956016sl> liveDataCg;
        Intrinsics.checkNotNullParameter(params, "params");
        if (C20982016wx.LIZIZ()) {
            return;
        }
        InterfaceC20938316pu interfaceC20938316puLIZIZ = C20901916k2.LIZIZ();
        if (interfaceC20938316puLIZIZ != null && interfaceC20938316puLIZIZ.U1()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel ");
            sb.append(params.LIZLLL);
            sb.append(" success but still have invitee ");
            InterfaceC20938316pu interfaceC20938316puLIZIZ2 = C20901916k2.LIZIZ();
            if (interfaceC20938316puLIZIZ2 != null && (liveDataCg = interfaceC20938316puLIZIZ2.Cg()) != null) {
                value = liveDataCg.getValue();
            } else {
                value = null;
            }
            sb.append(value);
            C21223317um.LJ("ttlive_anchor_connect_mgr", StringBuilderCache.release(sb), null);
            return;
        }
        LJIILLIIL("cancelSuccess", true);
    }

    public final void LJIIJJI(ILinkerMessage linkerMessage) {
        Long lValueOf;
        AbstractC20956016sl value;
        LiveData<AbstractC20956016sl> liveDataCg;
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        if (C20982016wx.LIZIZ()) {
            return;
        }
        InterfaceC20938316pu interfaceC20938316puLIZIZ = C20901916k2.LIZIZ();
        if (interfaceC20938316puLIZIZ != null) {
            lValueOf = Long.valueOf(interfaceC20938316puLIZIZ.getChannelId());
            if (lValueOf == null || lValueOf.longValue() != 0) {
            }
            LJIILLIIL("receiveCancel", true);
        }
        lValueOf = null;
        long linkerId = linkerMessage.getLinkerId();
        if (lValueOf == null || linkerId != lValueOf.longValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive cancel from another channel ");
            InterfaceC20938316pu interfaceC20938316puLIZIZ2 = C20901916k2.LIZIZ();
            if (interfaceC20938316puLIZIZ2 != null && (liveDataCg = interfaceC20938316puLIZIZ2.Cg()) != null) {
                value = liveDataCg.getValue();
            } else {
                value = null;
            }
            sb.append(value);
            sb.append(" msgLinker=");
            sb.append(linkerMessage.getLinkerId());
            C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", StringBuilderCache.release(sb), null);
            return;
        }
        LJIILLIIL("receiveCancel", true);
    }

    public final void LJIIL(ILinkerInviteContent iLinkerInviteContent) {
        boolean inviterWithAudience;
        ILinkMicInfo fromLinkMicInfo;
        String string;
        String interactIdStr;
        ILinkMicInfo fromLinkMicInfo2;
        Map<String, Boolean> map = this.LIZIZ.n;
        boolean z = true;
        String str = "";
        if (iLinkerInviteContent != null) {
            ILinkMicInfo fromLinkMicInfo3 = iLinkerInviteContent.getFromLinkMicInfo();
            if (fromLinkMicInfo3 == null || (interactIdStr = fromLinkMicInfo3.getInteractIdStr()) == null || interactIdStr.length() == 0 ? !((fromLinkMicInfo = iLinkerInviteContent.getFromLinkMicInfo()) == null || (string = Long.valueOf(fromLinkMicInfo.getInteractId()).toString()) == null) : !((fromLinkMicInfo2 = iLinkerInviteContent.getFromLinkMicInfo()) == null || (string = fromLinkMicInfo2.getInteractIdStr()) == null)) {
                str = string;
            }
            inviterWithAudience = iLinkerInviteContent.getInviterWithAudience();
        } else {
            inviterWithAudience = false;
        }
        map.put(str, Boolean.valueOf(inviterWithAudience));
        if (iLinkerInviteContent == null || iLinkerInviteContent.getInviteSource() == 2 || C20982016wx.LIZIZ()) {
            return;
        }
        C20937516pm c20937516pm = this.LIZIZ;
        c20937516pm.getClass();
        IPreRtcInfo preRtcInfo = iLinkerInviteContent.getPreRtcInfo();
        if (preRtcInfo == null || !preRtcInfo.getRtcJoinChannel()) {
            z = false;
        }
        c20937516pm.o = z;
        c20937516pm.d.LJFF = iLinkerInviteContent.getMultiRtcInfo();
        c20937516pm.d.LJI = iLinkerInviteContent.getMultiLiveCoreInfo();
        c20937516pm.el1(iLinkerInviteContent.getPreRtcInfo(), iLinkerInviteContent.getMultiChannelInfo(), "receiveInvite");
        if (!this.LIZIZ.o) {
            return;
        }
        LJIILL(iLinkerInviteContent.getBizType(), C20940616qH.LIZIZ(iLinkerInviteContent.getMultiRtcInfo(), iLinkerInviteContent.getToRtcExtInfo()), "receiveInvite");
    }

    public final void LJIILIIL(ILinkerMessage linkerMessage) {
        AbstractC20956016sl value;
        LiveData<AbstractC20956016sl> liveDataCg;
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        ILinkerReplyContent reply = linkerMessage.getReply();
        if (reply == null || C20982016wx.LIZIZ()) {
            return;
        }
        C20991416yT c20991416yTLJJIFFI = null;
        boolean z = false;
        if (((int) reply.getReplyStatus()) == 1) {
            LIZJ("onReceiveReplyOrPermit");
            if (linkerMessage.getMType() == 5 && linkerMessage.getScene() == 1 && reply.getSwitchToScene() == 7) {
                InterfaceC20923716nY interfaceC20923716nYLJI = LJI();
                if (interfaceC20923716nYLJI != null && interfaceC20923716nYLJI.isEngineOn()) {
                    this.LJIIIIZZ.LIZ();
                }
                C20937516pm c20937516pm = this.LIZIZ;
                InterfaceC20923716nY interfaceC20923716nYLJI2 = LJI();
                if (interfaceC20923716nYLJI2 != null) {
                    c20991416yTLJJIFFI = interfaceC20923716nYLJI2.LJJIFFI();
                }
                c20937516pm.getClass();
                IPreRtcInfo preRtcInfo = reply.getPreRtcInfo();
                if (preRtcInfo != null && preRtcInfo.getRtcJoinChannel()) {
                    z = true;
                }
                c20937516pm.o = z;
                c20937516pm.d.LJFF = reply.getMultiRtcInfo();
                c20937516pm.d.LJI = reply.getMultiLiveCoreInfo();
                c20937516pm.el1(reply.getPreRtcInfo(), reply.getMultiChannelInfo(), "receiveReply");
                if (c20991416yTLJJIFFI != null) {
                    c20937516pm.e.LJ(c20991416yTLJJIFFI, reply.getPreRtcInfo());
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC20938316pu interfaceC20938316puLIZIZ = C20901916k2.LIZIZ();
        if (interfaceC20938316puLIZIZ != null && interfaceC20938316puLIZIZ.U1()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive reject from ");
            sb.append(reply.getToUid());
            sb.append(" but still have invitee ");
            InterfaceC20938316pu interfaceC20938316puLIZIZ2 = C20901916k2.LIZIZ();
            if (interfaceC20938316puLIZIZ2 != null && (liveDataCg = interfaceC20938316puLIZIZ2.Cg()) != null) {
                value = liveDataCg.getValue();
            } else {
                value = null;
            }
            sb.append(value);
            C21223317um.LJ("ttlive_anchor_connect_mgr", StringBuilderCache.release(sb), null);
            return;
        }
        LJIILLIIL("receiveReject", true);
    }

    public final void LIZJ(String str) {
        InterfaceC20923716nY interfaceC20923716nYLJI;
        C20991416yT c20991416yTLJJIFFI;
        HashMap<String, Object> mapLIZIZ;
        InterfaceC637280OsN interfaceC637280OsN;
        String string;
        C20991216yR c20991216yRLJLJLJ;
        if (C20864816e3.LIZ() && this.LJIIIZ) {
            C21223317um.LJ("ttlive_anchor_connect_mgr", "do checkRtcOnForHasAudience", null);
            C210137174y c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
            if (c210137174yNj != null && c210137174yNj.LJIILL()) {
                C21223317um.LJ("ttlive_anchor_connect_mgr", "set rtc client from multi link", null);
                InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
                if (interfaceC20862716diLIZLLL != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null) {
                    c20991216yRLJLJLJ.LLIIZ(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getData(), str);
                }
                C785470Uko value = this.LIZIZ.bl1().getValue();
                if (value != null) {
                    if (true ^ value.LIZ.isEmpty()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkRtcOnForHasAudience startForwardStreamsToRooms ");
                        sb.append(value);
                        C21223317um.LJ("ttlive_anchor_connect_mgr", StringBuilderCache.release(sb), null);
                        InterfaceC20923716nY interfaceC20923716nYLJI2 = LJI();
                        if (interfaceC20923716nYLJI2 != null) {
                            Map<Long, String> map = value.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("pushInAdvance_");
                            sb2.append(str);
                            String strRelease = StringBuilderCache.release(sb2);
                            InterfaceC20938316pu interfaceC20938316puLIZIZ = C20901916k2.LIZIZ();
                            if (interfaceC20938316puLIZIZ == null || (string = Long.valueOf(interfaceC20938316puLIZIZ.getChannelId()).toString()) == null) {
                                string = "";
                            }
                            interfaceC20923716nYLJI2.LLILLIZIL(map, strRelease, string);
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("not start forward in advance since room is empty ");
                        sb3.append(value);
                        C21223317um.LIZ("ttlive_anchor_connect_mgr", StringBuilderCache.release(sb3));
                    }
                }
                C20937816pp c20937816pp = this.LJIIIIZZ;
                InterfaceC20923716nY interfaceC20923716nY = c20937816pp.LIZ;
                if (interfaceC20923716nY != null && (c20991416yTLJJIFFI = interfaceC20923716nY.LJJIFFI()) != null && (mapLIZIZ = C20878516gG.LIZIZ(c20991416yTLJJIFFI.LIZLLL())) != null) {
                    for (Map.Entry<String, Object> entry : mapLIZIZ.entrySet()) {
                        String key = entry.getKey();
                        Object value2 = entry.getValue();
                        if ((value2 instanceof InterfaceC637280OsN) && (interfaceC637280OsN = (InterfaceC637280OsN) value2) != null) {
                            c20937816pp.LIZLLL.onUserJoined(key);
                            c20937816pp.LIZJ.cl1(key, new C20938516pw(interfaceC637280OsN, c20937816pp.LIZIZ(key)));
                        }
                    }
                }
                if (C20940816qJ.LIZ.LIZ() && (interfaceC20923716nYLJI = LJI()) != null) {
                    interfaceC20923716nYLJI.LJJIJ(this.LJIIJ);
                }
            }
        }
    }

    public final void LJFF(Map<Long, ? extends IPreRTCLinkUserInfo> map) {
        AbstractC20956016sl value;
        boolean z;
        C20991416yT c20991416yTLJJIFFI;
        C20991716yW c20991716yWLJIIIIZZ;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20938316pu interfaceC20938316puLLILIL;
        boolean z2;
        C20991416yT c20991416yTLJJIFFI2;
        C20991716yW c20991716yWLJIIIIZZ2;
        C20902216k5 c20902216k5A2;
        C20902216k5 c20902216k5A22;
        LiveData<AbstractC20956016sl> liveDataCg;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureRemoteRenderStatus ");
        sb.append(C20982016wx.LIZIZ());
        sb.append(" state=");
        InterfaceC20938316pu interfaceC20938316puLIZIZ = C20901916k2.LIZIZ();
        if (interfaceC20938316puLIZIZ != null && (liveDataCg = interfaceC20938316puLIZIZ.Cg()) != null) {
            value = liveDataCg.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(' ');
        sb.append(map.keySet());
        sb.append('}');
        C21223317um.LIZLLL("ttlive_anchor_connect_mgr", StringBuilderCache.release(sb));
        InterfaceC20923716nY interfaceC20923716nYLJI = LJI();
        if (interfaceC20923716nYLJI != null && interfaceC20923716nYLJI.isEngineOn()) {
            C20923916na c20923916naLJJJZ = C20901916k2.LJJJZ();
            if (c20923916naLJJJZ != null) {
                InterfaceC20923716nY interfaceC20923716nYLJI2 = LJI();
                IRoom room = this.LIZJ;
                Intrinsics.checkNotNullParameter(room, "room");
                InterfaceC20901816k1 interfaceC20901816k12 = c20923916naLJJJZ.d;
                if ((interfaceC20901816k12 != null && (c20902216k5A22 = interfaceC20901816k12.A2()) != null && c20902216k5A22.LIZJ()) || (interfaceC20901816k1 = c20923916naLJJJZ.d) == null || (interfaceC20938316puLLILIL = interfaceC20901816k1.LLILIL()) == null || !interfaceC20938316puLLILIL.R1()) {
                    StringBuilder sb2 = new StringBuilder();
                    for (Map.Entry<Long, ? extends IPreRTCLinkUserInfo> entry : map.entrySet()) {
                        long jLongValue = entry.getKey().longValue();
                        IPreRTCLinkUserInfo value2 = entry.getValue();
                        if (jLongValue != room.getId()) {
                            String linkmicIdStr = value2.getLinkmicIdStr();
                            InterfaceC20901816k1 interfaceC20901816k13 = c20923916naLJJJZ.d;
                            if (interfaceC20901816k13 != null && (c20902216k5A2 = interfaceC20901816k13.A2()) != null && c20902216k5A2.LIZJ() && C20940616qH.LIZLLL(value2)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (interfaceC20923716nYLJI2 != null && (c20991416yTLJJIFFI2 = interfaceC20923716nYLJI2.LJJIFFI()) != null && (c20991716yWLJIIIIZZ2 = c20991416yTLJJIFFI2.LJIIIIZZ(linkmicIdStr)) != null && Intrinsics.areEqual(c20991716yWLJIIIIZZ2.LJIIJ, Boolean.TRUE) && !z2) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(linkmicIdStr);
                                sb3.append(" rendered frame become disable");
                                sb2.append(StringBuilderCache.release(sb3));
                            }
                        }
                    }
                    if (sb2.length() > 0) {
                        JSONObject jSONObject = new JSONObject();
                        C20881316gi.LIZLLL(jSONObject, "errorInfo", sb2.toString());
                        Collection<? extends IPreRTCLinkUserInfo> collectionValues = map.values();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
                        Iterator<T> it = collectionValues.iterator();
                        while (it.hasNext()) {
                            arrayList.add(IPreRTCLinkUserInfoKt.simpleString((IPreRTCLinkUserInfo) it.next()));
                        }
                        C20881316gi.LIZLLL(jSONObject, "update_pre_rtc_info", arrayList.toString());
                        C20939316q4 c20939316q4LJIILL = c20923916naLJJJZ.LJIILL();
                        if (c20939316q4LJIILL != null) {
                            c20939316q4LJIILL.LJJJJJ("unexpected_render_status_update", jSONObject, true);
                        }
                    }
                }
            }
            for (Map.Entry<Long, ? extends IPreRTCLinkUserInfo> entry2 : map.entrySet()) {
                long jLongValue2 = entry2.getKey().longValue();
                IPreRTCLinkUserInfo value3 = entry2.getValue();
                if (jLongValue2 != this.LIZJ.getId()) {
                    String linkmicIdStr2 = value3.getLinkmicIdStr();
                    if (C20982016wx.LIZIZ() && C20940616qH.LIZLLL(value3)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    InterfaceC20923716nY interfaceC20923716nYLJI3 = LJI();
                    if (interfaceC20923716nYLJI3 != null && (c20991416yTLJJIFFI = interfaceC20923716nYLJI3.LJJIFFI()) != null && (c20991716yWLJIIIIZZ = c20991416yTLJJIFFI.LJIIIIZZ(linkmicIdStr2)) != null) {
                        if (C20936416pb.LIZ(linkmicIdStr2)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("skip main backup stream ");
                            sb4.append(linkmicIdStr2);
                            C21223317um.LJ("ttlive_anchor_connect_mgr", StringBuilderCache.release(sb4), null);
                        } else {
                            if (!Intrinsics.areEqual(c20991716yWLJIIIIZZ.LJIIJ, Boolean.valueOf(z))) {
                                InterfaceC20923716nY interfaceC20923716nYLJI4 = LJI();
                                if (interfaceC20923716nYLJI4 != null) {
                                    interfaceC20923716nYLJI4.LJJJJI(linkmicIdStr2, z);
                                }
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("rtc user render status same ");
                                sb5.append(c20991716yWLJIIIIZZ);
                                C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", StringBuilderCache.release(sb5), null);
                            }
                            if (c20991716yWLJIIIIZZ.LJIIIIZZ && z) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("rtc user in chorus mute, intercept un-mute ");
                                sb6.append(c20991716yWLJIIIIZZ);
                                C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", StringBuilderCache.release(sb6), null);
                            } else {
                                InterfaceC20923716nY interfaceC20923716nYLJI5 = LJI();
                                if (interfaceC20923716nYLJI5 != null) {
                                    interfaceC20923716nYLJI5.LLJJJ(linkmicIdStr2, !z, "ensureRemoteRenderStatus");
                                }
                            }
                            C20937516pm c20937516pm = this.LIZIZ;
                            c20937516pm.getClass();
                            C20937716po c20937716po = c20937516pm.e;
                            c20937716po.getClass();
                            if (!Intrinsics.areEqual(value3.getLinkmicIdStr(), c20937716po.LIZIZ())) {
                                AbstractC20938816pz abstractC20938816pz = c20937716po.LIZJ.get(value3.getLinkmicIdStr());
                                if (abstractC20938816pz != null) {
                                    if (!abstractC20938816pz.LIZIZ && z) {
                                        c20937716po.LIZJ(value3.getLinkmicIdStr());
                                    }
                                } else {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("refreshRenderStatus ");
                                    sb7.append(IPreRTCLinkUserInfoKt.simpleString(value3));
                                    sb7.append(" frame not ready");
                                    C21223317um.LIZLLL("ttlive_anchor_connect_frame", StringBuilderCache.release(sb7));
                                }
                                c20937716po.LIZLLL();
                            }
                        }
                    } else {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("rtc user ");
                        sb8.append(linkmicIdStr2);
                        sb8.append(" not joined when ensure render status");
                        C21223317um.LJ("ttlive_anchor_connect_mgr", StringBuilderCache.release(sb8), null);
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager$configInvocation$1] */
    public AnchorRtcConnectManager(InterfaceC20938716py interfaceC20938716py, C20937516pm rtcConnectModel) {
        C17G4 roomContext;
        IRoom room;
        Intrinsics.checkNotNullParameter(rtcConnectModel, "rtcConnectModel");
        this.LIZ = interfaceC20938716py;
        this.LIZIZ = rtcConnectModel;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        this.LIZJ = (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.k6()) == null) ? (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class)) : room;
        this.LIZLLL = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.LJ = roomContext;
        this.LJFF = new CompositeDisposable();
        this.LJIIIIZZ = new C20937816pp(LJI(), this, rtcConnectModel);
        this.LJIIJ = "";
        this.LJIIJJI = new InterfaceC20948916rc() { // from class: com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager$configInvocation$1
            @Override // X.InterfaceC20948916rc
            public final void LIZ(C20993716yq c20993716yq) {
                InterfaceC20944716qw interfaceC20944716qw;
                Object obj = c20993716yq.LIZ;
                Object obj2 = null;
                if (obj instanceof InterfaceC406280Fpf) {
                    if (!(obj instanceof InterfaceC20944716qw)) {
                        obj = null;
                    }
                    interfaceC20944716qw = (InterfaceC20944716qw) obj;
                } else {
                    Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20944716qw.class), c20993716yq.LIZIZ);
                    if (objLJ instanceof InterfaceC20944716qw) {
                        obj2 = objLJ;
                    }
                    interfaceC20944716qw = (InterfaceC20944716qw) obj2;
                }
                this.a.getClass();
                C20940616qH.LIZJ(AnchorRtcConnectManager.LJI(), interfaceC20944716qw, this.a.LIZJ, new AnchorRtcConnectManager$configInvocation$1$updateConfig$1(this.a));
                if (interfaceC20944716qw != null) {
                    interfaceC20944716qw.t6(new C0P6E());
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee A[PHI: r1
      0x00ee: PHI (r1v6 java.lang.Object) = (r1v5 java.lang.Object), (r1v3 java.lang.Object) binds: [B:45:0x00ea, B:16:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r14, java.lang.String r15) {
        /*
            r13 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startRtcInAdvance source="
            r1.append(r0)
            r1.append(r15)
            java.lang.String r0 = " initRtcInfo="
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r4 = "ttlive_anchor_connect_mgr"
            r3 = 0
            X.C21223317um.LJ(r4, r0, r3)
            boolean r0 = X.C20864816e3.LIZ()
            if (r0 == 0) goto L31
            X.16py r0 = r13.LIZ
            if (r0 == 0) goto L31
            X.16yk r0 = r0.getLiveStream()
            if (r0 == 0) goto L31
            r0.LJIILJJIL()
        L31:
            X.16nY r7 = LJI()
            java.lang.String r6 = ""
            if (r7 == 0) goto L5d
            X.16py r0 = r13.LIZ
            if (r0 == 0) goto L4c
            X.16yq r5 = new X.16yq
            r5.<init>(r0)
            java.lang.Object r1 = r5.LIZ
            boolean r0 = r1 instanceof X.InterfaceC406280Fpf
            if (r0 == 0) goto Ld0
            boolean r0 = r1 instanceof X.InterfaceC20938716py
            if (r0 != 0) goto Lee
        L4c:
            r8 = r3
        L4d:
            com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager$configInvocation$1 r9 = r13.LJIIJJI
            if (r14 != 0) goto Lce
            r10 = r6
        L52:
            r11 = 7
            X.16p6 r12 = new X.16p6
            r0 = 10
            r12.<init>(r3, r0)
            r7.LLJJIII(r8, r9, r10, r11, r12)
        L5d:
            X.16pm r0 = r13.LIZIZ
            X.04Zy r0 = r0.bl1()
            java.lang.Object r2 = r0.getValue()
            X.0Uko r2 = (X.C785470Uko) r2
            if (r2 == 0) goto La5
            java.util.Map<java.lang.Long, java.lang.String> r0 = r2.LIZ
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lba
            X.16pu r0 = X.C20901916k2.LIZIZ()
            if (r0 == 0) goto L89
            long r0 = r0.getChannelId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r4 = r0.toString()
            if (r4 != 0) goto L8a
        L89:
            r4 = r6
        L8a:
            X.16nY r3 = LJI()
            if (r3 == 0) goto La5
            java.util.Map<java.lang.Long, java.lang.String> r2 = r2.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pushInAdvance_"
            r1.append(r0)
            r1.append(r15)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.LLILLIZIL(r2, r0, r4)
        La5:
            X.16qJ r0 = X.C20940816qJ.LIZ
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Lb9
            X.16nY r0 = LJI()
            if (r0 == 0) goto Lb9
            if (r14 != 0) goto Lb6
            r14 = r6
        Lb6:
            r0.LJJIJ(r14)
        Lb9:
            return
        Lba:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "not start forward in advance since room is empty "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C21223317um.LIZ(r4, r0)
            goto La5
        Lce:
            r10 = r14
            goto L52
        Ld0:
            java.lang.Class<X.16fB> r0 = X.InterfaceC20871816fB.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.16fB r0 = (X.InterfaceC20871816fB) r0
            X.0P6F r2 = r0.getFactory()
            java.lang.Class<X.16py> r0 = X.InterfaceC20938716py.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r0 = r5.LIZIZ
            java.lang.Object r1 = r2.LJ(r1, r0)
            boolean r0 = r1 instanceof X.InterfaceC20938716py
            if (r0 != 0) goto Lee
            goto L4c
        Lee:
            if (r1 == 0) goto L4c
            X.16yq r8 = new X.16yq
            r8.<init>(r1)
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager.LIZLLL(java.lang.String, java.lang.String):void");
    }

    public final void LJIILJJIL(C20987116xm params, ILinkReplyResult replyResult) {
        C20991416yT c20991416yTLJJIFFI;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        if (params.LJIIIZ.LJFF || C20982016wx.LIZIZ()) {
            return;
        }
        boolean z = true;
        if (params.LJ == 1) {
            LIZJ("onReplySuccess");
            if (params.LIZ == 1 && replyResult.getSwitchToScene() == 7) {
                InterfaceC20923716nY interfaceC20923716nYLJI = LJI();
                if (interfaceC20923716nYLJI != null && interfaceC20923716nYLJI.isEngineOn()) {
                    this.LJIIIIZZ.LIZ();
                }
                C20937516pm c20937516pm = this.LIZIZ;
                InterfaceC20923716nY interfaceC20923716nYLJI2 = LJI();
                if (interfaceC20923716nYLJI2 != null) {
                    c20991416yTLJJIFFI = interfaceC20923716nYLJI2.LJJIFFI();
                } else {
                    c20991416yTLJJIFFI = null;
                }
                c20937516pm.getClass();
                IPreRtcInfo preRtcInfo = replyResult.getPreRtcInfo();
                if (preRtcInfo == null || !preRtcInfo.getRtcJoinChannel()) {
                    z = false;
                }
                c20937516pm.o = z;
                c20937516pm.d.LJFF = replyResult.getMultiRtcInfo();
                c20937516pm.d.LJI = replyResult.getMultiLiveCoreInfo();
                c20937516pm.el1(replyResult.getPreRtcInfo(), C267520ATr.LIZJ(replyResult), "replySuccess");
                if (c20991416yTLJJIFFI != null) {
                    c20937516pm.e.LJ(c20991416yTLJJIFFI, replyResult.getPreRtcInfo());
                    return;
                }
                return;
            }
            return;
        }
        LJIILLIIL("reject", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C20986916xk r8, com.bytedance.android.livesdk.link.model.ILinkInviteResult r9) {
        /*
            r7 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "_inviteResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Class<com.bytedance.android.livesdk.link.model.ILinkInviteResult> r0 = com.bytedance.android.livesdk.link.model.ILinkInviteResult.class
            X.17yn r3 = r9.castTo(r0)
            com.bytedance.android.livesdk.link.model.ILinkInviteResult r3 = (com.bytedance.android.livesdk.link.model.ILinkInviteResult) r3
            boolean r0 = r8.LIZ()
            if (r0 == 0) goto L19
            return
        L19:
            boolean r0 = X.C20982016wx.LIZIZ()
            r5 = 4
            r6 = 1
            r2 = 0
            if (r0 == 0) goto L72
            boolean r0 = X.C20982016wx.LIZLLL()
            if (r0 == 0) goto L5c
            X.16na r4 = X.C20901916k2.LJJJZ()
            if (r4 == 0) goto L5c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "unexpected invite when in double pk "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ttlive_anchor_link"
            X.C21223317um.LIZJ(r5, r0, r1, r2)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "invite_params"
            java.lang.String r0 = r8.toString()
            X.C20881316gi.LIZLLL(r2, r1, r0)
            X.16q4 r1 = r4.LJIILL()
            if (r1 == 0) goto L5c
            java.lang.String r0 = "unexpected_invite_resp_in_double_pk"
            r1.LJJJJJ(r0, r2, r6)
        L5c:
            boolean r0 = X.C20982016wx.LIZJ()
            if (r0 == 0) goto L71
            X.16pm r4 = r7.LIZIZ
            com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo r2 = r3.getPreRtcInfo()
            com.bytedance.android.livesdk.link.model.IMultiChannelInfo r1 = r3.getMultiChannelInfo()
            java.lang.String r0 = "linkInviteSuccess"
            r4.el1(r2, r1, r0)
        L71:
            return
        L72:
            X.16pm r4 = r7.LIZIZ
            r4.getClass()
            java.lang.String r0 = "inviteResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo r0 = r3.getPreRtcInfo()
            if (r0 == 0) goto Lf1
            boolean r0 = r0.getRtcJoinChannel()
            if (r0 != r6) goto Lf1
        L88:
            r4.o = r6
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r1 = r3.getMultiRtcInfo()
            X.16pk r0 = r4.d
            r0.LJFF = r1
            com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo r1 = r3.getMultiLiveCoreInfo()
            X.16pk r0 = r4.d
            r0.LJI = r1
            java.util.Map<java.lang.String, java.lang.Boolean> r6 = r4.n
            X.0ohL r0 = r4.b
            if (r0 == 0) goto Lee
            X.17G4 r0 = r0.getRoomContext()
            com.bytedance.android.livesdkapi.depend.model.live.IRoomBase r1 = r0.sF0()
            boolean r0 = r1 instanceof com.bytedance.android.livesdkapi.depend.model.live.IRoom
            if (r0 == 0) goto Lee
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r1
            if (r1 == 0) goto Lee
            long r0 = r1.getId()
        Lb4:
            java.lang.String r1 = X.C20940516qG.LIZ(r3, r0)
            boolean r0 = r3.getInviteeWithAudience()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6.put(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onInviteSuccess anchorWithAudienceMap "
            r1.append(r0)
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = r4.n
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ttlive_anchor_connect_model"
            X.C21223317um.LIZJ(r5, r0, r1, r2)
            com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo r1 = r3.getPreRtcInfo()
            com.bytedance.android.livesdk.link.model.IMultiChannelInfo r0 = r3.getMultiChannelInfo()
            java.lang.String r2 = "inviteSuccess"
            r4.el1(r1, r0, r2)
            X.16pm r0 = r7.LIZIZ
            boolean r0 = r0.o
            if (r0 != 0) goto Lf3
            return
        Lee:
            r0 = 0
            goto Lb4
        Lf1:
            r6 = 0
            goto L88
        Lf3:
            com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge r1 = r3.getMultiRtcInfo()
            java.lang.String r0 = r3.getRtcExtInfo()
            java.lang.String r1 = X.C20940616qH.LIZIZ(r1, r0)
            int r0 = r3.getBizType()
            r7.LJIILL(r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager.LJIIIZ(X.16xk, com.bytedance.android.livesdk.link.model.ILinkInviteResult):void");
    }

    public final void LJIILLIIL(String source, boolean z) {
        Boolean boolValueOf;
        InterfaceC20923716nY interfaceC20923716nYLJI;
        UnexpectedFrameMonitor unexpectedFrameMonitor;
        InterfaceC20923716nY interfaceC20923716nYLJI2;
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC20923716nY interfaceC20923716nYLJI3 = LJI();
        if (interfaceC20923716nYLJI3 != null) {
            boolValueOf = Boolean.valueOf(interfaceC20923716nYLJI3.isEngineOn());
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopRtc ");
        sb.append(source);
        sb.append(" rtcEngineOn=");
        sb.append(boolValueOf);
        C21223317um.LJ("ttlive_anchor_connect_mgr", StringBuilderCache.release(sb), null);
        C20937816pp c20937816pp = this.LJIIIIZZ;
        InterfaceC20923716nY interfaceC20923716nY = c20937816pp.LIZ;
        if (interfaceC20923716nY != null) {
            interfaceC20923716nY.LJLILLLLZI(c20937816pp.LIZLLL);
        }
        if (C20864816e3.LIZ()) {
            InterfaceC20923716nY interfaceC20923716nYLJI4 = LJI();
            if (interfaceC20923716nYLJI4 != null && interfaceC20923716nYLJI4.isEngineOn()) {
                C210137174y c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
                if (c210137174yNj != null && c210137174yNj.LJIILLIIL() > 0) {
                    InterfaceC20923716nY interfaceC20923716nYLJI5 = LJI();
                    if (interfaceC20923716nYLJI5 != null) {
                        interfaceC20923716nYLJI5.LLILZ();
                    }
                    if (C21000516zw.LIZ.LIZ() && (interfaceC20923716nYLJI2 = LJI()) != null) {
                        interfaceC20923716nYLJI2.LJLLLLLL(false, null, null);
                    }
                } else {
                    InterfaceC20923716nY interfaceC20923716nYLJI6 = LJI();
                    if (interfaceC20923716nYLJI6 != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("connect_");
                        sb2.append(source);
                        interfaceC20923716nYLJI6.LJZL(StringBuilderCache.release(sb2), false);
                    }
                }
            }
        } else {
            InterfaceC20923716nY interfaceC20923716nYLJI7 = LJI();
            if (interfaceC20923716nYLJI7 != null && interfaceC20923716nYLJI7.isEngineOn() && (interfaceC20923716nYLJI = LJI()) != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("connect_");
                sb3.append(source);
                interfaceC20923716nYLJI.LJZL(StringBuilderCache.release(sb3), false);
            }
        }
        C20937516pm c20937516pm = this.LIZIZ;
        C20937316pk c20937316pk = c20937516pm.d;
        c20937316pk.LIZIZ(null);
        c20937316pk.LJ = null;
        c20937316pk.LJFF = null;
        c20937316pk.LJI = null;
        C20937516pm c20937516pm2 = c20937316pk.LIZJ;
        if (c20937516pm2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcConnectModel");
            c20937516pm2 = null;
        }
        c20937516pm2.bl1().setValue(null);
        c20937516pm.e.LIZJ.clear();
        c20937516pm.o = false;
        ((LinkedHashMap) c20937516pm.n).clear();
        C20876516fw c20876516fwLJJIIJ = C20901916k2.LJJIIJ();
        if (c20876516fwLJJIIJ != null && (unexpectedFrameMonitor = c20876516fwLJJIIJ.n) != null) {
            unexpectedFrameMonitor.f6087m = null;
        }
        this.LJIIIZ = false;
        if (z) {
            if (this.LJI) {
                C20923916na c20923916naLJJJZ = C20901916k2.LJJJZ();
                if (c20923916naLJJJZ != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("reopen video talk by multi anchor ");
                    sb4.append(source);
                    C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb4), null);
                    JSONObject jSONObject = new JSONObject();
                    C20881316gi.LIZLLL(jSONObject, "source", source);
                    C20939316q4 c20939316q4LJIILL = c20923916naLJJJZ.LJIILL();
                    if (c20939316q4LJIILL != null) {
                        c20939316q4LJIILL.LJJJJJ("reopen_video_talk_by_multi_anchor", jSONObject, true);
                    }
                }
                ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).multiAnchorLoadVideoTalk();
                this.LJI = false;
            }
            if (this.LJII) {
                C210138174z radioLinkService = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getRadioLinkService();
                if (radioLinkService != null) {
                    radioLinkService.LJIIJ();
                }
                this.LJII = false;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.16q0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.16pr] */
    public final void LJIILL(final int i, final String str, final String str2) {
        boolean z;
        C210137174y c210137174yNj;
        InterfaceC20923716nY interfaceC20923716nYLJI = LJI();
        if (interfaceC20923716nYLJI != null && interfaceC20923716nYLJI.isEngineOn()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startRtcInAdvance but rtc already on ");
            sb.append(str2);
            C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", StringBuilderCache.release(sb), null);
            return;
        }
        this.LJIIJ = str;
        this.LJIIIIZZ.LIZ();
        C210137174y c210137174yNj2 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
        if (c210137174yNj2 != null && c210137174yNj2.LJIILL()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startRtcInAdvance but video talk rtc engine on source=");
            sb2.append(str2);
            C21223317um.LJ("ttlive_anchor_connect_mgr", StringBuilderCache.release(sb2), null);
            if (C20864816e3.LIZ() && ((i == BizType.PK.ordinal() || i == BizType.OpenGame.ordinal()) && (c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj()) != null && c210137174yNj.LJIILLIIL() > 0)) {
                C21223317um.LJ("ttlive_anchor_connect_mgr", "skip stop video talk rtc", null);
                this.LJIIIZ = true;
                return;
            }
            C21223317um.LJ("ttlive_anchor_connect_mgr", "stop video talk rtc", null);
            final ?? r3 = new Function0() { // from class: X.16pr
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    AnchorRtcConnectManager anchorRtcConnectManager = this.a;
                    String str3 = str;
                    String str4 = str2;
                    int i2 = i;
                    anchorRtcConnectManager.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("stop video talk rtc success ");
                    sb3.append(i2);
                    C21223317um.LJ("ttlive_anchor_connect_mgr", StringBuilderCache.release(sb3), null);
                    anchorRtcConnectManager.LJI = true;
                    if (i2 != BizType.PK.ordinal() && i2 != BizType.OpenGame.ordinal()) {
                        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).multiAnchorUnloadVideoTalk();
                    } else {
                        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).pkInviteUnloadWidget();
                    }
                    anchorRtcConnectManager.LIZLLL(str3, str4);
                    return Unit.INSTANCE;
                }
            };
            final AObjectS133S0000000_42 aObjectS133S0000000_42 = new AObjectS133S0000000_42(12);
            C210137174y c210137174yNj3 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
            if (c210137174yNj3 == null) {
                return;
            }
            c210137174yNj3.LJIIZILJ(new AnonymousClass1753() { // from class: X.15Cc
                @Override // X.AnonymousClass1753
                public final void onSuccess() {
                    r3.invoke();
                }

                @Override // X.AnonymousClass1753
                public final void onFailed(int i2) {
                    aObjectS133S0000000_42.invoke(Integer.valueOf(i2));
                }
            });
            return;
        }
        C210138174z radioLinkService = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getRadioLinkService();
        if (radioLinkService != null && radioLinkService.LJIIJJI()) {
            final ?? r32 = new Function0() { // from class: X.16q0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    AnchorRtcConnectManager anchorRtcConnectManager = this.a;
                    String str3 = str;
                    String str4 = str2;
                    anchorRtcConnectManager.LJII = true;
                    anchorRtcConnectManager.LIZLLL(str3, str4);
                    return Unit.INSTANCE;
                }
            };
            final AObjectS133S0000000_42 aObjectS133S0000000_422 = new AObjectS133S0000000_42(13);
            C210138174z radioLinkService2 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getRadioLinkService();
            if (radioLinkService2 == null) {
                return;
            }
            radioLinkService2.LJIILIIL(new AnonymousClass1753() { // from class: X.15Cb
                @Override // X.AnonymousClass1753
                public final void onSuccess() {
                    r32.invoke();
                }

                @Override // X.AnonymousClass1753
                public final void onFailed(int i2) {
                    aObjectS133S0000000_422.invoke(Integer.valueOf(i2));
                }
            });
            return;
        }
        LIZLLL(str, str2);
    }
}
