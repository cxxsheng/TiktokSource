package com.bytedance.android.live.revlink.link.biz.service;

import X.AbstractC20930516oe;
import X.AnonymousClass1768;
import X.C07VH;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1419670mwE;
import X.C1479660oUz;
import X.C14P7;
import X.C17CZ;
import X.C183P;
import X.C20888316hq;
import X.C20891616iN;
import X.C20894216in;
import X.C20895516j0;
import X.C20900316jm;
import X.C20905816kf;
import X.C20906116ki;
import X.C20906816kp;
import X.C20908816l9;
import X.C20912816ln;
import X.C20924616nh;
import X.C20926316ny;
import X.C20936016pX;
import X.C20951716s4;
import X.C20959416tJ;
import X.C20962216tl;
import X.C20971216vD;
import X.C20971516vG;
import X.C20974716vm;
import X.C20976916w8;
import X.C20977616wF;
import X.C21198317qk;
import X.C21223317um;
import X.C297800Bf5;
import X.C658270Pl8;
import X.C670470QBm;
import X.InterfaceC1487320ohL;
import X.InterfaceC1628390sMs;
import X.InterfaceC1641590siA;
import X.InterfaceC20523115Cg;
import X.InterfaceC20867216eR;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20900416jn;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20905916kg;
import X.InterfaceC20912116lg;
import X.InterfaceC20920216mz;
import X.InterfaceC20923716nY;
import X.InterfaceC20932116ou;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import android.graphics.RectF;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.model.IChorusInfo;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext;
import com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleAudienceLinkComponent;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleBizLifeControlComponent;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleBizLifeControlOperationComponent;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleNativeComponent;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoublePKLaunchComponent;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleRTCBizComponent;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleRoomStateComponent;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public final class RevLinkBizAnchorPKService implements C07VH, InterfaceC20932116ou, InterfaceC20900416jn {
    public final C20974716vm a;
    public final AnchorUILayoutManager b;
    public final InterfaceC20896516jA c;
    public final InterfaceC1487320ohL d;
    public final InterfaceC1641590siA e;
    public final RevLinkDomainAnchorService f;
    public final InterfaceC1628390sMs g;
    public final InterfaceC20897816jN h;
    public final InterfaceC20923716nY i;
    public final CompositeDisposable j;
    public final C20891616iN k;
    public final DoubleBizLifeControlOperationComponent l;

    /* renamed from: m, reason: collision with root package name */
    public final DoublePKLaunchComponent f6144m;
    public final C20908816l9 n;
    public final C20912816ln o;
    public C1479660oUz p;
    public final List<InterfaceC20523115Cg> q;

    @Override // X.InterfaceC20932116ou
    public final void Ac(String uid, String openId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(openId, "openId");
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20932116ou
    public final void HS0() {
        this.f6144m.LJIIZILJ(PkDoubleAnchorDataContext.BattleOpenSource.ReplySEI);
    }

    @Override // X.InterfaceC20900416jn, X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20932116ou
    public final void mG() {
        this.f6144m.LJIJ(PkDoubleAnchorDataContext.BattleOpenSource.FirstFrame);
    }

    @Override // X.InterfaceC20932116ou
    public final LiveData<Boolean> Te0() {
        NextLiveData<Boolean> nextLiveData;
        C20926316ny c20926316nyLIZJ = this.f.LIZJ(C20900316jm.LJIJ(this), null);
        if (c20926316nyLIZJ != null && (nextLiveData = c20926316nyLIZJ.LJI.LJI) != null) {
            return nextLiveData;
        }
        return new NextLiveData();
    }

    @Override // X.InterfaceC20932116ou
    public final void LJJLIIIJILLIZJL() {
        int i;
        C20962216tl c20962216tlEm0;
        DoubleBizLifeControlOperationComponent doubleBizLifeControlOperationComponent = this.l;
        doubleBizLifeControlOperationComponent.getClass();
        long channelID = doubleBizLifeControlOperationComponent.a.getChannelID();
        int scene = doubleBizLifeControlOperationComponent.a.getScene();
        C20906116ki c20906116kiLJIILJJIL = C20900316jm.LJIILJJIL(doubleBizLifeControlOperationComponent);
        if (c20906116kiLJIILJJIL != null) {
            i = c20906116kiLJIILJJIL.LIZJ;
        } else {
            i = 0;
        }
        C14P7 c14p7 = new C14P7(scene, i, 16, channelID);
        InterfaceC20920216mz interfaceC20920216mzLJZ = doubleBizLifeControlOperationComponent.a.LJZ();
        if (interfaceC20920216mzLJZ != null && (c20962216tlEm0 = interfaceC20920216mzLJZ.em0()) != null) {
            c20962216tlEm0.LIZ(c14p7);
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        C21223317um.LIZJ(4, "RevLinkBizAnchorPKService", "onStop", null);
        this.a.getCommonService().LJI().LIZJ();
        Iterator it = CollectionsKt___CollectionsKt.reversed(this.q).iterator();
        while (it.hasNext()) {
            ((InterfaceC20523115Cg) it.next()).detach();
        }
        this.j.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        Iterator<T> it = this.q.iterator();
        while (it.hasNext()) {
            ((InterfaceC20523115Cg) it.next()).LIZIZ();
        }
        C21223317um.LIZJ(4, "RevLinkBizAnchorPKService", "onStart  request pk ui layout", null);
        this.b.LIZLLL(C20976916w8.LJ, "pk biz service start");
        this.a.getCommonService().LJI().LIZ(1);
        this.a.LJIIIIZZ(new AObjectS332S0100000_43(this, 397));
        Pair pairLIZ = C183P.LIZ(new AObjectS46S0000000_43(336));
        C297800Bf5 c297800Bf5 = (C297800Bf5) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        c297800Bf5.Zk1().LIZLLL(this);
        this.a.LLLLIIIILLL("IPkService", c297800Bf5);
        DisposableKt.bind(disposable, this.j);
    }

    @Override // X.InterfaceC20932116ou
    public final void Wy(boolean z) {
        this.l.LIZLLL(z);
    }

    @Override // X.InterfaceC20932116ou
    public final void finishInteract(String str) {
        this.l.LJ();
    }

    @Override // X.InterfaceC20932116ou
    public final void LLL(String req) {
        Intrinsics.checkNotNullParameter(req, "req");
        this.l.LIZ(req);
    }

    @Override // X.InterfaceC20932116ou
    public final C1479660oUz rB(boolean z) {
        List<C20971516vG> list;
        C20977616wF value = this.a.W1().getValue();
        if (value != null && (list = value.LIZ) != null && list.size() >= 2 && value.LIZJ.height() > 0.0f) {
            RectF rectF = value.LIZIZ;
            this.p = new C1479660oUz((int) rectF.top, ((int) rectF.width()) / 2, (int) value.LIZIZ.height());
        }
        return this.p;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v32, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60 */
    @Override // X.InterfaceC20932116ou
    public void onLynxMicInteractionEvent(int i) {
        IBaseUser iBaseUser;
        String strLIZIZ;
        boolean z;
        Object obj;
        ?? LIZIZ;
        MutableLiveData mutableLiveDataR3;
        AbstractC20930516oe abstractC20930516oeOv0;
        boolean z2;
        Object obj2;
        IChorusInfo iChorusInfoLIZJ;
        String string;
        MutableLiveData mutableLiveDataR32;
        if (i != 1) {
            if (i == 2) {
                this.a.getCommonService().LJI().LIZIZ();
                return;
            }
            return;
        }
        C20912816ln c20912816ln = this.o;
        c20912816ln.getClass();
        InterfaceC20905916kg interfaceC20905916kgLJII = C20900316jm.LJJLIIIJJI(c20912816ln).LJII();
        IBaseUser iBaseUser2 = null;
        if (interfaceC20905916kgLJII != null && (mutableLiveDataR32 = interfaceC20905916kgLJII.R3()) != null) {
            iBaseUser = (IBaseUser) mutableLiveDataR32.getValue();
        } else {
            iBaseUser = null;
        }
        if (iBaseUser != null) {
            strLIZIZ = iBaseUser.getRealNickName();
        } else {
            strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f119b83, new Object[0]);
        }
        c20912816ln.j.getClass();
        String strLIZ = C20888316hq.LIZ(strLIZIZ);
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(c20912816ln);
        String str = "";
        if (interfaceC20912116lgLJJL != null) {
            String strLIZJ = C20900316jm.LJJLIIIIJ(c20912816ln).LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            if (interfaceC20912116lgLJJL.OJ0(strLIZJ)) {
                C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11ac69, strLIZ), 0);
                return;
            }
        }
        if (!c20912816ln.c) {
            return;
        }
        C20908816l9 c20908816l9 = c20912816ln.d;
        if (c20908816l9 != null && c20908816l9.h) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "open";
        if (z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            c20912816ln.LIZ(linkedHashMap);
            if (!c20912816ln.i) {
                str2 = "close";
            }
            linkedHashMap.put("mute_type", str2);
            C670470QBm chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
            if (chorusService != null && chorusService.LIZLLL() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str3 = "leader";
            if (z2) {
                obj2 = "leader";
            } else {
                obj2 = "follower";
            }
            linkedHashMap.put("chorus_role_type", obj2);
            C670470QBm chorusService2 = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
            if (chorusService2 != null && chorusService2.LIZLLL() == 1) {
                str3 = "follower";
            }
            linkedHashMap.put("chorus_right_role_type", str3);
            C670470QBm chorusService3 = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
            if (chorusService3 != null && (iChorusInfoLIZJ = chorusService3.LIZJ()) != null && (string = Long.valueOf(iChorusInfoLIZJ.getChorusId()).toString()) != null) {
                str = string;
            }
            linkedHashMap.put("chorus_id", str);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_mute_button_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                c20912816ln.LIZLLL(!c20912816ln.i, false);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        InterfaceC20912116lg interfaceC20912116lgLJJL2 = C20900316jm.LJJL(c20912816ln);
        if (interfaceC20912116lgLJJL2 != null && (abstractC20930516oeOv0 = interfaceC20912116lgLJJL2.Ov0()) != null && (abstractC20930516oeOv0 instanceof C20959416tJ)) {
            return;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        c20912816ln.LIZ(linkedHashMap2);
        if (c20912816ln.h) {
            obj = "open";
        } else {
            obj = "close";
        }
        linkedHashMap2.put("mute_type", obj);
        C1148580fsz c1148580fsz2 = new C1148580fsz();
        new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(linkedHashMap2);
        C20936016pX c20936016pX2 = new C20936016pX();
        c20936016pX2.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX2.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
        RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
        if (objLJFF2 != null) {
            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_pk_mute_button_click", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            String strLIZLLL = C20900316jm.LJJLIIIIJ(c20912816ln).LIZLLL();
            if (strLIZLLL != null) {
                str = strLIZLLL;
            }
            linkedHashMap3.put("operation_biz_uid", str);
            linkedHashMap3.put("mute", Integer.valueOf(!c20912816ln.h ? 1 : 0));
            linkedHashMap3.put("is_init", 1);
            if (!c20912816ln.h) {
                str2 = "close";
            }
            linkedHashMap3.put("mute_type", str2);
            C20924616nh.LJIJI(C20900316jm.LJJIIJZLJL(c20912816ln), "live_pk_mute_icon_click", null, MapsKt__MapsKt.toMap(linkedHashMap3), 2);
            InterfaceC20905916kg interfaceC20905916kgLJII2 = C20900316jm.LJJLIIIJJI(c20912816ln).LJII();
            if (interfaceC20905916kgLJII2 != null && (mutableLiveDataR3 = interfaceC20905916kgLJII2.R3()) != null) {
                iBaseUser2 = (IBaseUser) mutableLiveDataR3.getValue();
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (iBaseUser2 != null) {
                LIZIZ = iBaseUser2.getRealNickName();
            } else {
                LIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f119b83, new Object[0]);
            }
            objectRef.element = LIZIZ;
            c20912816ln.j.getClass();
            objectRef.element = C20888316hq.LIZ(LIZIZ);
            if (!c20912816ln.h) {
                if (AnonymousClass1768.LJFF()) {
                    c20912816ln.a.mj0().LJIIJ(new AObjectS204S0200000_43(c20912816ln, objectRef, 59));
                    return;
                } else {
                    c20912816ln.LJ(!c20912816ln.h);
                    C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f119aaa, objectRef.element), 0);
                    return;
                }
            }
            c20912816ln.LJ(false);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x01ee  */
    @Override // X.InterfaceC20932116ou
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void receiveChorusMessage(com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge r19) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.service.RevLinkBizAnchorPKService.receiveChorusMessage(com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge):void");
    }

    public RevLinkBizAnchorPKService(C20974716vm context, AnchorUILayoutManager uiLayoutManager, InterfaceC20896516jA linkInternalDataSet, InterfaceC1487320ohL roomService, InterfaceC1641590siA messageService, RevLinkDomainAnchorService domainService, InterfaceC1628390sMs messageManagerService, InterfaceC20897816jN internalLinkService, InterfaceC20923716nY rtcManager, C20971216vD streamMixManagerService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(linkInternalDataSet, "linkInternalDataSet");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        Intrinsics.checkNotNullParameter(internalLinkService, "internalLinkService");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(streamMixManagerService, "streamMixManagerService");
        this.a = context;
        this.b = uiLayoutManager;
        this.c = linkInternalDataSet;
        this.d = roomService;
        this.e = messageService;
        this.f = domainService;
        this.g = messageManagerService;
        this.h = internalLinkService;
        this.i = rtcManager;
        this.j = new CompositeDisposable();
        C20951716s4 c20951716s4 = domainService.q;
        C20895516j0 c20895516j0 = new C20895516j0(context, roomService, internalLinkService);
        C20891616iN c20891616iN = new C20891616iN(context, roomService, messageService, messageManagerService);
        this.k = c20891616iN;
        DoubleRoomStateComponent doubleRoomStateComponent = new DoubleRoomStateComponent(context, streamMixManagerService, messageService, c20895516j0, rtcManager, c20891616iN, roomService);
        DoublePKLaunchComponent doublePKLaunchComponent = new DoublePKLaunchComponent(context, c20891616iN, c20895516j0);
        this.f6144m = doublePKLaunchComponent;
        C20908816l9 c20908816l9 = new C20908816l9(context, c20951716s4, rtcManager, new RevLinkBizAnchorPKService$components$4(this));
        this.n = c20908816l9;
        C20912816ln c20912816ln = new C20912816ln(context, rtcManager, c20908816l9, domainService);
        this.o = c20912816ln;
        DoubleBizLifeControlOperationComponent doubleBizLifeControlOperationComponent = new DoubleBizLifeControlOperationComponent(context, linkInternalDataSet, rtcManager, c20891616iN, c20895516j0, roomService, internalLinkService, doublePKLaunchComponent, doubleRoomStateComponent);
        this.l = doubleBizLifeControlOperationComponent;
        C20906816kp c20906816kp = new C20906816kp(context, rtcManager, c20895516j0);
        BackgroundComponent backgroundComponent = new BackgroundComponent(context);
        this.q = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC20523115Cg[]{c20891616iN, new C20894216in(context, streamMixManagerService, c20895516j0, rtcManager), doubleRoomStateComponent, doublePKLaunchComponent, c20908816l9, c20912816ln, new C20905816kf(context, roomService, new RevLinkBizAnchorPKService$components$7(c20908816l9), c20895516j0, new AObjectS521S0100000_43(this, 187), new AObjectS521S0100000_43(this, 188)), doubleBizLifeControlOperationComponent, c20906816kp, new DoubleBizLifeControlComponent(context, messageService, doubleBizLifeControlOperationComponent, c20906816kp, c20895516j0), new DoubleRTCBizComponent(context, rtcManager, roomService, linkInternalDataSet, doublePKLaunchComponent, c20895516j0, doubleBizLifeControlOperationComponent, linkInternalDataSet, streamMixManagerService), backgroundComponent, new DoubleNativeComponent(context, roomService, backgroundComponent, c20891616iN.g.el1().l), new DoubleAudienceLinkComponent(context, uiLayoutManager)});
    }
}
