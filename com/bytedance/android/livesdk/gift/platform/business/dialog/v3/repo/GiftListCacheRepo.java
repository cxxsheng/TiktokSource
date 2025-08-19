package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo;

import X.C07VH;
import X.C1486800ogV;
import X.C1643570slM;
import X.C1646440spz;
import X.InterfaceC1610706Cg;
import X.InterfaceC1643320skx;
import X.InterfaceC21227017vN;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftListCacheRepo implements C07VH, InterfaceC1610706Cg, InterfaceC21227017vN {
    public boolean b;
    public final Gson a = GsonHelper.get();
    public final HashSet<Integer> c = new HashSet<>();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(138));

    @Override // X.InterfaceC21227017vN
    public final String LIZ() {
        return "";
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final void LJIIIZ() {
        GiftManagerKt.LIZ.getClass();
        if (GiftManagerKt.LJJII()) {
            return;
        }
        if (C1646440spz.LJIIIIZZ().LIZLLL() == 2) {
            if (!this.b) {
                this.b = true;
                Single.create(new SingleOnSubscribe() { // from class: X.0sJp
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<Map<Integer, C1643570slM>> singleEmitter) throws NumberFormatException {
                        Intrinsics.checkNotNullParameter(singleEmitter, "singleEmitter");
                        HashSet<String> hashSetLJIIJ = C1649330sue.LJIIJ();
                        HashMap map = new HashMap(4);
                        Iterator<String> it = hashSetLJIIJ.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            String next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            int i = Integer.parseInt(next);
                            this.LIZ.getClass();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("gift_list_response_v2_");
                            sb.append(i);
                            String str = (String) new PluginProperty(StringBuilderCache.release(sb), "").LIZ();
                            if (!StringUtils.isEmpty(str)) {
                                C1643570slM c1643570slM = new C1643570slM();
                                try {
                                    c1643570slM.LIZJ = CollectionsKt__CollectionsJVMKt.listOf((IGiftPage) this.LIZ.a.fromJson(str, IGiftPage.class));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.rep3.GiftListCacheRepo$loadLocalV2$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                map.put(Integer.valueOf(i), c1643570slM);
                            }
                        }
                        singleEmitter.onSuccess(map);
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 327), 194), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 328), 194));
                return;
            }
            return;
        }
        if (C1646440spz.LJIIIIZZ().LIZLLL() != 3 || this.b) {
            return;
        }
        this.b = true;
        Single.create(new SingleOnSubscribe() { // from class: X.0sJo
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Map<Integer, C1643570slM>> singleEmitter) throws NumberFormatException {
                Intrinsics.checkNotNullParameter(singleEmitter, "singleEmitter");
                HashSet<String> hashSetLJIIJ = C1649330sue.LJIIJ();
                HashMap map = new HashMap();
                Iterator<String> it = hashSetLJIIJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    String next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    int i = Integer.parseInt(next);
                    this.LIZ.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("gift_list_response_v3_");
                    sb.append(i);
                    String str = (String) new PluginProperty(StringBuilderCache.release(sb), "").LIZ();
                    if (!StringUtils.isEmpty(str)) {
                        try {
                            C1643570slM c1643570slM = (C1643570slM) this.LIZ.a.fromJson(str, C1643570slM.class);
                            if (c1643570slM != null) {
                                map.put(Integer.valueOf(i), c1643570slM);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.rep3.GiftListCacheRepo$loadLocalV3$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
                singleEmitter.onSuccess(map);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 329), 194), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 330), 194));
    }

    public final void LIZLLL(Map<Integer, ? extends C1643570slM> map) {
        if (map != null && !map.isEmpty()) {
            IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
            if (((Boolean) this.d.getValue()).booleanValue() && iRoomLJIIIIZZ != null) {
                int roomLayout = iRoomLJIIIIZZ.getRoomLayout();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<Integer, ? extends C1643570slM> entry : map.entrySet()) {
                    if (entry.getKey().intValue() == roomLayout) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                map = linkedHashMap;
            }
            ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).e0(map);
        }
    }
}
