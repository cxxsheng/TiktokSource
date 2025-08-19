package com.bytedance.android.live.profit.vip;

import X.C07VH;
import X.C1486800ogV;
import X.C1576910r1q;
import X.C1584160rDX;
import X.C1616870s4I;
import X.C1635640sYZ;
import X.C1643170ski;
import X.C1649420sun;
import X.C17HY;
import X.C183P;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1486810ogW;
import X.InterfaceC1576830r1i;
import X.InterfaceC1605870rmY;
import X.InterfaceC1642330sjM;
import X.InterfaceC1702306eo;
import X.InterfaceC1702506eq;
import Y.AFunctionS464S0100000_32;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.DataContextExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.chatroom.model.IChatResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class VipContextService implements C07VH, InterfaceC1576830r1i {
    public final InterfaceC1605870rmY a;
    public final VipScope b;
    public final VipRepository c;
    public final C1635640sYZ d;
    public final InterfaceC1642330sjM e;
    public C1616870s4I f;
    public Disposable g;

    @Override // X.C07VH
    public final void onStop() {
        this.g.dispose();
    }

    @Override // X.InterfaceC1576830r1i
    public final InterfaceC1162204Zt<Boolean> Ib1() {
        C1616870s4I c1616870s4I = this.f;
        if (c1616870s4I == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c1616870s4I = null;
        }
        return (InterfaceC1162204Zt) c1616870s4I.e.LIZ(c1616870s4I, C1616870s4I.h[3]);
    }

    @Override // X.InterfaceC1576830r1i
    public final InterfaceC1162204Zt<Boolean> QH0() {
        C1616870s4I c1616870s4I = this.f;
        if (c1616870s4I == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c1616870s4I = null;
        }
        return (InterfaceC1162204Zt) c1616870s4I.c.LIZ(c1616870s4I, C1616870s4I.h[1]);
    }

    @Override // X.InterfaceC1576830r1i
    public final InterfaceC1162204Zt<Boolean> iN0() {
        C1616870s4I c1616870s4I = this.f;
        if (c1616870s4I == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c1616870s4I = null;
        }
        return (InterfaceC1162204Zt) c1616870s4I.d.LIZ(c1616870s4I, C1616870s4I.h[2]);
    }

    @Override // X.InterfaceC1576830r1i
    public final InterfaceC1702306eo<Boolean> isAnchor() {
        C1616870s4I c1616870s4I = this.f;
        if (c1616870s4I == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c1616870s4I = null;
        }
        return (InterfaceC1702306eo) c1616870s4I.b.LIZ(c1616870s4I, C1616870s4I.h[0]);
    }

    @Override // X.InterfaceC1576830r1i
    public final InterfaceC1162204Zt<? extends C1584160rDX> sQ0() {
        C1616870s4I c1616870s4I = this.f;
        if (c1616870s4I == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c1616870s4I = null;
        }
        return (InterfaceC1162204Zt) c1616870s4I.g.LIZ(c1616870s4I, C1616870s4I.h[5]);
    }

    @Override // X.InterfaceC1576830r1i
    public final InterfaceC1702306eo<Boolean> sh0() {
        C1616870s4I c1616870s4I = this.f;
        if (c1616870s4I == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c1616870s4I = null;
        }
        return (InterfaceC1702306eo) c1616870s4I.f.LIZ(c1616870s4I, C1616870s4I.h[4]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1576830r1i
    public final C1576910r1q Xl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.e.k6().getAnchorId());
        sb.append(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
        String strRelease = StringBuilderCache.release(sb);
        HashMap map = (HashMap) C1649420sun.LIZIZ.getValue(null, C1649420sun.LIZ[0]);
        if (!map.containsKey(strRelease)) {
            return null;
        }
        return (C1576910r1q) map.get(strRelease);
    }

    @Override // X.C07VH
    public final void onStart() {
        Map<String, String> mapEmptyMap;
        boolean zAreEqual;
        Pair pairLIZ = C183P.LIZ(AFLambdaS330S0000000_32.get$arr$(23));
        C1616870s4I c1616870s4I = (C1616870s4I) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        this.f = c1616870s4I;
        this.g = disposable;
        C951570alE c951570alE = c1616870s4I.b;
        KProperty<?>[] kPropertyArr = C1616870s4I.h;
        ((InterfaceC1702506eq) c951570alE.LIZ(c1616870s4I, kPropertyArr[0])).LIZLLL(Boolean.valueOf(this.e.isAnchor()));
        InterfaceC1702506eq interfaceC1702506eq = (InterfaceC1702506eq) c1616870s4I.f.LIZ(c1616870s4I, kPropertyArr[4]);
        IMainRoom iMainRoom = (IMainRoom) this.e.k6().castToOrNull(IMainRoom.class);
        if (((iMainRoom != null && (mapEmptyMap = iMainRoom.getAnchorAbMap()) != null) || (mapEmptyMap = MapsKt__MapsKt.emptyMap()) != null) && mapEmptyMap.containsKey("live_vip_badge_separate")) {
            zAreEqual = Intrinsics.areEqual(mapEmptyMap.get("live_vip_badge_separate"), ProfileManager.VERSION);
        } else {
            zAreEqual = true;
        }
        interfaceC1702506eq.LIZLLL(Boolean.valueOf(zAreEqual));
        DataContextExtensionsKt.LIZ(this.c.l, (InterfaceC1162204Zt) c1616870s4I.g.LIZ(c1616870s4I, kPropertyArr[5]));
        this.a.LIZJ(this.b, InterfaceC1576830r1i.class);
    }

    @Override // X.InterfaceC1576830r1i
    public final void lf0(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C1635640sYZ c1635640sYZ = this.d;
        c1635640sYZ.getClass();
        c1635640sYZ.b.LIZ(source);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1576830r1i
    public final void DP0(C1576910r1q cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.e.k6().getAnchorId());
        sb.append(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
        ((HashMap) C1649420sun.LIZIZ.getValue(null, C1649420sun.LIZ[0])).put(StringBuilderCache.release(sb), cache);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1576830r1i
    public final Single WQ0(int i, long j, Map args) throws JSONException {
        Intrinsics.checkNotNullParameter(args, "args");
        C1635640sYZ c1635640sYZ = this.d;
        c1635640sYZ.getClass();
        VipRepository vipRepository = c1635640sYZ.b;
        vipRepository.getClass();
        int i2 = 1;
        HashMap map = new HashMap(MapsKt__MapsKt.mapOf(TuplesKt.to("room_id", String.valueOf(vipRepository.h)), TuplesKt.to("emoji_id", String.valueOf(j)), TuplesKt.to("type", String.valueOf(i))));
        long cameraId = vipRepository.d.getCameraId();
        if (cameraId > 0) {
            map.put("camera_id", String.valueOf(cameraId));
        }
        if (vipRepository.d.PX0()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Pair<Long, Long> pairQ9 = vipRepository.c.getRoomContext().q9();
            long jLongValue = pairQ9.getFirst().longValue() + (jCurrentTimeMillis - pairQ9.getSecond().longValue());
            long episodeId = vipRepository.d.getEpisodeId();
            if (vipRepository.d.AE()) {
                i2 = 2;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episode_id", episodeId);
            jSONObject.put("stage", i2);
            map.put("flow_time", String.valueOf(jLongValue));
            map.put("episode_info_str", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            c1643170ski.LJ.put(key, value);
        }
        Single map2 = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/room/chat/", TypesJVMKt.getJavaType(Reflection.typeOf(IChatResult.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).singleOrError().map(new AFunctionS464S0100000_32((Function1) AFLambdaS357S0000000_5.get$arr$(35), 4));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return RxUtilKt.LJFF(map2);
    }

    public VipContextService(InterfaceC1605870rmY inst, VipScope myScope, VipRepository repository, C1635640sYZ dataService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(myScope, "myScope");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(dataService, "dataService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = inst;
        this.b = myScope;
        this.c = repository;
        this.d = dataService;
        this.e = roomDataService;
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.g = emptyDisposable;
    }
}
