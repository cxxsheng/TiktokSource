package com.bytedance.android.live.revlink.link.biz.component;

import X.AbstractC20930516oe;
import X.C0P7B;
import X.C0Q74;
import X.C1615770s2W;
import X.C17AR;
import X.C17CZ;
import X.C20864816e3;
import X.C20876516fw;
import X.C20878516gG;
import X.C20878916gK;
import X.C20893216id;
import X.C20899516je;
import X.C20900316jm;
import X.C20902716kA;
import X.C20903816kL;
import X.C20904216kP;
import X.C20906116ki;
import X.C20914016lz;
import X.C20914116m0;
import X.C20914716m6;
import X.C20923916na;
import X.C20934316pG;
import X.C20937016ph;
import X.C20937516pm;
import X.C20939316q4;
import X.C20940616qH;
import X.C20950916rw;
import X.C20951716s4;
import X.C20971216vD;
import X.C20991416yT;
import X.C20991716yW;
import X.C20993716yq;
import X.C21000816zz;
import X.C210137174y;
import X.C21120817eF;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.C263050ACm;
import X.C267190ASk;
import X.C643790P6w;
import X.C658270Pl8;
import X.C670470QBm;
import X.InterfaceC1162704Zy;
import X.InterfaceC1487320ohL;
import X.InterfaceC1616790s4A;
import X.InterfaceC1641590siA;
import X.InterfaceC20871816fB;
import X.InterfaceC20888816hv;
import X.InterfaceC20899116ja;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20908616l7;
import X.InterfaceC20912116lg;
import X.InterfaceC20919816mv;
import X.InterfaceC20920216mz;
import X.InterfaceC20923716nY;
import X.InterfaceC20938116ps;
import X.InterfaceC20941316qO;
import X.InterfaceC20944716qw;
import X.InterfaceC20948916rc;
import X.InterfaceC20951616s3;
import X.InterfaceC406280Fpf;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS521S0100000_43;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.multianchor.AnchorLinkInitType;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext;
import com.bytedance.android.live.revlink.link.biz.component.MultiRTCBizComponent;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class MultiRTCBizComponent extends C20914716m6 implements InterfaceC20888816hv, InterfaceC20948916rc {
    public final InterfaceC20900716jq a;
    public final C20899516je b;
    public final InterfaceC20923716nY c;
    public final InterfaceC20951616s3 d;
    public final MultiBizLifeControlComponent e;
    public final InterfaceC1487320ohL f;
    public final C20971216vD g;
    public final C20893216id h;
    public final InterfaceC1641590siA i;
    public final Function0<Unit> j;
    public final String k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Boolean> f6137m;
    public final C20914116m0 n;
    public final boolean o;
    public final C20937016ph p;
    public final C20904216kP q;
    public final C20914016lz r;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.k;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    public final C20937516pm LJIILL() {
        return this.a.LLLLLZ();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    public final UnexpectedFrameMonitor LJIIZILJ() {
        C20876516fw c20876516fwLJJJJ = C20900316jm.LJJJJ(this);
        if (c20876516fwLJJJJ != null) {
            return c20876516fwLJJJJ.n;
        }
        return null;
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJFF() {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20902716kA c20902716kAM1;
        String strLJ;
        C20903816kL c20903816kLN;
        C20903816kL c20903816kLN2;
        String strLJ2;
        C20937516pm c20937516pmLJIILL = LJIILL();
        if (c20937516pmLJIILL != null && c20937516pmLJIILL.o) {
            C20923916na c20923916naLJJZZI = C20900316jm.LJJZZI(this);
            c20923916naLJJZZI.getClass();
            JSONObject jSONObject = new JSONObject();
            C20939316q4 c20939316q4LJIILL = c20923916naLJJZZI.LJIILL();
            if (c20939316q4LJIILL != null) {
                c20939316q4LJIILL.LJJJJJ("pre_push_rtc_start_success_in_link", jSONObject, true);
            }
        }
        C20904216kP c20904216kP = this.q;
        c20904216kP.getClass();
        InterfaceC20901816k1 interfaceC20901816k12 = c20904216kP.LIZ;
        if ((interfaceC20901816k12 == null || (c20903816kLN2 = interfaceC20901816k12.N()) == null || (strLJ2 = c20903816kLN2.LJ()) == null || strLJ2.length() == 0) && (interfaceC20901816k1 = c20904216kP.LIZ) != null && (c20902716kAM1 = interfaceC20901816k1.M1()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rtcStartSuccess");
            sb.append('_');
            InterfaceC20901816k1 interfaceC20901816k13 = c20902716kAM1.LIZIZ;
            if (interfaceC20901816k13 != null && (c20903816kLN = interfaceC20901816k13.N()) != null) {
                strLJ = c20903816kLN.LJ();
            } else {
                strLJ = "null";
            }
            sb.append(strLJ);
            linkedHashMap.put("error_msg", StringBuilderCache.release(sb));
            c20902716kAM1.LIZJ("invalid_linkmic_id_during_link", linkedHashMap);
        }
        C20914116m0 c20914116m0 = this.n;
        if (c20914116m0 != null) {
            c20914116m0.LIZIZ();
        }
        this.b.z.setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        InterfaceC20912116lg interfaceC20912116lgU1;
        LiveData<AbstractC20930516oe> liveDataN61;
        InterfaceC20908616l7 interfaceC20908616l7Q;
        LiveData<List<InterfaceC20899116ja>> liveDataEi;
        MutableLiveData mutableLiveData;
        RevLinkMultiChannelDataContext revLinkMultiChannelDataContextLJJLIIJ = C20900316jm.LJJLIIJ(this);
        if (revLinkMultiChannelDataContextLJJLIIJ != null) {
            C20937016ph c20937016ph = revLinkMultiChannelDataContextLJJLIIJ.g;
            if (c20937016ph != null && (mutableLiveData = c20937016ph.LJII) != null) {
                mutableLiveData.removeObserver(revLinkMultiChannelDataContextLJJLIIJ);
            }
            revLinkMultiChannelDataContextLJJLIIJ.g = null;
        }
        InterfaceC20920216mz interfaceC20920216mzLIZJ = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ != null) {
            interfaceC20920216mzLIZJ.tG0(7, this.r);
        }
        UnexpectedFrameMonitor unexpectedFrameMonitorLJIIZILJ = LJIIZILJ();
        if (unexpectedFrameMonitorLJIIZILJ != null) {
            unexpectedFrameMonitorLJIIZILJ.k = null;
            InterfaceC20923716nY interfaceC20923716nY = unexpectedFrameMonitorLJIIZILJ.e;
            if (interfaceC20923716nY != null) {
                interfaceC20923716nY.LJLILLLLZI(unexpectedFrameMonitorLJIIZILJ.o);
            }
            Disposable disposable = unexpectedFrameMonitorLJIIZILJ.h;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = unexpectedFrameMonitorLJIIZILJ.i;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Disposable disposable3 = unexpectedFrameMonitorLJIIZILJ.j;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            unexpectedFrameMonitorLJIIZILJ.f6087m = null;
        }
        this.c.LJLILLLLZI(this);
        this.l.clear();
        C20937016ph c20937016ph2 = this.p;
        InterfaceC20923716nY interfaceC20923716nY2 = c20937016ph2.LIZIZ;
        if (interfaceC20923716nY2 != null) {
            interfaceC20923716nY2.LJLILLLLZI(c20937016ph2.LJIIIIZZ);
        }
        c20937016ph2.LJ.dispose();
        C20904216kP c20904216kP = this.q;
        c20904216kP.LJ.clear();
        InterfaceC20941316qO interfaceC20941316qO = c20904216kP.LIZJ;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJII(c20904216kP.LJFF);
        }
        c20904216kP.LIZIZ.dispose();
        InterfaceC20901816k1 interfaceC20901816k1 = c20904216kP.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20908616l7Q = interfaceC20901816k1.Q()) != null && (liveDataEi = interfaceC20908616l7Q.ei()) != null) {
            liveDataEi.removeObserver(c20904216kP.LJIIIIZZ);
        }
        InterfaceC20901816k1 interfaceC20901816k12 = c20904216kP.LIZ;
        if (interfaceC20901816k12 != null && (interfaceC20912116lgU1 = interfaceC20901816k12.U1()) != null && (liveDataN61 = interfaceC20912116lgU1.n61()) != null) {
            liveDataN61.removeObserver(c20904216kP.LJII);
        }
        if (!this.b.r) {
            if (C20900316jm.LJJLL(this).LJ()) {
                this.c.LIZJ(false);
            }
            if (this.c.isEngineOn()) {
                LJJII("anchorLinkFinish");
            }
            this.e.LJII("unusual_leave", C20900316jm.LJJLIIIJLLLLLLLZ(this).LJIILIIL(), false);
            InterfaceC20919816mv interfaceC20919816mvLJIIIZ = C20900316jm.LJIIIZ(this);
            if (interfaceC20919816mvLJIIIZ != null) {
                interfaceC20919816mvLJIIIZ.reset();
            }
            this.a.getCommonService().LJIIIZ(null);
        }
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        AnchorLinkInitType anchorLinkInitType;
        C20906116ki c20906116kiLJIILJJIL;
        C20937516pm c20937516pmLJIILL;
        InterfaceC1162704Zy<Map<Long, IPreRTCLinkUserInfo>> interfaceC1162704ZyAl1;
        Map<Long, IPreRTCLinkUserInfo> value;
        String strLIZ;
        InterfaceC20912116lg interfaceC20912116lgU1;
        LiveData<AbstractC20930516oe> liveDataN61;
        InterfaceC20908616l7 interfaceC20908616l7Q;
        LiveData<List<InterfaceC20899116ja>> liveDataEi;
        List<IAnchorLinkUser> onlineUserList;
        InterfaceC1616790s4A interfaceC1616790s4A;
        C20991416yT c20991416yTLJJIFFI;
        List<C20991716yW> listLJIIIZ;
        Collection<IPreRTCLinkUserInfo> collectionValues;
        Object next;
        MutableLiveData mutableLiveData;
        DisposableKt.bind(C17AR.LIZLLL(this.a.y().Mv(), new MultiRTCBizComponent$attach$1(this)), this.l);
        DisposableKt.bind(C17AR.LIZLLL(this.p.LJII, new MultiRTCBizComponent$attach$2(this)), this.l);
        DisposableKt.bind(C20900316jm.LJJIIZ(this).LJ(new MultiRTCBizComponent$attach$3(this)), this.l);
        this.c.LLIZ(this);
        C21120817eF.LIZ(0L, false, true, new AObjectS521S0100000_43(this, 146), 3);
        DisposableKt.bind(this.i.i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new MultiRTCBizComponent$attach$5(this), 530)), this.l);
        RevLinkMultiChannelDataContext revLinkMultiChannelDataContextLJJLIIJ = C20900316jm.LJJLIIJ(this);
        if (revLinkMultiChannelDataContextLJJLIIJ != null) {
            C20937016ph c20937016ph = this.p;
            if (c20937016ph != null && (mutableLiveData = c20937016ph.LJII) != null) {
                mutableLiveData.observeForever(revLinkMultiChannelDataContextLJJLIIJ);
            }
            revLinkMultiChannelDataContextLJJLIIJ.g = c20937016ph;
        }
        this.p.LIZIZ("enter");
        UnexpectedFrameMonitor unexpectedFrameMonitorLJIIZILJ = LJIIZILJ();
        if (unexpectedFrameMonitorLJIIZILJ != null) {
            unexpectedFrameMonitorLJIIZILJ.k = this.p;
            InterfaceC20923716nY interfaceC20923716nY = unexpectedFrameMonitorLJIIZILJ.e;
            if (interfaceC20923716nY != null) {
                interfaceC20923716nY.LLIZ(unexpectedFrameMonitorLJIIZILJ.o);
            }
            InterfaceC20923716nY interfaceC20923716nY2 = unexpectedFrameMonitorLJIIZILJ.e;
            if (interfaceC20923716nY2 != null && (c20991416yTLJJIFFI = interfaceC20923716nY2.LJJIFFI()) != null && (listLJIIIZ = c20991416yTLJJIFFI.LJIIIZ()) != null) {
                for (C20991716yW c20991716yW : listLJIIIZ) {
                    if (c20991716yW.LIZIZ != null) {
                        Map<Long, IPreRTCLinkUserInfo> mapLJIILIIL = unexpectedFrameMonitorLJIIZILJ.LJIILIIL();
                        if (mapLJIILIIL != null && (collectionValues = mapLJIILIIL.values()) != null) {
                            Iterator<T> it = collectionValues.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((IPreRTCLinkUserInfo) next).getLinkmicIdStr(), c20991716yW.LIZ)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            IPreRTCLinkUserInfo iPreRTCLinkUserInfo = (IPreRTCLinkUserInfo) next;
                            if (iPreRTCLinkUserInfo == null || !C20940616qH.LIZLLL(iPreRTCLinkUserInfo)) {
                            }
                        }
                        unexpectedFrameMonitorLJIIZILJ.LJIJ(c20991716yW.LIZ, "enterMultiLink");
                        break;
                    }
                }
            }
        }
        C20937516pm c20937516pmLJIILL2 = LJIILL();
        if (c20937516pmLJIILL2 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c20937516pmLJIILL2.g.LIZ(c20937516pmLJIILL2, C20937516pm.p[1])) != null) {
            interfaceC1616790s4A.LIZ(Boolean.TRUE);
        }
        C20904216kP c20904216kP = this.q;
        InterfaceC20941316qO interfaceC20941316qO = c20904216kP.LIZJ;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJIJ(c20904216kP.LJFF);
        }
        InterfaceC20941316qO interfaceC20941316qO2 = c20904216kP.LIZJ;
        if (interfaceC20941316qO2 != null && (onlineUserList = interfaceC20941316qO2.getOnlineUserList()) != null) {
            c20904216kP.LJ.addAll(onlineUserList);
        }
        InterfaceC20901816k1 interfaceC20901816k1 = c20904216kP.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20908616l7Q = interfaceC20901816k1.Q()) != null && (liveDataEi = interfaceC20908616l7Q.ei()) != null) {
            liveDataEi.observeForever(c20904216kP.LJIIIIZZ);
        }
        InterfaceC20901816k1 interfaceC20901816k12 = c20904216kP.LIZ;
        if (interfaceC20901816k12 != null && (interfaceC20912116lgU1 = interfaceC20901816k12.U1()) != null && (liveDataN61 = interfaceC20912116lgU1.n61()) != null) {
            liveDataN61.observeForever(c20904216kP.LJII);
        }
        if (this.c.isEngineOn()) {
            C20906116ki c20906116kiLJIILJJIL2 = C20900316jm.LJIILJJIL(this);
            if (c20906116kiLJIILJJIL2 != null && c20906116kiLJIILJJIL2.LIZIZ()) {
                C20900316jm.LJJZZI(this).LJIILIIL(C20900316jm.LJIILJJIL(this));
                if (C20900316jm.LJJLL(this).LJ()) {
                    this.c.LIZJ(true);
                }
                C20914116m0 c20914116m0 = this.n;
                if (c20914116m0 != null) {
                    c20914116m0.LIZIZ();
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRtcAlreadyStartedOnCreate ");
                IMultiChannelInfo iMultiChannelInfoLJFF = C20900316jm.LJJIJLIJ(this).LJFF();
                if (iMultiChannelInfoLJFF != null) {
                    strLIZ = C263050ACm.LIZ(iMultiChannelInfoLJFF);
                } else {
                    strLIZ = null;
                }
                sb.append(strLIZ);
                C21223317um.LIZLLL("ttlive_anchor_link", StringBuilderCache.release(sb));
                IMultiChannelInfo iMultiChannelInfoLJFF2 = C20900316jm.LJJIJLIJ(this).LJFF();
                if (iMultiChannelInfoLJFF2 != null && iMultiChannelInfoLJFF2.getUseMultiChannel() && !this.o) {
                    if (this.c.LJJIII()) {
                        Map<Long, String> channelMap = iMultiChannelInfoLJFF2.getChannelMap();
                        if (channelMap != null) {
                            this.c.LJJJ(channelMap, "onCreateRtcOn", String.valueOf(this.a.getChannelID()));
                        }
                    } else {
                        Map<Long, String> channelMap2 = iMultiChannelInfoLJFF2.getChannelMap();
                        if (channelMap2 != null) {
                            this.c.LJJJ(channelMap2, "onCreateRtcOn", String.valueOf(this.a.getChannelID()));
                        }
                    }
                }
            }
            C0P7B.LLLIZZ.getClass();
            C0P7B c0p7b = C643790P6w.LIZIZ;
            if (c0p7b != null) {
                this.c.LLJJ(new C20993716yq(c0p7b), 7, 6);
                if (!this.c.LLILII() && this.o) {
                    this.c.LJJJJZI("multiAnchorStart");
                }
                for (C20991716yW c20991716yW2 : this.c.LJJIFFI().LJIIIZ()) {
                    if (c20991716yW2.LJFF && Intrinsics.areEqual(c20991716yW2.LJIILIIL, "rtc_user_join_crosstalk_backup")) {
                        this.c.LJIIIZ(c20991716yW2.LIZ, false, "recoverBackupMute");
                    }
                }
                C20906116ki c20906116kiLJIILJJIL3 = C20900316jm.LJIILJJIL(this);
                if (c20906116kiLJIILJJIL3 != null && c20906116kiLJIILJJIL3.LJI) {
                    C20937516pm c20937516pmLJIILL3 = LJIILL();
                    if (c20937516pmLJIILL3 != null && c20937516pmLJIILL3.o) {
                        C21223317um.LIZJ(4, "ttlive_anchor_link", "skip pk multi invite join_channel", null);
                    } else {
                        this.j.invoke();
                    }
                }
            }
        }
        C20937016ph c20937016ph2 = this.p;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enterMultiLink_");
        C20906116ki c20906116kiLJIILJJIL4 = C20900316jm.LJIILJJIL(this);
        if (c20906116kiLJIILJJIL4 != null) {
            anchorLinkInitType = c20906116kiLJIILJJIL4.LIZIZ;
        } else {
            anchorLinkInitType = null;
        }
        sb2.append(anchorLinkInitType);
        c20937016ph2.LIZIZ(StringBuilderCache.release(sb2));
        UnexpectedFrameMonitor unexpectedFrameMonitorLJIIZILJ2 = LJIIZILJ();
        if (unexpectedFrameMonitorLJIIZILJ2 != null) {
            unexpectedFrameMonitorLJIIZILJ2.LJIIZILJ("enterMultiLink");
        }
        if (this.o && (c20906116kiLJIILJJIL = C20900316jm.LJIILJJIL(this)) != null && c20906116kiLJIILJJIL.LJI && (c20937516pmLJIILL = LJIILL()) != null && (interfaceC1162704ZyAl1 = c20937516pmLJIILL.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            Collection<IPreRTCLinkUserInfo> collectionValues2 = value.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues2) {
                if (!C20940616qH.LIZLLL((IPreRTCLinkUserInfo) obj)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                this.p.LIZ(6, "pkMultiInviteFallback", "ensurePreRtcInfo");
            }
        }
        HashMap<String, Object> mapLIZIZ = C20878516gG.LIZIZ(this.c.LJJIFFI().LIZLLL());
        List<String> remoteUserList = this.c.LJJIFFI().LIZJ();
        C20906116ki c20906116kiLJIILJJIL5 = C20900316jm.LJIILJJIL(this);
        if (c20906116kiLJIILJJIL5 != null) {
            ArrayList arrayList2 = (ArrayList) remoteUserList;
            if (arrayList2.size() != mapLIZIZ.size()) {
                C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(this);
                String contextStr = c20906116kiLJIILJJIL5.toString();
                boolean z = c20906116kiLJIILJJIL5.LJIIIZ;
                c20939316q4LJJJJI.getClass();
                Intrinsics.checkNotNullParameter(contextStr, "contextStr");
                Intrinsics.checkNotNullParameter(remoteUserList, "remoteUserList");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("view:");
                sb3.append(mapLIZIZ.size());
                sb3.append(",user:");
                sb3.append(arrayList2.size());
                linkedHashMap.put("error_msg", StringBuilderCache.release(sb3));
                linkedHashMap.put("connection_context", contextStr);
                linkedHashMap.put("remote_views", mapLIZIZ);
                linkedHashMap.put("remote_users", remoteUserList);
                linkedHashMap.put("is_multi_to_multi", Boolean.valueOf(z));
                c20939316q4LJJJJI.LIZ(linkedHashMap);
                c20939316q4LJJJJI.LJFF(linkedHashMap);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("link_init_remote_view_error: ");
                sb4.append(linkedHashMap);
                C20878916gK.LIZIZ("ttlive_anchor_link", StringBuilderCache.release(sb4), null);
            }
        }
    }

    public final void LJJII(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!C20864816e3.LIZ()) {
            this.c.LJZL(source, false);
        }
        C210137174y c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
        if (c210137174yNj != null && c210137174yNj.LJIILLIIL() > 0) {
            this.c.LLILZ();
        } else {
            this.c.LJZL(source, false);
        }
    }

    @Override // X.InterfaceC20948916rc
    public final void LIZ(C20993716yq c20993716yq) {
        InterfaceC20944716qw interfaceC20944716qw;
        IRoom iRoom;
        Object obj = c20993716yq.LIZ;
        if (obj instanceof InterfaceC406280Fpf) {
            if (!(obj instanceof InterfaceC20944716qw)) {
                obj = null;
            }
            interfaceC20944716qw = (InterfaceC20944716qw) obj;
        } else {
            Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC20944716qw.class), c20993716yq.LIZIZ);
            if (!(objLJ instanceof InterfaceC20944716qw)) {
                objLJ = null;
            }
            interfaceC20944716qw = (InterfaceC20944716qw) objLJ;
        }
        InterfaceC20923716nY interfaceC20923716nY = this.c;
        IRoomBase iRoomBaseSF0 = this.f.getRoomContext().sF0();
        if (iRoomBaseSF0 instanceof IRoom) {
            iRoom = (IRoom) iRoomBaseSF0;
        } else {
            iRoom = null;
        }
        C20940616qH.LIZJ(interfaceC20923716nY, interfaceC20944716qw, iRoom, null);
        if (interfaceC20944716qw != null) {
            interfaceC20944716qw.t6(this.g);
        }
    }

    public final boolean LJIJ(long j) {
        long j2 = 0;
        if (j != 0) {
            return true;
        }
        C20950916rw c20950916rwLJJLIIIJL = C20900316jm.LJJLIIIJL(this);
        if (c20950916rwLJJLIIIJL != null) {
            j2 = c20950916rwLJJLIIIJL.c;
        }
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - j2) / 1000;
        C21000816zz c21000816zz = C21000816zz.LIZ;
        c21000816zz.getClass();
        ReadOnlyProperty readOnlyProperty = C21000816zz.LJJIII;
        KProperty<?>[] kPropertyArr = C21000816zz.LIZIZ;
        if (jElapsedRealtime < ((Number) readOnlyProperty.getValue(c21000816zz, kPropertyArr[25])).longValue()) {
            return false;
        }
        c21000816zz.getClass();
        return ((Boolean) C21000816zz.LJJII.getValue(c21000816zz, kPropertyArr[24])).booleanValue();
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void onUserJoined(String interactId) {
        C670470QBm chorusService;
        C20991716yW c20991716yWLJIIIIZZ;
        InterfaceC20941316qO interfaceC20941316qO;
        IAnchorLinkUser iAnchorLinkUserLLILLL;
        IAnchorLinkMicIdInfoBridge iAnchorLinkMicIdInfoBridgeLIZIZ;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        C20914116m0 c20914116m0 = this.n;
        if (c20914116m0 != null && (interfaceC20941316qO = c20914116m0.LIZ) != null && (iAnchorLinkUserLLILLL = interfaceC20941316qO.LLILLL(interactId, true)) != null && (iAnchorLinkMicIdInfoBridgeLIZIZ = C267190ASk.LIZIZ(iAnchorLinkUserLLILLL)) != null) {
            boolean useBackupStream = iAnchorLinkMicIdInfoBridgeLIZIZ.getUseBackupStream();
            if (!c20914116m0.LIZ(iAnchorLinkMicIdInfoBridgeLIZIZ.getMainLinkMicId()) && !c20914116m0.LIZ(iAnchorLinkMicIdInfoBridgeLIZIZ.getBackupLinkMicId())) {
                z = false;
            } else {
                z = true;
            }
            if (Intrinsics.areEqual(interactId, iAnchorLinkMicIdInfoBridgeLIZIZ.getMainLinkMicId())) {
                InterfaceC20923716nY interfaceC20923716nY = c20914116m0.LIZIZ;
                if (interfaceC20923716nY != null) {
                    interfaceC20923716nY.LLJJIJIL(interactId, useBackupStream, "onMainUserJoin");
                }
                InterfaceC20923716nY interfaceC20923716nY2 = c20914116m0.LIZIZ;
                if (interfaceC20923716nY2 != null) {
                    if (!useBackupStream && !z) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    interfaceC20923716nY2.LJIIIZ(interactId, z3, "onMainUserJoin");
                }
            }
            if (Intrinsics.areEqual(interactId, iAnchorLinkMicIdInfoBridgeLIZIZ.getBackupLinkMicId())) {
                InterfaceC20923716nY interfaceC20923716nY3 = c20914116m0.LIZIZ;
                if (interfaceC20923716nY3 != null) {
                    interfaceC20923716nY3.LLJJIJIL(interactId, !useBackupStream, "onBackupUserJoin");
                }
                InterfaceC20923716nY interfaceC20923716nY4 = c20914116m0.LIZIZ;
                if (interfaceC20923716nY4 != null) {
                    if (useBackupStream && !z) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    interfaceC20923716nY4.LJIIIZ(interactId, z2, "onBackupUserJoin");
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRtcUserJoin ");
            sb.append(interactId);
            sb.append(" manualMute=");
            sb.append(z);
            sb.append(' ');
            sb.append(iAnchorLinkUserLLILLL.toSimpleString());
            C21223317um.LIZJ(4, "ttlive_anchor_link_switch_stream", StringBuilderCache.release(sb), null);
            C20939316q4 c20939316q4 = c20914116m0.LIZLLL;
            if (c20939316q4 != null) {
                c20939316q4.LJJJ(iAnchorLinkMicIdInfoBridgeLIZIZ.toString(), iAnchorLinkUserLLILLL.toSimpleString(), "rtcUserJoin", useBackupStream, z);
            }
        }
        if (C1615770s2W.LIZ.LIZ() && (chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService()) != null && chorusService.LJ() && (c20991716yWLJIIIIZZ = this.c.LJJIFFI().LJIIIIZZ(interactId)) != null && c20991716yWLJIIIIZZ.LJIIIIZZ) {
            this.c.LJLJI(interactId, 0, "multiBackupMute");
        }
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJII(long j, Exception exc) {
        this.e.LJII("rtc_start_error", "0", false);
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LJJI(long j, Exception exc) {
        this.e.LJII("rtc_error", "0", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7 A[Catch: Exception -> 0x01ab, PHI: r5
      0x00e7: PHI (r5v5 com.bytedance.android.livesdk.link.model.IAnchorLinkUser) = 
      (r5v4 com.bytedance.android.livesdk.link.model.IAnchorLinkUser)
      (r5v6 com.bytedance.android.livesdk.link.model.IAnchorLinkUser)
     binds: [B:40:0x00c0, B:42:0x00c3] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x01ab, blocks: (B:7:0x0017, B:9:0x001e, B:39:0x00b8, B:43:0x00c5, B:46:0x00d5, B:76:0x0166, B:78:0x0173, B:47:0x00e7, B:49:0x00ed, B:51:0x00f3, B:53:0x00f9, B:55:0x0108, B:56:0x010c, B:58:0x0112, B:59:0x0116, B:61:0x011e, B:62:0x0122, B:63:0x012c, B:65:0x0130, B:67:0x0138, B:68:0x013c, B:70:0x014b, B:72:0x0151, B:74:0x015b, B:75:0x015f, B:10:0x0022, B:11:0x002a, B:13:0x0030, B:15:0x003c, B:17:0x0042, B:18:0x0046, B:20:0x004c, B:22:0x0052, B:23:0x0056, B:29:0x0063, B:31:0x0069, B:83:0x0183, B:36:0x0081, B:38:0x0091), top: B:88:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0108 A[Catch: Exception -> 0x01ab, TryCatch #0 {Exception -> 0x01ab, blocks: (B:7:0x0017, B:9:0x001e, B:39:0x00b8, B:43:0x00c5, B:46:0x00d5, B:76:0x0166, B:78:0x0173, B:47:0x00e7, B:49:0x00ed, B:51:0x00f3, B:53:0x00f9, B:55:0x0108, B:56:0x010c, B:58:0x0112, B:59:0x0116, B:61:0x011e, B:62:0x0122, B:63:0x012c, B:65:0x0130, B:67:0x0138, B:68:0x013c, B:70:0x014b, B:72:0x0151, B:74:0x015b, B:75:0x015f, B:10:0x0022, B:11:0x002a, B:13:0x0030, B:15:0x003c, B:17:0x0042, B:18:0x0046, B:20:0x004c, B:22:0x0052, B:23:0x0056, B:29:0x0063, B:31:0x0069, B:83:0x0183, B:36:0x0081, B:38:0x0091), top: B:88:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0112 A[Catch: Exception -> 0x01ab, TryCatch #0 {Exception -> 0x01ab, blocks: (B:7:0x0017, B:9:0x001e, B:39:0x00b8, B:43:0x00c5, B:46:0x00d5, B:76:0x0166, B:78:0x0173, B:47:0x00e7, B:49:0x00ed, B:51:0x00f3, B:53:0x00f9, B:55:0x0108, B:56:0x010c, B:58:0x0112, B:59:0x0116, B:61:0x011e, B:62:0x0122, B:63:0x012c, B:65:0x0130, B:67:0x0138, B:68:0x013c, B:70:0x014b, B:72:0x0151, B:74:0x015b, B:75:0x015f, B:10:0x0022, B:11:0x002a, B:13:0x0030, B:15:0x003c, B:17:0x0042, B:18:0x0046, B:20:0x004c, B:22:0x0052, B:23:0x0056, B:29:0x0063, B:31:0x0069, B:83:0x0183, B:36:0x0081, B:38:0x0091), top: B:88:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011e A[Catch: Exception -> 0x01ab, TryCatch #0 {Exception -> 0x01ab, blocks: (B:7:0x0017, B:9:0x001e, B:39:0x00b8, B:43:0x00c5, B:46:0x00d5, B:76:0x0166, B:78:0x0173, B:47:0x00e7, B:49:0x00ed, B:51:0x00f3, B:53:0x00f9, B:55:0x0108, B:56:0x010c, B:58:0x0112, B:59:0x0116, B:61:0x011e, B:62:0x0122, B:63:0x012c, B:65:0x0130, B:67:0x0138, B:68:0x013c, B:70:0x014b, B:72:0x0151, B:74:0x015b, B:75:0x015f, B:10:0x0022, B:11:0x002a, B:13:0x0030, B:15:0x003c, B:17:0x0042, B:18:0x0046, B:20:0x004c, B:22:0x0052, B:23:0x0056, B:29:0x0063, B:31:0x0069, B:83:0x0183, B:36:0x0081, B:38:0x0091), top: B:88:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0130 A[Catch: Exception -> 0x01ab, TryCatch #0 {Exception -> 0x01ab, blocks: (B:7:0x0017, B:9:0x001e, B:39:0x00b8, B:43:0x00c5, B:46:0x00d5, B:76:0x0166, B:78:0x0173, B:47:0x00e7, B:49:0x00ed, B:51:0x00f3, B:53:0x00f9, B:55:0x0108, B:56:0x010c, B:58:0x0112, B:59:0x0116, B:61:0x011e, B:62:0x0122, B:63:0x012c, B:65:0x0130, B:67:0x0138, B:68:0x013c, B:70:0x014b, B:72:0x0151, B:74:0x015b, B:75:0x015f, B:10:0x0022, B:11:0x002a, B:13:0x0030, B:15:0x003c, B:17:0x0042, B:18:0x0046, B:20:0x004c, B:22:0x0052, B:23:0x0056, B:29:0x0063, B:31:0x0069, B:83:0x0183, B:36:0x0081, B:38:0x0091), top: B:88:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0173 A[Catch: Exception -> 0x01ab, TryCatch #0 {Exception -> 0x01ab, blocks: (B:7:0x0017, B:9:0x001e, B:39:0x00b8, B:43:0x00c5, B:46:0x00d5, B:76:0x0166, B:78:0x0173, B:47:0x00e7, B:49:0x00ed, B:51:0x00f3, B:53:0x00f9, B:55:0x0108, B:56:0x010c, B:58:0x0112, B:59:0x0116, B:61:0x011e, B:62:0x0122, B:63:0x012c, B:65:0x0130, B:67:0x0138, B:68:0x013c, B:70:0x014b, B:72:0x0151, B:74:0x015b, B:75:0x015f, B:10:0x0022, B:11:0x002a, B:13:0x0030, B:15:0x003c, B:17:0x0042, B:18:0x0046, B:20:0x004c, B:22:0x0052, B:23:0x0056, B:29:0x0063, B:31:0x0069, B:83:0x0183, B:36:0x0081, B:38:0x0091), top: B:88:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    @Override // X.C20914716m6, X.InterfaceC20991816yX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL(java.lang.String r26, long r27) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.component.MultiRTCBizComponent.LJJIL(java.lang.String, long):void");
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

    public final void LJIL(IAnchorLinkUser iAnchorLinkUser, boolean z, String reqSrc) {
        String simpleString;
        String simpleString2;
        IAnchorLinkMicIdInfoBridge iAnchorLinkMicIdInfoBridgeLIZIZ;
        boolean z2;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        C20914116m0 c20914116m0 = this.n;
        if (c20914116m0 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selectAnchorTargetStream useBackupStream=");
            sb.append(z);
            sb.append(", ");
            if (iAnchorLinkUser != null) {
                simpleString = iAnchorLinkUser.toSimpleString();
            } else {
                simpleString = null;
            }
            sb.append(simpleString);
            sb.append(' ');
            C21223317um.LIZJ(4, "ttlive_anchor_link_switch_stream", StringBuilderCache.release(sb), null);
            if (iAnchorLinkUser != null && (iAnchorLinkMicIdInfoBridgeLIZIZ = C267190ASk.LIZIZ(iAnchorLinkUser)) != null) {
                String mainLinkMicId = iAnchorLinkMicIdInfoBridgeLIZIZ.getMainLinkMicId();
                String str = "";
                if (mainLinkMicId == null) {
                    mainLinkMicId = "";
                }
                String backupLinkMicId = iAnchorLinkMicIdInfoBridgeLIZIZ.getBackupLinkMicId();
                if (backupLinkMicId != null) {
                    str = backupLinkMicId;
                }
                if (!c20914116m0.LIZ(mainLinkMicId) && !c20914116m0.LIZ(str)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                InterfaceC20923716nY interfaceC20923716nY = c20914116m0.LIZIZ;
                if (interfaceC20923716nY != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("selectStream_");
                    sb2.append(reqSrc);
                    interfaceC20923716nY.LLJJIJIL(mainLinkMicId, z, StringBuilderCache.release(sb2));
                }
                InterfaceC20923716nY interfaceC20923716nY2 = c20914116m0.LIZIZ;
                if (interfaceC20923716nY2 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("selectStream_");
                    sb3.append(reqSrc);
                    interfaceC20923716nY2.LLJJIJIL(str, !z, StringBuilderCache.release(sb3));
                }
                if (!z2) {
                    InterfaceC20923716nY interfaceC20923716nY3 = c20914116m0.LIZIZ;
                    if (interfaceC20923716nY3 != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("selectStream_");
                        sb4.append(reqSrc);
                        interfaceC20923716nY3.LJIIIZ(mainLinkMicId, z, StringBuilderCache.release(sb4));
                    }
                    InterfaceC20923716nY interfaceC20923716nY4 = c20914116m0.LIZIZ;
                    if (interfaceC20923716nY4 != null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("selectStream_");
                        sb5.append(reqSrc);
                        interfaceC20923716nY4.LJIIIZ(str, !z, StringBuilderCache.release(sb5));
                    }
                } else {
                    C21223317um.LIZJ(4, "ttlive_anchor_link_switch_stream", "do not unmute remote audio since manual mute", null);
                }
                C20939316q4 c20939316q4 = c20914116m0.LIZLLL;
                if (c20939316q4 != null) {
                    c20939316q4.LJJJ(iAnchorLinkMicIdInfoBridgeLIZIZ.toString(), iAnchorLinkUser.toSimpleString(), reqSrc, z, z2);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
            C20939316q4 c20939316q42 = c20914116m0.LIZLLL;
            if (c20939316q42 != null) {
                if (iAnchorLinkUser == null || (simpleString2 = iAnchorLinkUser.toSimpleString()) == null) {
                    simpleString2 = "null";
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(MiPushMessage.KEY_CONTENT, simpleString2);
                c20939316q42.LIZ(linkedHashMap);
                c20939316q42.LJJJJIZL("switch_anchor_stream_link_user_null", linkedHashMap);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.16lz] */
    public MultiRTCBizComponent(InterfaceC20900716jq context, C20899516je bizDataContext, InterfaceC20923716nY anchorRtcManager, C20951716s4 muteManager, MultiBizLifeControlComponent bizLifeControlComponent, InterfaceC1487320ohL revRoomService, C20971216vD streamMixManager, C20893216id linkContext, InterfaceC1641590siA messageManagerService, Function0 joinChannelOperation) {
        C20914116m0 c20914116m0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(anchorRtcManager, "anchorRtcManager");
        Intrinsics.checkNotNullParameter(muteManager, "muteManager");
        Intrinsics.checkNotNullParameter(bizLifeControlComponent, "bizLifeControlComponent");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(streamMixManager, "streamMixManager");
        Intrinsics.checkNotNullParameter(linkContext, "linkContext");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        Intrinsics.checkNotNullParameter(joinChannelOperation, "joinChannelOperation");
        this.a = context;
        this.b = bizDataContext;
        this.c = anchorRtcManager;
        this.d = muteManager;
        this.e = bizLifeControlComponent;
        this.f = revRoomService;
        this.g = streamMixManager;
        this.h = linkContext;
        this.i = messageManagerService;
        this.j = joinChannelOperation;
        this.k = "MultiRTCBizComponent";
        this.l = new CompositeDisposable();
        this.f6137m = new LinkedHashMap();
        if (!C0Q74.LIZ.LIZ()) {
            c20914116m0 = new C20914116m0(C20900316jm.LJJIIZ(this), anchorRtcManager, muteManager, C20900316jm.LJJJJI(this));
        } else {
            c20914116m0 = null;
        }
        this.n = c20914116m0;
        this.o = C20940616qH.LJFF();
        context.getChannelID();
        this.p = new C20937016ph(context, anchorRtcManager, context.LJJLJLI());
        this.q = new C20904216kP(context);
        this.r = new C20934316pG() { // from class: X.16lz
            /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void xd(int r10, com.bytedance.android.livesdk.link.model.ILinkerMessage r11, X.AbstractC20957716t2 r12) {
                /*
                    r9 = this;
                    java.lang.String r0 = "linkerMessage"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.Class<com.bytedance.android.livesdk.link.model.ILinkerMessage> r0 = com.bytedance.android.livesdk.link.model.ILinkerMessage.class
                    X.17yn r7 = r11.castTo(r0)
                    com.bytedance.android.livesdk.link.model.ILinkerMessage r7 = (com.bytedance.android.livesdk.link.model.ILinkerMessage) r7
                    com.bytedance.android.livesdk.link.model.ILinkerReplyContent r8 = r7.getReply()
                    r4 = 1
                    r6 = 0
                    if (r8 == 0) goto L9d
                    long r1 = r8.getReplyStatus()
                    int r0 = (int) r1
                    if (r0 != r4) goto L9d
                    com.bytedance.android.livesdk.link.model.IMultiChannelInfo r3 = r8.getMultiChannelInfo()
                    if (r3 == 0) goto L72
                    com.bytedance.android.live.revlink.link.biz.component.MultiRTCBizComponent r5 = r9.a
                    boolean r0 = r3.getUseMultiChannel()
                    if (r0 == 0) goto L72
                    java.util.Map r0 = r3.getChannelMap()
                    if (r0 == 0) goto L72
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    if (r0 != r4) goto L72
                    boolean r0 = r5.o
                    java.lang.String r4 = "onReceiveReply"
                    if (r0 != 0) goto L6d
                    X.16id r2 = r5.h
                    com.bytedance.android.livesdk.link.model.ILinkerReplyContent r0 = r7.getReply()
                    if (r0 == 0) goto L9b
                    com.bytedance.android.livesdk.link.model.IMultiChannelInfo r1 = r0.getMultiChannelInfo()
                L4a:
                    kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C20893216id.z
                    r2.bl1(r1, r6)
                    java.util.Map r3 = r3.getChannelMap()
                    if (r3 == 0) goto L64
                    X.16nY r2 = r5.c
                    X.16jq r0 = r5.a
                    long r0 = r0.getChannelID()
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    r2.LJJJ(r3, r4, r0)
                L64:
                    com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor r0 = r5.LJIIZILJ()
                    if (r0 == 0) goto L6d
                    r0.LJIIZILJ(r4)
                L6d:
                    X.16ph r0 = r5.p
                    r0.LIZIZ(r4)
                L72:
                    com.bytedance.android.live.revlink.link.biz.component.MultiRTCBizComponent r0 = r9.a
                    X.16id r0 = r0.h
                    X.04Zt r4 = r0.FY0()
                    long r2 = r8.getMatchType()
                    int r1 = (int) r2
                    r0 = 4
                    if (r1 == r0) goto L98
                    r0 = 11
                    if (r1 == r0) goto L95
                    r0 = 6
                    if (r1 == r0) goto L92
                    r0 = 7
                    if (r1 == r0) goto L95
                    java.lang.String r0 = "manual_nlink"
                L8e:
                    r4.setValue(r0)
                    return
                L92:
                    java.lang.String r0 = "random_npk"
                    goto L8e
                L95:
                    java.lang.String r0 = "random_individual"
                    goto L8e
                L98:
                    java.lang.String r0 = "random_nlink"
                    goto L8e
                L9b:
                    r1 = 0
                    goto L4a
                L9d:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20914016lz.xd(int, com.bytedance.android.livesdk.link.model.ILinkerMessage, X.16t2):void");
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void n0(C20987816xt params, IAnchorPermitData _permitData, long j, AbstractC20957716t2 abstractC20957716t2) {
                IMultiChannelInfo multiChannelInfo;
                Map<Long, String> channelMap;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(_permitData, "_permitData");
                super.n0(params, _permitData, j, abstractC20957716t2);
                IAnchorPermitData iAnchorPermitData = (IAnchorPermitData) _permitData.castTo(IAnchorPermitData.class);
                if (params.LIZJ == 1 && (multiChannelInfo = iAnchorPermitData.getMultiChannelInfo()) != null) {
                    MultiRTCBizComponent multiRTCBizComponent = this.a;
                    if (multiChannelInfo.getUseMultiChannel() && (channelMap = multiChannelInfo.getChannelMap()) != null && (!channelMap.isEmpty())) {
                        if (!multiRTCBizComponent.o) {
                            C20893216id c20893216id = multiRTCBizComponent.h;
                            IMultiChannelInfo multiChannelInfo2 = iAnchorPermitData.getMultiChannelInfo();
                            KProperty<Object>[] kPropertyArr = C20893216id.z;
                            c20893216id.bl1(multiChannelInfo2, false);
                            Map<Long, String> channelMap2 = multiChannelInfo.getChannelMap();
                            if (channelMap2 != null) {
                                multiRTCBizComponent.c.LJJJ(channelMap2, "permitSuccess", String.valueOf(multiRTCBizComponent.a.getChannelID()));
                            }
                            UnexpectedFrameMonitor unexpectedFrameMonitorLJIIZILJ = multiRTCBizComponent.LJIIZILJ();
                            if (unexpectedFrameMonitorLJIIZILJ != null) {
                                unexpectedFrameMonitorLJIIZILJ.LJIIZILJ("permitSuccess");
                            }
                        }
                        multiRTCBizComponent.p.LIZIZ("permitSuccess");
                    }
                }
            }
        };
    }
}
