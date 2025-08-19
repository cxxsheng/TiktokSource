package com.bytedance.android.live.revlink.impl.multianchor.connect;

import X.AbstractC1443570nYm;
import X.C0Q60;
import X.C1486800ogV;
import X.C15979067i;
import X.C20876816fz;
import X.C20881316gi;
import X.C20899216jb;
import X.C20899316jc;
import X.C20901916k2;
import X.C20914716m6;
import X.C20932216ov;
import X.C20936416pb;
import X.C20937016ph;
import X.C20937516pm;
import X.C20940616qH;
import X.C20982016wx;
import X.C20986916xk;
import X.C20987116xm;
import X.C20991216yR;
import X.C20991416yT;
import X.C20991716yW;
import X.C21223317um;
import X.C2481609hD;
import X.C785470Uko;
import X.InterfaceC1162704Zy;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1641580si9;
import X.InterfaceC20862716di;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20920216mz;
import X.InterfaceC20923716nY;
import X.InterfaceC20938316pu;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS23S2100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS65S1100000_43;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfoKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class UnexpectedFrameMonitor extends C20899216jb {
    public static final C20876816fz p = new C20876816fz();
    public static final ReadOnlyProperty<Object, Long> q;
    public static final ReadOnlyProperty<Object, Long> r;
    public static final ReadOnlyProperty<Object, Long> s;
    public final InterfaceC20923716nY e;
    public final InterfaceC1641580si9 f;
    public final CompositeDisposable g;
    public Disposable h;
    public Disposable i;
    public Disposable j;
    public C20937016ph k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public IPreRtcInfo f6087m;
    public final AObjectS180S0100000_43 n;
    public final C20932216ov o;

    public final Map<Long, IPreRTCLinkUserInfo> LJIILIIL() {
        C20937516pm c20937516pmLLLLLZ;
        InterfaceC1162704Zy<Map<Long, IPreRTCLinkUserInfo>> interfaceC1162704ZyAl1;
        Map<Long, IPreRTCLinkUserInfo> value;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20937516pmLLLLLZ = interfaceC20901816k1LJIIJ.LLLLLZ()) != null && (interfaceC1162704ZyAl1 = c20937516pmLLLLLZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            return value;
        }
        IPreRtcInfo iPreRtcInfo = this.f6087m;
        if (iPreRtcInfo == null) {
            return null;
        }
        return iPreRtcInfo.getPreRtcUserInfo();
    }

    public final void LIZIZ() {
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ;
        C20937516pm c20937516pmLLLLLZ;
        InterfaceC1162704Zy<C785470Uko> interfaceC1162704ZyBl1;
        Observable<AbstractC1443570nYm<C785470Uko>> observableOnValueChanged;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        MutableLiveData mutableLiveDataCg;
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
        if (interfaceC20920216mzLIZ != null && (mutableLiveDataCg = interfaceC20920216mzLIZ.Cg()) != null) {
            mutableLiveDataCg.observeForever(this.n);
        }
        InterfaceC1641580si9 interfaceC1641580si9 = this.f;
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1641580si9.i91(C2481609hD.LIZJ, false, null);
            if (observableI91 != null && (disposableSubscribe2 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new UnexpectedFrameMonitor$attach$1(this), 965))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.g);
            }
        }
        if (this.l && (interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ()) != null && (c20937516pmLLLLLZ = interfaceC20901816k1LJIIJ.LLLLLZ()) != null && (interfaceC1162704ZyBl1 = c20937516pmLLLLLZ.bl1()) != null && (observableOnValueChanged = interfaceC1162704ZyBl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 562), 968))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.g);
        }
    }

    static {
        Class cls = Long.TYPE;
        C0Q60 c0q60 = new C0Q60("live_multi_link_missing_frame_check_time", 10L, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        KProperty<?>[] kPropertyArr = C20876816fz.LIZ;
        q = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_multi_link_illegal_frame_check_time", 10L, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        r = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_multi_link_waiting_frame_check_time", 20L, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        s = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
    }

    public final void LJIILL(ILinkerMessage linkerMessage) {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        ILinkerReplyContent reply = linkerMessage.getReply();
        if (reply != null && !C20982016wx.LIZIZ() && ((int) reply.getReplyStatus()) == 1 && linkerMessage.getMType() == 5 && linkerMessage.getScene() == 1 && reply.getSwitchToScene() == 7) {
            LJIJI(reply.getPreRtcInfo());
        }
    }

    public final void LJIJI(IPreRtcInfo iPreRtcInfo) {
        long version;
        if (iPreRtcInfo == null) {
            return;
        }
        IPreRtcInfo iPreRtcInfo2 = this.f6087m;
        if (iPreRtcInfo2 != null) {
            version = iPreRtcInfo2.getVersion();
        } else {
            version = -1;
        }
        if (version >= iPreRtcInfo.getVersion()) {
            return;
        }
        this.f6087m = iPreRtcInfo;
        if (!this.l) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update preRtcInfo: ");
            sb.append(IPreRtcInfoKt.simpleString(iPreRtcInfo));
            C21223317um.LIZ("ttlive_anchor_link_frame", StringBuilderCache.release(sb));
        }
    }

    public final void LJIIZILJ(String reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        if (Intrinsics.areEqual(reqSrc, "getCrossRoomRtcInfo")) {
            return;
        }
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        C20876816fz c20876816fz = p;
        c20876816fz.getClass();
        this.h = Observable.timer(q.getValue(c20876816fz, C20876816fz.LIZ[0]).longValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS65S1100000_43(this, reqSrc, 19), 976));
    }

    public final void LJIILJJIL(C20986916xk params, ILinkInviteResult _inviteResult) {
        InterfaceC20938316pu interfaceC20938316puLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(_inviteResult, "_inviteResult");
        ILinkInviteResult iLinkInviteResult = (ILinkInviteResult) _inviteResult.castTo(ILinkInviteResult.class);
        if (params.LIZ()) {
            return;
        }
        if (!C20982016wx.LIZJ() && (interfaceC20938316puLIZIZ = C20901916k2.LIZIZ()) != null && interfaceC20938316puLIZIZ.S1()) {
            return;
        }
        LJIJI(iLinkInviteResult.getPreRtcInfo());
    }

    public final void LJIILLIIL(C20987116xm params, ILinkReplyResult replyResult) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        if (!params.LJIIIZ.LJFF && !C20982016wx.LIZIZ() && params.LJ == 1 && params.LIZ == 1 && replyResult.getSwitchToScene() == 7) {
            LJIJI(replyResult.getPreRtcInfo());
        }
    }

    public final void LJIJ(String str, String str2) {
        Collection<IPreRTCLinkUserInfo> collectionValues;
        Object next;
        if (str == null) {
            return;
        }
        Map<Long, IPreRTCLinkUserInfo> mapLJIILIIL = LJIILIIL();
        if (mapLJIILIIL != null && (collectionValues = mapLJIILIIL.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((IPreRTCLinkUserInfo) next).getLinkmicIdStr(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IPreRTCLinkUserInfo iPreRTCLinkUserInfo = (IPreRTCLinkUserInfo) next;
            if (iPreRTCLinkUserInfo != null) {
                if (!C20940616qH.LIZLLL(iPreRTCLinkUserInfo)) {
                    Disposable disposable = this.j;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    C20876816fz c20876816fz = p;
                    c20876816fz.getClass();
                    this.j = Observable.timer(s.getValue(c20876816fz, C20876816fz.LIZ[2]).longValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS23S2100000_43(this, str, str2, 7), 974));
                    return;
                }
                return;
            }
        }
        Disposable disposable2 = this.i;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C20876816fz c20876816fz2 = p;
        c20876816fz2.getClass();
        this.i = Observable.timer(r.getValue(c20876816fz2, C20876816fz.LIZ[1]).longValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS23S2100000_43(this, str, str2, 6), 970));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("received frame ");
        sb.append(str);
        sb.append(" not in preRtcUser, start timer check");
        C21223317um.LJ("ttlive_anchor_link_frame", StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.16ov] */
    public UnexpectedFrameMonitor(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1) {
        C20991216yR c20991216yRLJLJLJ;
        super(interfaceC20896516jA, interfaceC1487320ohL, interfaceC20901816k1);
        InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
        if (interfaceC20862716diLIZLLL != null) {
            c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ();
        } else {
            c20991216yRLJLJLJ = null;
        }
        this.e = c20991216yRLJLJLJ;
        InterfaceC15980067j.LJJLIL.getClass();
        this.f = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.g = new CompositeDisposable();
        this.l = C20940616qH.LJFF();
        this.n = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 158);
        this.o = new C20914716m6() { // from class: X.16ov
            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJIJI(String str, TextureView textureView, int i, int i2) {
                this.a.LJIJ(str, "firstFrameRender");
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
                this.a.LJIJ(str, "firstFrameRender");
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LLLZLL(String str, C20993716yq c20993716yq, int i, int i2) {
                this.a.LJIJ(str, "firstFrameRender");
            }
        };
    }

    public final void LJIIL(int i, String str, String str2) {
        List<C20991716yW> listEmptyList;
        String strSimpleString;
        Pair pair;
        Collection<IPreRTCLinkUserInfo> collectionValues;
        C20991416yT c20991416yTLJJIFFI;
        InterfaceC20923716nY interfaceC20923716nY = this.e;
        if (interfaceC20923716nY == null || (c20991416yTLJJIFFI = interfaceC20923716nY.LJJIFFI()) == null || (listEmptyList = c20991416yTLJJIFFI.LJIIIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listEmptyList.iterator();
        while (true) {
            strSimpleString = null;
            Object obj = null;
            iPreRTCLinkUserInfo = null;
            IPreRTCLinkUserInfo iPreRTCLinkUserInfo = null;
            if (!it.hasNext()) {
                break;
            }
            C20991716yW c20991716yW = (C20991716yW) it.next();
            Map<Long, IPreRTCLinkUserInfo> mapLJIILIIL = LJIILIIL();
            if (mapLJIILIIL != null && (collectionValues = mapLJIILIIL.values()) != null) {
                Iterator<T> it2 = collectionValues.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.areEqual(((IPreRTCLinkUserInfo) next).getLinkmicIdStr(), c20991716yW.LIZ)) {
                        obj = next;
                        break;
                    }
                }
                iPreRTCLinkUserInfo = (IPreRTCLinkUserInfo) obj;
            }
            if (i == 1) {
                if (iPreRTCLinkUserInfo == null) {
                    arrayList.add(c20991716yW.LIZ);
                }
            } else if (i == 2 && iPreRTCLinkUserInfo != null && !C20940616qH.LIZLLL(iPreRTCLinkUserInfo)) {
                arrayList.add(c20991716yW.LIZ);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check received frame link_id=");
        sb.append(str);
        sb.append(", checkType=");
        sb.append(i);
        sb.append(", source=");
        sb.append(str2);
        sb.append(", unexpectedFrames=");
        sb.append(arrayList);
        C21223317um.LIZ("ttlive_anchor_link_frame", StringBuilderCache.release(sb));
        if (arrayList.isEmpty()) {
            return;
        }
        if (this.l) {
            if (i == 1) {
                pair = TuplesKt.to(4, "unexpected_illegal_frame");
            } else {
                pair = TuplesKt.to(5, "unexpected_waiting_frame");
            }
            int iIntValue = ((Number) pair.getFirst()).intValue();
            String str3 = (String) pair.getSecond();
            C20937016ph c20937016ph = this.k;
            if (c20937016ph != null) {
                c20937016ph.LIZ(iIntValue, str3, str3);
            }
        }
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZIZ(jSONObject, "check_type", i);
        C20881316gi.LIZLLL(jSONObject, "frame_uids", arrayList.toString());
        C20881316gi.LIZIZ(jSONObject, "frame_count", arrayList.size());
        C20881316gi.LIZLLL(jSONObject, "business_api_name", "unexpected_more_frame");
        C20881316gi.LIZLLL(jSONObject, "source", str2);
        if (!this.l) {
            IPreRtcInfo iPreRtcInfo = this.f6087m;
            if (iPreRtcInfo != null) {
                strSimpleString = IPreRtcInfoKt.simpleString(iPreRtcInfo);
            }
            C20881316gi.LIZLLL(jSONObject, "pre_rtc_info", strSimpleString);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (C20936416pb.LIZ((String) next2)) {
                arrayList2.add(next2);
            }
        }
        if (!arrayList2.isEmpty()) {
            p.getClass();
            C20876816fz.LIZ(i, "main_backup_stream_frame", str2, jSONObject);
            return;
        }
        p.getClass();
        C20876816fz.LIZ(i, "unexpected_more_frame", str2, jSONObject);
        C20899316jc c20899316jcLJJJLL = C20901916k2.LJJJLL();
        if (c20899316jcLJJJLL != null) {
            C20899316jc.LJI(c20899316jcLJJJLL, "unexpected_more_frame", arrayList.size(), null, 0, 0, String.valueOf(i), str2, null, 156);
        }
    }
}
