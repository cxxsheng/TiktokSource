package com.bytedance.android.livesdk.dynamicstrategy.impl.state.cloud;

import O.O;
import X.C12XH;
import X.C1619810s92;
import X.C1619860s97;
import X.C1619870s98;
import X.C1619930s9E;
import X.C1620030s9O;
import X.C1621630sBy;
import Y.AConsumerS119S0100000_32;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.dynamicstrategy.impl.source.DynamicStrategyApi;
import com.bytedance.android.livesdk.dynamicstrategy.impl.state.cloud.CloudFactorStore;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CloudFactorStore {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile String LIZJ = "";
    public static volatile List<? extends C1619810s92> LIZLLL = CollectionsKt__CollectionsKt.emptyList();
    public static final Map<String, C1619810s92> LJ = new LinkedHashMap();

    public static List LIZ() {
        if (!LIZ) {
            LIZIZ();
        }
        if (LJ.isEmpty()) {
            return new ArrayList(LIZLLL);
        }
        ArrayList arrayList = new ArrayList();
        for (C1619810s92 c1619810s92 : LIZLLL) {
            if (!LJ.containsKey(c1619810s92.LIZ)) {
                arrayList.add(c1619810s92);
            }
        }
        arrayList.addAll(((LinkedHashMap) LJ).values());
        return arrayList;
    }

    public static void LIZJ() {
        if (!LIZ) {
            LIZIZ();
        }
        Boolean value = C1619930s9E.LIZ.getValue();
        C1620030s9O.LIZ("CloudFactorStore onColdStart");
        DynamicStrategyApi dynamicStrategyApi = (DynamicStrategyApi) LiveClient.get().getService(DynamicStrategyApi.class);
        String str = LIZJ;
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new CloudFactorStore$getRequestTag$1()).second;
        if (str2 == null) {
            str2 = "";
        }
        Intrinsics.checkNotNull(value);
        dynamicStrategyApi.getFeature(1, str, "", str2, value.booleanValue()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(value, 270), 176), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(112), 176));
    }

    public static void LIZLLL() {
        if (!LIZ) {
            LIZIZ();
        }
        Boolean value = C1619930s9E.LIZ.getValue();
        C1620030s9O.LIZ("CloudFactorStore onLoginChanged");
        DynamicStrategyApi dynamicStrategyApi = (DynamicStrategyApi) LiveClient.get().getService(DynamicStrategyApi.class);
        String str = LIZJ;
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new CloudFactorStore$getRequestTag$1()).second;
        if (str2 == null) {
            str2 = "";
        }
        Intrinsics.checkNotNull(value);
        dynamicStrategyApi.getFeature(4, str, "", str2, value.booleanValue()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(value, 271), 176), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(113), 176));
    }

    public static void LIZIZ() {
        C1619860s97 c1619860s97;
        if (LIZ) {
            return;
        }
        C1620030s9O.LIZ("CloudFactorStore init");
        if (C1619930s9E.LIZ.getValue().booleanValue()) {
            if (LIZIZ) {
                return;
            }
            LIZIZ = true;
            Observable.create(new ObservableOnSubscribe() { // from class: X.0s96
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<C1619860s97> emitter) {
                    C1619860s97 c1619860s972;
                    C1619870s98 c1619870s98;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    try {
                        c1619870s98 = (C1619870s98) GsonHelper.get().fromJson(SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "live_dynamic_cloud_state_pb").LJII("cloud_state_data_pb", "{}"), C1619870s98.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.dyn1.im.sta3.clo3.clo34", "pbToStateData", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (c1619870s98 != null) {
                        c1619860s972 = new C1619860s97(c1619870s98.LIZIZ(), CloudFactorStore.LJ(c1619870s98.LIZ()));
                        emitter.onNext(c1619860s972);
                        emitter.onComplete();
                    } else {
                        Result.m1866constructorimpl(null);
                        c1619860s972 = new C1619860s97("", CollectionsKt__CollectionsKt.emptyList());
                        emitter.onNext(c1619860s972);
                        emitter.onComplete();
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(111), 176), new AConsumerS119S0100000_32((Function1) AFLambdaS377S0000000_19.get$arr$(78), 176));
            return;
        }
        try {
            c1619860s97 = (C1619860s97) GsonHelper.get().fromJson(SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "live_dynamic_cloud_state").LJII("cloud_state_data", "{}"), C1619860s97.class);
            if (c1619860s97 == null) {
                c1619860s97 = new C1619860s97("", CollectionsKt__CollectionsKt.emptyList());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dyn1.im.sta3.clo3.clo34", "tsta1d", "java/lang/Exception", ProfileManager.VERSION);
            c1619860s97 = new C1619860s97("", CollectionsKt__CollectionsKt.emptyList());
        }
        LIZJ = c1619860s97.LIZIZ();
        List<C1619810s92> listLIZ = c1619860s97.LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZLLL = listLIZ;
        LIZ = true;
    }

    public static List LJ(List list) {
        if (list != null) {
            IProtoDecoder protoDecoder = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getProtoDecoder(C1619810s92.class);
            ArrayList arrayList = new ArrayList();
            ProtoReader protoReader = new ProtoReader();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                protoReader.setup(new C12XH((byte[]) it.next()), r0.length);
                Object objDecode = protoDecoder.decode(protoReader);
                Intrinsics.checkNotNullExpressionValue(objDecode, "decode(...)");
                arrayList.add(objDecode);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static void LJI(String str, List list) {
        String json;
        if (!LIZ) {
            LIZIZ();
        }
        LIZLLL = LJ(list);
        LIZJ = str;
        SharedPrefHelper sharedPrefHelperLIZJ = SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "live_dynamic_cloud_state_pb");
        try {
            json = GsonHelper.get().toJson(new C1619870s98(str, list));
            Intrinsics.checkNotNull(json);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dyn1.im.sta3.clo3.clo34", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            json = "";
        }
        sharedPrefHelperLIZJ.LJIIIZ(json, "cloud_state_data_pb");
        sharedPrefHelperLIZJ.LIZ();
        SharedPrefHelper sharedPrefHelperLIZJ2 = SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "live_dynamic_cloud_state");
        sharedPrefHelperLIZJ2.LJIIIZ("{}", "cloud_state_data");
        sharedPrefHelperLIZJ2.LIZ();
    }

    public static void LJFF(String str, List list) {
        List listEmptyList;
        String json;
        if (!LIZ) {
            LIZIZ();
        }
        if (list == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = list;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1619810s92) it.next()).LIZ);
        }
        C1620030s9O.LIZ(O.C("fetch global features: ", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList)));
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZLLL = list;
        LIZJ = str;
        SharedPrefHelper sharedPrefHelperLIZJ = SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "live_dynamic_cloud_state");
        try {
            json = GsonHelper.get().toJson(new C1619860s97(LIZJ, LIZLLL));
            Intrinsics.checkNotNull(json);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dyn1.im.sta3.clo3.clo34", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            json = "";
        }
        sharedPrefHelperLIZJ.LJIIIZ(json, "cloud_state_data");
        sharedPrefHelperLIZJ.LIZ();
        if (new SettingKey<Boolean>() { // from class: X.0s9D
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            SharedPrefHelper sharedPrefHelperLIZJ2 = SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "live_dynamic_cloud_state_pb");
            sharedPrefHelperLIZJ2.LJIIIZ("{}", "cloud_state_data_pb");
            sharedPrefHelperLIZJ2.LIZ();
        }
    }
}
