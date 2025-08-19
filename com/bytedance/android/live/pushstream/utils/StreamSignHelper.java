package com.bytedance.android.live.pushstream.utils;

import X.C0E5W;
import X.C1925007Zd;
import X.C944660aa5;
import X.InterfaceC316340CLl;
import X.InterfaceC631680OjL;
import X.InterfaceC639450Ovs;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.live.util.LiveMsManagerImpl;
import com.ss.android.ugc.aweme.secapi.ISecApi;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class StreamSignHelper implements InterfaceC316340CLl {
    public IRoom LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public InterfaceC631680OjL LJFF;

    @Override // X.InterfaceC316340CLl
    public final void release() {
        this.LJFF = null;
        this.LIZ = null;
    }

    @Override // X.InterfaceC316340CLl
    public final void LIZ(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (interfaceC639450Ovs == null) {
            ALogger.e(this.LIZIZ, "addMetaData: null livestream, skip");
        } else {
            LIZLLL(this, interfaceC639450Ovs, null, 2);
        }
    }

    @Override // X.InterfaceC316340CLl
    public final void LIZIZ(LiveCore liveCore) {
        if (liveCore == null) {
            ALogger.e(this.LIZIZ, "addMetaData: null liveCore, skip");
        } else {
            LIZLLL(this, null, liveCore, 1);
        }
    }

    public StreamSignHelper(IRoom iRoom) {
        String idStr;
        this.LIZ = iRoom;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamSignHelper[");
        IRoom iRoom2 = this.LIZ;
        sb.append((iRoom2 == null || (idStr = iRoom2.getIdStr()) == null) ? "null" : idStr);
        sb.append(']');
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZJ = !C1925007Zd.LIZ.getValue().booleanValue();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(97));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(677));
        this.LJFF = ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).getMsManager();
    }

    public static final Map LJI(String str, Map map) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("frametype", String.valueOf(((LinkedHashMap) map).get("frametype"))), TuplesKt.to("signversion", "999"), TuplesKt.to("signinfo", str), TuplesKt.to("signValue", ""));
    }

    public final Map LJ(int i, String str) {
        String idString;
        String idStr;
        IBaseUser owner;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("aid", this.LJ.getValue());
        IRoom iRoom = this.LIZ;
        String str2 = "";
        if (iRoom == null || (owner = iRoom.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("uid", idString);
        linkedHashMap.put("did", this.LIZLLL.getValue());
        IRoom iRoom2 = this.LIZ;
        if (iRoom2 != null && (idStr = iRoom2.getIdStr()) != null) {
            str2 = idStr;
        }
        linkedHashMap.put("roomid", str2);
        linkedHashMap.put("frametype", String.valueOf(i));
        linkedHashMap.put("index", str);
        linkedHashMap.put("timestamp", String.valueOf(System.currentTimeMillis()));
        return linkedHashMap;
    }

    public final Map<String, String> LJFF(Map<String, String> map, InterfaceC631680OjL interfaceC631680OjL) {
        Map<String, String> mapFrameSign;
        String string2sign = GsonProtectorUtils.toJson(C0E5W.LIZJ, map);
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get signInfo: ");
        sb.append(string2sign);
        ALogger.i(str, StringBuilderCache.release(sb));
        if (interfaceC631680OjL == null) {
            ALogger.w(this.LIZIZ, "null msManager, return default");
            Intrinsics.checkNotNull(string2sign);
            return LJI(string2sign, map);
        }
        Intrinsics.checkNotNull(string2sign);
        Intrinsics.checkNotNullParameter(string2sign, "string2sign");
        ISecApi iSecApi = (ISecApi) ((LiveMsManagerImpl) interfaceC631680OjL).LIZ.getValue();
        if (iSecApi != null && (mapFrameSign = iSecApi.frameSign(string2sign, 2)) != null && !mapFrameSign.isEmpty()) {
            return mapFrameSign;
        }
        ALogger.w(this.LIZIZ, "null signResult, return default");
        return LJI(string2sign, map);
    }

    @Override // X.InterfaceC316340CLl
    public final void LIZJ(InterfaceC639450Ovs interfaceC639450Ovs, String signIndex) {
        Intrinsics.checkNotNullParameter(signIndex, "signIndex");
        if (interfaceC639450Ovs == null) {
            ALogger.e(this.LIZIZ, "doSignField: null livestream, skip");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doSignField: start do signField for index[");
        sb.append(signIndex);
        sb.append("], liveStream:");
        sb.append(Integer.valueOf(interfaceC639450Ovs.hashCode()));
        sb.append(", liveCore:");
        sb.append((Object) "null");
        ALogger.i(str, StringBuilderCache.release(sb));
        Map<String, String> mapLJFF = LJFF(LJ(2, signIndex), this.LJFF);
        String str2 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doSignField : get singResult from frameSign:");
        sb2.append(mapLJFF);
        ALogger.i(str2, StringBuilderCache.release(sb2));
        int iF = interfaceC639450Ovs.F(new JSONObject(mapLJFF));
        String str3 = this.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("do signField for index[");
        sb3.append(signIndex);
        sb3.append("] success, add SEI result: ");
        sb3.append(iF);
        sb3.append(", cost: ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb3.append("ms");
        ALogger.i(str3, StringBuilderCache.release(sb3));
        if (this.LIZJ) {
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_STREAM_ON_INFO_CODE, null, null, null);
            c944660aa5LIZJ.LJIILIIL(0);
            c944660aa5LIZJ.LIZJ("10");
            c944660aa5LIZJ.LJIIIIZZ("V3 SEI", "status_msg");
            c944660aa5LIZJ.LJIIIIZZ(Integer.valueOf(iF), "seiResult");
            c944660aa5LIZJ.LJIIIIZZ(signIndex, "index");
            c944660aa5LIZJ.LJIIIIZZ(mapLJFF.toString(), "signResult");
            c944660aa5LIZJ.LIZ().LIZ();
        }
    }

    public static void LIZLLL(StreamSignHelper streamSignHelper, InterfaceC639450Ovs interfaceC639450Ovs, LiveCore liveCore, int i) {
        Object objValueOf;
        if ((i & 1) != 0) {
            interfaceC639450Ovs = null;
        }
        if ((i & 2) != 0) {
            liveCore = null;
        }
        String str = streamSignHelper.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addUserMetaData: start do addUserMetaData. liveStream:");
        Object objValueOf2 = "null";
        if (interfaceC639450Ovs == null) {
            objValueOf = "null";
        } else {
            objValueOf = Integer.valueOf(interfaceC639450Ovs.hashCode());
        }
        sb.append(objValueOf);
        sb.append(", liveCore:");
        if (liveCore != null) {
            objValueOf2 = Integer.valueOf(liveCore.hashCode());
        }
        sb.append(objValueOf2);
        ALogger.i(str, StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, String> mapLJFF = streamSignHelper.LJFF(streamSignHelper.LJ(1, "0"), streamSignHelper.LJFF);
        String str2 = streamSignHelper.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addMetaData: get singResult from frameSign:");
        sb2.append(mapLJFF);
        ALogger.i(str2, StringBuilderCache.release(sb2));
        String json = GsonProtectorUtils.toJson(C0E5W.LIZJ, mapLJFF);
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.R(json);
        }
        if (liveCore != null) {
            liveCore.addUserMetaData("signResult", json, 1);
        }
        String str3 = streamSignHelper.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("addMetaData complete cost:");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        ALogger.i(str3, StringBuilderCache.release(sb3));
        if (streamSignHelper.LIZJ) {
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_STREAM_ON_INFO_CODE, null, null, null);
            c944660aa5LIZJ.LJIILIIL(0);
            c944660aa5LIZJ.LIZJ("10");
            c944660aa5LIZJ.LJIIIIZZ("V3 MetaData", "status_msg");
            c944660aa5LIZJ.LJIIIIZZ(mapLJFF.toString(), "signResult");
            c944660aa5LIZJ.LIZ().LIZ();
        }
    }
}
