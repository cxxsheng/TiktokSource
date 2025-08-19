package Y;

import X.C1532150pre;
import X.C2401111IsM;
import X.C346930Dc8;
import X.C806920VeJ;
import com.bytedance.android.ec.core.clientai.feature.cloud.ClientAIFeature;
import com.bytedance.android.ec.core.clientai.feature.cloud.CloudFeatureCenterManager;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ACallableS9S1000000_23 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS9S1000000_23 aCallableS9S1000000_23) {
        Object objFromJson = GsonProtectorUtils.fromJson(GsonHelper.get(), aCallableS9S1000000_23.s0, (Class<Object>) ClientAIFeature[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Object[]) objFromJson) {
            if (((C346930Dc8) CloudFeatureCenterManager.LIZ.getValue()).LIZ().contains(((ClientAIFeature) obj).getName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final Object call$1(ACallableS9S1000000_23 aCallableS9S1000000_23) {
        Object objFromJson = GsonProtectorUtils.fromJson(GsonHelper.get(), aCallableS9S1000000_23.s0, (Class<Object>) ClientAIFeature[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Object[]) objFromJson) {
            if (((C346930Dc8) CloudFeatureCenterManager.LIZ.getValue()).LIZLLL().contains(((ClientAIFeature) obj).getName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final Object call$2(ACallableS9S1000000_23 aCallableS9S1000000_23) {
        try {
            GsonUtil gsonUtil = GsonUtil.LIZ;
            String str = aCallableS9S1000000_23.s0;
            Type type = new TypeToken<List<? extends Map<String, String>>>() { // from class: X.01TH
            }.getType();
            gsonUtil.getClass();
            return (List) GsonUtil.LIZ(str, type);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.dat.HomeTabDataStore$getTabStayTimeEventList$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            C806920VeJ.LIZIZ.LIZIZ("HomeTabDataStore", "getAndEraseTabStayTimeEventList error", th);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public static final Object call$3(ACallableS9S1000000_23 aCallableS9S1000000_23) {
        if (!GeckoUtils.checkIsExists(aCallableS9S1000000_23.s0)) {
            C2401111IsM.LIZIZ.LJIIJJI(aCallableS9S1000000_23.s0);
            String strLIZ = C1532150pre.LJ.LIZ();
            GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(strLIZ);
            if (geckoClientFromRegister != null) {
                geckoClientFromRegister.checkUpdateMulti("", new GeckoUpdateListener() { // from class: X.01UY
                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                        super.onUpdateSuccess(updatePackage, j);
                        CrashlyticsWrapper.log(4, "PoiMallCardComponent", "onUpdateSuccess() called");
                    }

                    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                    public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                        super.onUpdateFailed(updatePackage, th);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onUpdateFailed() called with ");
                        sb.append(th);
                        CrashlyticsWrapper.log(4, "PoiMallCardComponent", StringBuilderCache.release(sb));
                    }
                }, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(strLIZ, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel(aCallableS9S1000000_23.s0)))));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS9S1000000_23 aCallableS9S1000000_23) {
        if (!GeckoUtils.checkIsExists(aCallableS9S1000000_23.s0)) {
            C2401111IsM.LIZIZ.LJIIJJI(aCallableS9S1000000_23.s0);
            String strLIZ = C1532150pre.LJ.LIZ();
            GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(strLIZ);
            if (geckoClientFromRegister != null) {
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new CheckRequestBodyModel.TargetChannel(aCallableS9S1000000_23.s0));
                map.put(strLIZ, arrayList);
                geckoClientFromRegister.checkUpdateMulti((String) null, map);
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS9S1000000_23(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
