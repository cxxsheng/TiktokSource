package com.bytedance.android.live.revlink.link.biz.service;

import X.C07VH;
import X.C0UVF;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1419670mwE;
import X.C1479660oUz;
import X.C1627510sLS;
import X.C183P;
import X.C20864816e3;
import X.C20885516hO;
import X.C20889216hz;
import X.C20889316i0;
import X.C20891616iN;
import X.C20893116ic;
import X.C20893216id;
import X.C20893516ig;
import X.C20894116im;
import X.C20898016jP;
import X.C20899516je;
import X.C20900016jj;
import X.C20900316jm;
import X.C20903316kG;
import X.C20908716l8;
import X.C20908916lA;
import X.C20912916lo;
import X.C20913116lq;
import X.C20913216lr;
import X.C20913516lu;
import X.C20914216m1;
import X.C20921316nA;
import X.C20922316nK;
import X.C20926316ny;
import X.C20934716pK;
import X.C20934816pL;
import X.C20935416pR;
import X.C20935616pT;
import X.C20936016pX;
import X.C20936116pY;
import X.C20951716s4;
import X.C20971216vD;
import X.C20971516vG;
import X.C20974716vm;
import X.C20977616wF;
import X.C20991716yW;
import X.C21000716zy;
import X.C21198317qk;
import X.C21223317um;
import X.C297800Bf5;
import X.C951570alE;
import X.InterfaceC1487320ohL;
import X.InterfaceC1628390sMs;
import X.InterfaceC1641590siA;
import X.InterfaceC1702506eq;
import X.InterfaceC20523115Cg;
import X.InterfaceC20867216eR;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20900416jn;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20902416k7;
import X.InterfaceC20906416kl;
import X.InterfaceC20913616lv;
import X.InterfaceC20919716mu;
import X.InterfaceC20923716nY;
import X.InterfaceC20932116ou;
import X.InterfaceC20935316pQ;
import X.InterfaceC20951616s3;
import Y.AObjectS104S1100000_43;
import Y.AObjectS23S2100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS33S1300000_43;
import Y.AObjectS44S0110000_43;
import Y.AObjectS46S0000000_43;
import android.graphics.RectF;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.model.ChorusInfo;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.link.biz.component.AutoStartPKComponent;
import com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiBizLifeControlComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiForegroundComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiInteractIconComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiLastResultComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiNativeComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiOtherComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiPKLauncherComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiRTCBizComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiRoomStateDispatchAnchorComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiSwitchToPkImpl;
import com.bytedance.android.live.revlink.link.biz.component.MultiSwitchToPkImplV2;
import com.bytedance.android.live.revlink.link.biz.component.MultiWindowBizComponent;
import com.bytedance.android.live.revlink.link.biz.component.RoomStateDispatchAnchorComponent;
import com.bytedance.android.live.revlink.link.biz.component.SwitchSceneCompactComponent;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleAudienceLinkComponent;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.AlertBizType;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCAdvanceManagerService;
import com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ICloseChorusContent;
import com.bytedance.android.livesdk.link.model.ILinkerKickOutContent;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.IOpenChorusContent;
import com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ICloseChorusContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IOpenChorusContentBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.user.RevLiveFollowScene;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class RevLinkBizAnchorMultiService extends C1627510sLS implements C07VH, InterfaceC20902416k7, InterfaceC20935316pQ, InterfaceC20932116ou, InterfaceC20900416jn {
    public final C20974716vm b;
    public final InterfaceC1487320ohL c;
    public final RevLinkDomainAnchorService d;
    public final InterfaceC20923716nY e;
    public final InterfaceC20896516jA f;
    public final InterfaceC1641590siA g;
    public final InterfaceC1628390sMs h;
    public final InterfaceC20897816jN i;
    public final InterfaceC20919716mu j;
    public final C20899516je k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public final C20951716s4 f6142m;
    public final C20893116ic n;
    public final C20908716l8 o;
    public final MultiBizLifeControlComponent p;
    public final InterfaceC20913616lv q;
    public final MultiRTCBizComponent r;
    public final C20898016jP s;

    /* renamed from: t, reason: collision with root package name */
    public final MultiWindowBizComponent f6143t;
    public final C20894116im u;
    public final C20913216lr v;
    public final C20912916lo w;
    public final C20891616iN x;
    public final List<InterfaceC20523115Cg> y;

    @Override // X.InterfaceC20932116ou
    public final void Ac(String uid, String openId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(openId, "openId");
    }

    @Override // X.InterfaceC20932116ou
    public final void HS0() {
    }

    @Override // X.InterfaceC20932116ou
    public final void mG() {
    }

    @Override // X.InterfaceC20902416k7
    public final C20951716s4 R5() {
        return this.f6142m;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.b;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.b;
    }

    @Override // X.InterfaceC20932116ou
    public final void LJJLIIIJILLIZJL() {
        this.p.LJI();
    }

    @Override // X.InterfaceC20935316pQ
    public final NextLiveData<Long> TW() {
        return this.s.b.LJI;
    }

    @Override // X.InterfaceC20902416k7
    public final C0UVF UK0() {
        return this.p.f6135m;
    }

    @Override // X.InterfaceC20900416jn, X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.b;
    }

    @Override // X.InterfaceC20902416k7
    public final void LLJJIJI() {
        C20899516je c20899516je = this.k;
        PkMultiDataContext pkMultiDataContext = this.u.h;
        c20899516je.LIZ(pkMultiDataContext.i, pkMultiDataContext, false);
    }

    @Override // X.InterfaceC20932116ou
    public final LiveData<Boolean> Te0() {
        NextLiveData<Boolean> nextLiveData;
        C20926316ny c20926316nyLIZJ = this.d.LIZJ(C20900316jm.LJIJ(this), null);
        if (c20926316nyLIZJ != null && (nextLiveData = c20926316nyLIZJ.LJI.LJI) != null) {
            return nextLiveData;
        }
        return new NextLiveData();
    }

    @Override // X.InterfaceC20902416k7
    public final int aj() {
        List<C20926316ny> value = this.d.o.getValue();
        if (value != null) {
            return value.size();
        }
        return 0;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.y().Kw0().setValue(Unit.INSTANCE);
        Iterator it = CollectionsKt___CollectionsKt.reversed(this.y).iterator();
        while (it.hasNext()) {
            ((InterfaceC20523115Cg) it.next()).detach();
        }
        this.l.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        C20893116ic c20893116ic = this.n;
        c20893116ic.getClass();
        C20893216id c20893216id = c20893116ic.d;
        C951570alE c951570alE = c20893216id.d;
        KProperty<?>[] kPropertyArr = C20893216id.z;
        ((InterfaceC1702506eq) c951570alE.LIZ(c20893216id, kPropertyArr[0])).LIZLLL(this);
        C20893116ic c20893116ic2 = this.n;
        c20893116ic2.getClass();
        C20893216id c20893216id2 = c20893116ic2.d;
        ((InterfaceC1702506eq) c20893216id2.e.LIZ(c20893216id2, kPropertyArr[1])).LIZLLL(this);
        this.b.LJIIIIZZ(new AnonymousClass1(this));
        if (C20864816e3.LIZ()) {
            Pair pairLIZ = C183P.LIZ(new AObjectS46S0000000_43(335));
            C297800Bf5 c297800Bf5 = (C297800Bf5) pairLIZ.getFirst();
            Disposable disposable = (Disposable) pairLIZ.getSecond();
            c297800Bf5.Zk1().LIZLLL(this);
            this.b.LLLLIIIILLL("IPkService", c297800Bf5);
            DisposableKt.bind(disposable, this.l);
        }
        Iterator<T> it = this.y.iterator();
        while (it.hasNext()) {
            ((InterfaceC20523115Cg) it.next()).LIZIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e7 A[PHI: r1
      0x00e7: PHI (r1v7 java.lang.Object) = (r1v6 java.lang.Object), (r1v4 java.lang.Object) binds: [B:42:0x00e4, B:24:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.bytedance.android.livesdk.link.model.IMultiChannelInfo] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.16yq] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1() {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.service.RevLinkBizAnchorMultiService.Zk1():void");
    }

    @Override // X.InterfaceC20932116ou
    public void onLynxMicInteractionEvent(int i) {
        this.f6143t.onLynxMicInteractionEvent(i);
    }

    @Override // X.InterfaceC20902416k7
    public final void p(C20914216m1 c20914216m1) {
        this.q.p(c20914216m1);
    }

    /* renamed from: com.bytedance.android.live.revlink.link.biz.service.RevLinkBizAnchorMultiService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, RevLinkBizAnchorMultiService.class, "setDoubleMute", "setDoubleMute(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            RevLinkBizAnchorMultiService revLinkBizAnchorMultiService = (RevLinkBizAnchorMultiService) this.receiver;
            C20974716vm c20974716vm = revLinkBizAnchorMultiService.b;
            AObjectS44S0110000_43 aObjectS44S0110000_43 = new AObjectS44S0110000_43(revLinkBizAnchorMultiService, z, 7);
            Intrinsics.checkNotNullParameter(c20974716vm, "<this>");
            aObjectS44S0110000_43.invoke(new C20913516lu(c20974716vm));
        }
    }

    @Override // X.InterfaceC20932116ou
    public final void LLL(String req) {
        Intrinsics.checkNotNullParameter(req, "req");
        this.p.LJFF(false, false, req, null);
    }

    @Override // X.InterfaceC20932116ou
    public final void Wy(boolean z) {
        String str;
        if (z) {
            str = "close_icon_room";
        } else {
            str = "close_icon_disconnect";
        }
        C20891616iN c20891616iN = this.x;
        if (c20891616iN == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doublePKContextHolder");
            c20891616iN = null;
        }
        PkDoubleDataContext pkDoubleDataContextEl1 = c20891616iN.g.el1();
        pkDoubleDataContextEl1.x = true;
        pkDoubleDataContextEl1.z = z;
        if (C20864816e3.LIZ()) {
            pkDoubleDataContextEl1.E = "active";
        }
        this.p.LJFF(false, z, str, null);
    }

    @Override // X.InterfaceC20932116ou
    public final void finishInteract(String str) {
        C20912916lo c20912916lo = this.w;
        if (c20912916lo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doubleCompactComponent");
            c20912916lo = null;
        }
        if (c20912916lo.b.getRoomContext().sF0().isLiveTypeAudio() && !C21000716zy.LIZ.LIZJ()) {
            c20912916lo.a.mj0().LJIIL(new AObjectS332S0100000_43(c20912916lo, 269));
            return;
        }
        InterfaceC20906416kl interfaceC20906416klLJJJ = C20900316jm.LJJJ(c20912916lo);
        if (interfaceC20906416klLJJJ == null) {
            return;
        }
        interfaceC20906416klLJJJ.mf(0, -1);
    }

    @Override // X.InterfaceC20932116ou
    public final C1479660oUz rB(boolean z) {
        List<C20971516vG> list;
        C20912916lo c20912916lo = this.w;
        if (c20912916lo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doubleCompactComponent");
            c20912916lo = null;
        }
        C20977616wF value = c20912916lo.a.W1().getValue();
        if (value != null && (list = value.LIZ) != null && list.size() >= 2 && value.LIZJ.height() > 0.0f) {
            RectF rectF = value.LIZIZ;
            c20912916lo.i = new C1479660oUz((int) rectF.top, ((int) rectF.width()) / 2, (int) value.LIZIZ.height());
        }
        return c20912916lo.i;
    }

    @Override // X.InterfaceC20935316pQ
    public final void eA0(C20935616pT data) {
        int size;
        Intrinsics.checkNotNullParameter(data, "data");
        MultiWindowBizComponent multiWindowBizComponent = this.f6143t;
        multiWindowBizComponent.getClass();
        Object obj = null;
        if (data instanceof C20934816pL) {
            Iterator<T> it = multiWindowBizComponent.g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C20908916lA) next).b, ((C20934816pL) data).LIZ())) {
                    obj = next;
                    break;
                }
            }
            C20908916lA c20908916lA = (C20908916lA) obj;
            if (c20908916lA != null) {
                c20908916lA.LJFF();
                return;
            }
            return;
        }
        if (data instanceof C20935416pR) {
            multiWindowBizComponent.a.getCommonService().LJI().LIZIZ();
            return;
        }
        if (!(data instanceof C20934716pK)) {
            return;
        }
        C20926316ny c20926316nyLIZJ = multiWindowBizComponent.d.LIZJ(((C20934716pK) data).LIZ(), null);
        if (c20926316nyLIZJ == null) {
            return;
        }
        InterfaceC20901616jz interfaceC20901616jz = multiWindowBizComponent.a;
        Intrinsics.checkNotNull(interfaceC20901616jz, "null cannot be cast to non-null type com.bytedance.android.live.revlink.link.infra.lifecontrol.context.AnchorContext");
        InterfaceC20900716jq interfaceC20900716jq = (InterfaceC20900716jq) interfaceC20901616jz;
        List<C20926316ny> value = multiWindowBizComponent.d.o.getValue();
        if (value != null) {
            size = value.size();
        } else {
            size = 0;
        }
        new C20913116lq(c20926316nyLIZJ, interfaceC20900716jq, size).LIZ();
    }

    @Override // X.InterfaceC20902416k7
    public final void fD(IMultiChannelInfo multiChannelInfo) {
        Set<Long> setKeySet;
        Map<Long, String> channelMap;
        Intrinsics.checkNotNullParameter(multiChannelInfo, "multiChannelInfo");
        MultiRTCBizComponent multiRTCBizComponent = this.r;
        multiRTCBizComponent.getClass();
        if (multiChannelInfo.getUseMultiChannel() && (channelMap = multiChannelInfo.getChannelMap()) != null && (!channelMap.isEmpty())) {
            if (!multiRTCBizComponent.o) {
                multiRTCBizComponent.h.bl1(multiChannelInfo, true);
                Map<Long, String> channelMap2 = multiChannelInfo.getChannelMap();
                if (channelMap2 != null) {
                    multiRTCBizComponent.c.LJJJ(channelMap2, "receiveSwitchChannelReply", String.valueOf(multiRTCBizComponent.a.getChannelID()));
                }
                UnexpectedFrameMonitor unexpectedFrameMonitorLJIIZILJ = multiRTCBizComponent.LJIIZILJ();
                if (unexpectedFrameMonitorLJIIZILJ != null) {
                    unexpectedFrameMonitorLJIIZILJ.LJIIZILJ("receiveSwitchChannelReply");
                }
            }
            multiRTCBizComponent.p.LIZIZ("receiveSwitchChannelReply");
        }
        Map<Long, String> channelMap3 = multiChannelInfo.getChannelMap();
        if (channelMap3 != null && (setKeySet = channelMap3.keySet()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                if (((Number) obj).longValue() != multiRTCBizComponent.a.getRoomID()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() > 1) {
                multiRTCBizComponent.h.FY0().setValue("manual_nlink");
            }
        }
    }

    @Override // X.InterfaceC20902416k7, X.InterfaceC20932116ou
    public final void receiveChorusMessage(IChorusMessageBridge message) {
        String leadSingerIdString;
        IOpenChorusContent iOpenChorusContent;
        String subSingerToast;
        String idString;
        boolean z;
        String leadSingerIdString2;
        String idString2;
        boolean z2;
        IChorusInfo chorusInfo;
        IChorusInfo chorusInfo2;
        ICloseChorusContent iCloseChorusContent;
        IChorusInfo chorusInfo3;
        long finishTime;
        String idString3;
        boolean z3;
        Intrinsics.checkNotNullParameter(message, "message");
        C20908716l8 c20908716l8 = this.o;
        c20908716l8.getClass();
        int msgType = message.getMsgType();
        boolean z4 = false;
        if (msgType != 1) {
            if (msgType == 2) {
                c20908716l8.b.LJ(false, false);
                c20908716l8.c.LJJJJJL();
                Iterator it = ((CopyOnWriteArrayList) C20900316jm.LJJIIZ(c20908716l8).LJ).iterator();
                while (it.hasNext()) {
                    IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) it.next();
                    IBaseUser user = iAnchorLinkUser.getUser();
                    if (user != null) {
                        idString3 = user.getIdString();
                    } else {
                        idString3 = null;
                    }
                    if (!Intrinsics.areEqual(idString3, c20908716l8.a.LLZLL())) {
                        C20991716yW c20991716yWLJIIIIZZ = c20908716l8.c.LJJIFFI().LJIIIIZZ(iAnchorLinkUser.getInteractId());
                        if (c20991716yWLJIIIIZZ != null && c20991716yWLJIIIIZZ.LJIIIZ) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        InterfaceC20951616s3 interfaceC20951616s3 = c20908716l8.b;
                        IBaseUser user2 = iAnchorLinkUser.getUser();
                        Intrinsics.checkNotNull(user2);
                        interfaceC20951616s3.LJIIL(user2.getIdString(), false, true, z3, false);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("receiveCloseChorusMsg, beforeMuteRemoteState: ");
                        sb.append(z3);
                        C21223317um.LJ("ttlive_pk_link_chorus", StringBuilderCache.release(sb), null);
                    }
                }
                ICloseChorusContentBridge closeChorusContent = message.getCloseChorusContent();
                if (closeChorusContent != null && (iCloseChorusContent = (ICloseChorusContent) closeChorusContent.castTo(ICloseChorusContent.class)) != null) {
                    if (Intrinsics.areEqual(iCloseChorusContent.getCloserId(), c20908716l8.a.LLZLL()) && iCloseChorusContent.getCloseReason() != 9) {
                        C21198317qk.LIZ(R.string.__res_0x7f11aa5c, 0);
                        z4 = true;
                    } else if (iCloseChorusContent.getToast().length() > 0) {
                        C21198317qk.LIZIZ(iCloseChorusContent.getToast(), 0);
                    }
                    IChorusInfo chorusInfo4 = iCloseChorusContent.getChorusInfo();
                    long startTime = 0;
                    if (chorusInfo4 != null && chorusInfo4.getFinishTime() > 0 && (chorusInfo3 = iCloseChorusContent.getChorusInfo()) != null && chorusInfo3.getStartTime() > 0) {
                        IChorusInfo chorusInfo5 = iCloseChorusContent.getChorusInfo();
                        if (chorusInfo5 != null) {
                            finishTime = chorusInfo5.getFinishTime();
                        } else {
                            finishTime = 0;
                        }
                        IChorusInfo chorusInfo6 = iCloseChorusContent.getChorusInfo();
                        if (chorusInfo6 != null) {
                            startTime = chorusInfo6.getStartTime();
                        }
                        startTime = finishTime - startTime;
                    }
                    c20908716l8.LJFF(iCloseChorusContent.getCloseReason(), startTime, z4);
                    return;
                }
                return;
            }
            return;
        }
        IOpenChorusContentBridge openChorusContent = message.getOpenChorusContent();
        if (openChorusContent != null && (chorusInfo2 = openChorusContent.getChorusInfo()) != null) {
            leadSingerIdString = ((ChorusInfo) chorusInfo2).getLeadSingerIdString();
        } else {
            leadSingerIdString = null;
        }
        if (leadSingerIdString != null) {
            IOpenChorusContentBridge openChorusContent2 = message.getOpenChorusContent();
            if (openChorusContent2 != null && (chorusInfo = openChorusContent2.getChorusInfo()) != null) {
                leadSingerIdString2 = ((ChorusInfo) chorusInfo).getLeadSingerIdString();
            } else {
                leadSingerIdString2 = null;
            }
            if (Intrinsics.areEqual(leadSingerIdString2, c20908716l8.a.LLZLL())) {
                c20908716l8.b.LJ(true, true);
                c20908716l8.c.LLJLL(true);
                Iterator it2 = ((CopyOnWriteArrayList) C20900316jm.LJJIIZ(c20908716l8).LJ).iterator();
                while (it2.hasNext()) {
                    IAnchorLinkUser iAnchorLinkUser2 = (IAnchorLinkUser) it2.next();
                    IBaseUser user3 = iAnchorLinkUser2.getUser();
                    if (user3 != null) {
                        idString2 = user3.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (!Intrinsics.areEqual(idString2, c20908716l8.a.LLZLL())) {
                        C20991716yW c20991716yWLJIIIIZZ2 = c20908716l8.c.LJJIFFI().LJIIIIZZ(iAnchorLinkUser2.getInteractId());
                        if (c20991716yWLJIIIIZZ2 != null && c20991716yWLJIIIIZZ2.LJFF) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        InterfaceC20923716nY interfaceC20923716nY = c20908716l8.c;
                        String interactId = iAnchorLinkUser2.getInteractId();
                        if (interactId == null) {
                            interactId = "";
                        }
                        interfaceC20923716nY.LLJZIJLIL(interactId, z2);
                        InterfaceC20951616s3 interfaceC20951616s32 = c20908716l8.b;
                        IBaseUser user4 = iAnchorLinkUser2.getUser();
                        Intrinsics.checkNotNull(user4);
                        interfaceC20951616s32.LJIIL(user4.getIdString(), true, true, z2, true);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("receiveOpenChorusMsg, isLeader, beforeMuteRemoteState: ");
                        sb2.append(z2);
                        C21223317um.LJ("ttlive_pk_link_chorus", StringBuilderCache.release(sb2), null);
                    }
                }
                return;
            }
        }
        c20908716l8.b.LJ(true, false);
        c20908716l8.c.LLJLL(false);
        Iterator it3 = ((CopyOnWriteArrayList) C20900316jm.LJJIIZ(c20908716l8).LJ).iterator();
        while (it3.hasNext()) {
            IAnchorLinkUser iAnchorLinkUser3 = (IAnchorLinkUser) it3.next();
            IBaseUser user5 = iAnchorLinkUser3.getUser();
            if (user5 != null) {
                idString = user5.getIdString();
            } else {
                idString = null;
            }
            if (!Intrinsics.areEqual(idString, c20908716l8.a.LLZLL())) {
                C20991716yW c20991716yWLJIIIIZZ3 = c20908716l8.c.LJJIFFI().LJIIIIZZ(iAnchorLinkUser3.getInteractId());
                if (c20991716yWLJIIIIZZ3 != null && c20991716yWLJIIIIZZ3.LJFF) {
                    z = true;
                } else {
                    z = false;
                }
                InterfaceC20923716nY interfaceC20923716nY2 = c20908716l8.c;
                String interactId2 = iAnchorLinkUser3.getInteractId();
                if (interactId2 == null) {
                    interactId2 = "";
                }
                interfaceC20923716nY2.LLJZIJLIL(interactId2, z);
                InterfaceC20951616s3 interfaceC20951616s33 = c20908716l8.b;
                IBaseUser user6 = iAnchorLinkUser3.getUser();
                Intrinsics.checkNotNull(user6);
                interfaceC20951616s33.LJIIL(user6.getIdString(), true, true, z, false);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("receiveOpenChorusMsg, isSub, beforeMuteRemoteState: ");
                sb3.append(z);
                C21223317um.LJ("ttlive_pk_link_chorus", StringBuilderCache.release(sb3), null);
            }
        }
        IOpenChorusContentBridge openChorusContent3 = message.getOpenChorusContent();
        if (openChorusContent3 != null && (iOpenChorusContent = (IOpenChorusContent) openChorusContent3.castTo(IOpenChorusContent.class)) != null && (subSingerToast = iOpenChorusContent.getSubSingerToast()) != null && subSingerToast.length() > 0) {
            C21198317qk.LIZIZ(subSingerToast, 0);
        }
    }

    @Override // X.InterfaceC20902416k7
    public final void r8(String str, boolean z) {
        C20913216lr c20913216lr = this.v;
        c20913216lr.getClass();
        if (!z) {
            c20913216lr.a.mj0().LIZIZ(new AObjectS23S2100000_43(c20913216lr, str, 0));
            return;
        }
        C20926316ny c20926316nyLIZJ = c20913216lr.b.LIZJ(str, null);
        if (c20926316nyLIZJ == null) {
            return;
        }
        C20936116pY c20936116pY = c20926316nyLIZJ.LJII;
        c20936116pY.getClass();
        if (Intrinsics.areEqual(Boolean.TRUE, c20936116pY.LIZLLL.getValue())) {
            return;
        }
        DisposableKt.bind(c20936116pY.LIZIZ.getCommonService().LJFF(c20936116pY.LIZ, RevLiveFollowScene.MultiAnchorPanel, new AObjectS104S1100000_43(c20936116pY, "connection_manage_setting", 0), new AObjectS332S0100000_43(c20936116pY, 10)), c20936116pY.LIZJ);
        c20936116pY.LIZIZ.c2().LJJIII(c20936116pY.LIZ, "shortcut_button", true);
    }

    @Override // X.InterfaceC20902416k7
    public final void Ms(String str, final ILinkerKickOutContent.KickOutSource kickOutSource) {
        String nickName;
        Map<String, String> mapEmptyMap;
        Long lValueOf;
        IBaseUser user;
        Intrinsics.checkNotNullParameter(kickOutSource, "kickOutSource");
        Long lValueOf2 = null;
        C20926316ny c20926316nyLIZJ = this.d.LIZJ(str, null);
        if (c20926316nyLIZJ != null) {
            final AObjectS332S0100000_43 aObjectS332S0100000_43 = new AObjectS332S0100000_43(this, 396);
            final C20922316nK c20922316nK = c20926316nyLIZJ.LJIIIIZZ;
            c20922316nK.getClass();
            IAnchorLinkUser guestInfo = c20922316nK.LIZLLL.LJJLJLI().getGuestInfo(c20922316nK.LIZ, null);
            if (guestInfo == null || (user = guestInfo.getUser()) == null || (nickName = user.getNickName()) == null) {
                nickName = "";
            }
            final String strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11a715, nickName);
            c20922316nK.LIZLLL.mj0().LJIIJJI(new Function1() { // from class: X.16n8
                public final /* synthetic */ String d = "MultiMicPanel";

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    String str2 = strLIZIZ;
                    C20922316nK c20922316nK2 = c20922316nK;
                    Function1 function1 = aObjectS332S0100000_43;
                    String str3 = this.d;
                    ILinkerKickOutContent.KickOutSource kickOutSource2 = kickOutSource;
                    C20922216nJ showLiveAlertDialog = (C20922216nJ) obj;
                    Intrinsics.checkNotNullParameter(showLiveAlertDialog, "$this$showLiveAlertDialog");
                    AlertBizType alertBizType = AlertBizType.KickOut;
                    showLiveAlertDialog.getClass();
                    Intrinsics.checkNotNullParameter(alertBizType, "<set-?>");
                    showLiveAlertDialog.LIZ = alertBizType;
                    showLiveAlertDialog.LIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11921e, new Object[0]);
                    showLiveAlertDialog.LIZJ = new AObjectS332S0100000_43(c20922316nK2, 14);
                    showLiveAlertDialog.LIZLLL = C1419670mwE.LIZIZ(R.string.__res_0x7f119414, new Object[0]);
                    showLiveAlertDialog.LJ = new AObjectS33S1300000_43(c20922316nK2, function1, str3, kickOutSource2, 0);
                    showLiveAlertDialog.LJFF = false;
                    showLiveAlertDialog.LJI = str2;
                    return Unit.INSTANCE;
                }
            });
            C20921316nA c20921316nAC2 = c20922316nK.LIZLLL.c2();
            String str2 = c20922316nK.LIZ;
            c20921316nAC2.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C20903316kG c20903316kGLJIIIZ = c20921316nAC2.LJIIIZ();
            if (c20903316kGLJIIIZ != null) {
                mapEmptyMap = c20903316kGLJIIIZ.LJI();
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.putAll(mapEmptyMap);
            C20893516ig c20893516igLJI = c20921316nAC2.LJI();
            if (c20893516igLJI != null) {
                lValueOf = Long.valueOf(c20893516igLJI.LIZ());
            } else {
                lValueOf = null;
            }
            linkedHashMap.put("channel_id", String.valueOf(lValueOf));
            C20903316kG c20903316kGLJIIIZ2 = c20921316nAC2.LJIIIZ();
            if (c20903316kGLJIIIZ2 != null) {
                lValueOf2 = Long.valueOf(c20903316kGLJIIIZ2.LJIIJJI());
            }
            linkedHashMap.put("pk_id", String.valueOf(lValueOf2));
            C20900016jj c20900016jjLJIIJJI = c20921316nAC2.LJIIJJI();
            if (c20900016jjLJIIJJI != null) {
                c20900016jjLJIIJJI.LJIILLIIL(linkedHashMap);
            }
            linkedHashMap.put("to_anchor_id", String.valueOf(str2));
            linkedHashMap.put("connection_anchor_cnt", c20921316nAC2.LIZIZ());
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_kickout_comfirm_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    @Override // X.InterfaceC20902416k7
    public final void oz(String reqSrc, Function0 function0, boolean z) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.p.LJFF(z, false, reqSrc, function0);
    }

    public RevLinkBizAnchorMultiService(C20974716vm context, InterfaceC1487320ohL roomService, RevLinkDomainAnchorService domainService, InterfaceC20923716nY rtcManager, InterfaceC20896516jA linkInternalDataSet, InterfaceC1641590siA messageService, InterfaceC1628390sMs messageManagerService, C20971216vD streamMixManagerService, C20885516hO multiPkScopeService, PushModeManagerService pushManager, AnchorUILayoutManager uiLayoutManager, InterfaceC20897816jN internalLinkService, InterfaceC20919716mu dynamicLinkInfoService, RTCAdvanceManagerService rtcAdvanceManagerService) {
        List<InterfaceC20523115Cg> listListOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(linkInternalDataSet, "linkInternalDataSet");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        Intrinsics.checkNotNullParameter(streamMixManagerService, "streamMixManagerService");
        Intrinsics.checkNotNullParameter(multiPkScopeService, "multiPkScopeService");
        Intrinsics.checkNotNullParameter(pushManager, "pushManager");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(internalLinkService, "internalLinkService");
        Intrinsics.checkNotNullParameter(dynamicLinkInfoService, "dynamicLinkInfoService");
        Intrinsics.checkNotNullParameter(rtcAdvanceManagerService, "rtcAdvanceManagerService");
        this.b = context;
        this.c = roomService;
        this.d = domainService;
        this.e = rtcManager;
        this.f = linkInternalDataSet;
        this.g = messageService;
        this.h = messageManagerService;
        this.i = internalLinkService;
        this.j = dynamicLinkInfoService;
        C20899516je c20899516je = new C20899516je(context, rtcManager, roomService, internalLinkService);
        this.k = c20899516je;
        this.l = new CompositeDisposable();
        C20951716s4 c20951716s4 = domainService.q;
        this.f6142m = c20951716s4;
        if (C20864816e3.LIZ()) {
            BackgroundComponent backgroundComponent = new BackgroundComponent(context);
            C20894116im c20894116im = new C20894116im(context, roomService, messageService, messageManagerService, backgroundComponent);
            this.u = c20894116im;
            C20891616iN c20891616iN = new C20891616iN(context, roomService, messageService, messageManagerService);
            this.x = c20891616iN;
            C20893116ic c20893116ic = new C20893116ic(context, roomService);
            this.n = c20893116ic;
            MultiBizLifeControlComponent multiBizLifeControlComponent = new MultiBizLifeControlComponent(context, linkInternalDataSet, roomService, c20899516je, messageService, rtcManager, pushManager, uiLayoutManager, new RevLinkBizAnchorMultiService$components$5(this), new RevLinkBizAnchorMultiService$components$6(this));
            this.p = multiBizLifeControlComponent;
            MultiWindowBizComponent multiWindowBizComponent = new MultiWindowBizComponent(context, roomService, c20951716s4, domainService);
            this.f6143t = multiWindowBizComponent;
            MultiRTCBizComponent multiRTCBizComponent = new MultiRTCBizComponent(context, c20899516je, rtcManager, c20951716s4, multiBizLifeControlComponent, roomService, streamMixManagerService, c20893116ic.d, messageService, new RevLinkBizAnchorMultiService$components$9(this));
            this.r = multiRTCBizComponent;
            C20913216lr c20913216lr = new C20913216lr(context, domainService);
            this.v = c20913216lr;
            C20908716l8 c20908716l8 = new C20908716l8(context, c20951716s4, rtcManager, c20899516je);
            this.o = c20908716l8;
            AutoStartPKComponent autoStartPKComponent = new AutoStartPKComponent(context, c20894116im, rtcAdvanceManagerService, dynamicLinkInfoService);
            MultiSwitchToPkImplV2 multiSwitchToPkImplV2 = new MultiSwitchToPkImplV2(context, roomService, rtcManager, c20899516je, c20893116ic.d, c20894116im, multiRTCBizComponent, uiLayoutManager, pushManager, autoStartPKComponent);
            this.q = multiSwitchToPkImplV2;
            MultiPKLauncherComponent multiPKLauncherComponent = new MultiPKLauncherComponent(context, c20899516je, multiSwitchToPkImplV2);
            C20912916lo c20912916lo = new C20912916lo(context, roomService, multiBizLifeControlComponent, c20894116im.h.i, multiPKLauncherComponent.e, c20899516je);
            this.w = c20912916lo;
            C20898016jP c20898016jP = new C20898016jP(context);
            this.s = c20898016jP;
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC20523115Cg[]{backgroundComponent, c20894116im, c20891616iN, c20893116ic, multiBizLifeControlComponent, new RoomStateDispatchAnchorComponent(context, rtcManager, uiLayoutManager, c20899516je, roomService, c20894116im.h.i), multiWindowBizComponent, multiRTCBizComponent, new MultiInteractIconComponent(context, c20894116im), c20913216lr, c20908716l8, autoStartPKComponent, multiSwitchToPkImplV2, new MultiForegroundComponent(context, multiRTCBizComponent, c20899516je, streamMixManagerService, messageService), multiPKLauncherComponent, new MultiLastResultComponent(context, c20894116im), c20912916lo, c20898016jP, new DoubleAudienceLinkComponent(context, uiLayoutManager), new SwitchSceneCompactComponent(context, roomService, backgroundComponent, c20894116im.h.i, streamMixManagerService, c20899516je, rtcManager, c20894116im, c20891616iN, c20908716l8, multiRTCBizComponent, messageService, domainService, c20893116ic.d, multiPkScopeService), new C20889316i0(context), new C20889216hz(context)});
        } else {
            BackgroundComponent backgroundComponent2 = new BackgroundComponent(context);
            C20894116im c20894116im2 = new C20894116im(context, roomService, messageService, messageManagerService, backgroundComponent2);
            this.u = c20894116im2;
            C20893116ic c20893116ic2 = new C20893116ic(context, roomService);
            this.n = c20893116ic2;
            MultiNativeComponent multiNativeComponent = new MultiNativeComponent(context, c20894116im2.h.i, roomService);
            Intrinsics.checkNotNull(multiNativeComponent);
            MultiBizLifeControlComponent multiBizLifeControlComponent2 = new MultiBizLifeControlComponent(context, linkInternalDataSet, roomService, c20899516je, messageService, rtcManager, pushManager, uiLayoutManager, new RevLinkBizAnchorMultiService$components$22(this), new RevLinkBizAnchorMultiService$components$23(this));
            this.p = multiBizLifeControlComponent2;
            MultiWindowBizComponent multiWindowBizComponent2 = new MultiWindowBizComponent(context, roomService, c20951716s4, domainService);
            this.f6143t = multiWindowBizComponent2;
            MultiRTCBizComponent multiRTCBizComponent2 = new MultiRTCBizComponent(context, c20899516je, rtcManager, c20951716s4, multiBizLifeControlComponent2, roomService, streamMixManagerService, c20893116ic2.d, messageService, new RevLinkBizAnchorMultiService$components$26(this));
            this.r = multiRTCBizComponent2;
            C20913216lr c20913216lr2 = new C20913216lr(context, domainService);
            this.v = c20913216lr2;
            C20908716l8 c20908716l82 = new C20908716l8(context, c20951716s4, rtcManager, c20899516je);
            this.o = c20908716l82;
            MultiSwitchToPkImpl multiSwitchToPkImpl = new MultiSwitchToPkImpl(context, roomService, rtcManager, c20899516je, c20893116ic2.d, c20894116im2, multiRTCBizComponent2, uiLayoutManager, pushManager);
            this.q = multiSwitchToPkImpl;
            C20898016jP c20898016jP2 = new C20898016jP(context);
            this.s = c20898016jP2;
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC20523115Cg[]{backgroundComponent2, c20894116im2, c20893116ic2, multiNativeComponent, new MultiPKComponent(context, roomService, multiNativeComponent), multiBizLifeControlComponent2, new MultiRoomStateDispatchAnchorComponent(context, rtcManager, uiLayoutManager, c20899516je), multiWindowBizComponent2, multiRTCBizComponent2, new MultiInteractIconComponent(context, c20894116im2), c20913216lr2, c20908716l82, new MultiOtherComponent(context, multiRTCBizComponent2, linkInternalDataSet, messageService, domainService, c20899516je, c20893116ic2.d, c20908716l82, multiPkScopeService, roomService, streamMixManagerService, c20894116im2), new MultiForegroundComponent(context, multiRTCBizComponent2, c20899516je, streamMixManagerService, messageService), multiSwitchToPkImpl, new MultiPKLauncherComponent(context, c20899516je, multiSwitchToPkImpl), new MultiLastResultComponent(context, c20894116im2), c20898016jP2, new C20889316i0(context)});
        }
        this.y = listListOf;
    }
}
