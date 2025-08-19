package com.bytedance.android.anniex.detect;

import X.C0LTW;
import X.C1224980hsD;
import X.C547780LTp;
import X.C547790LTq;
import X.C547800LTr;
import X.C547810LTs;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import com.bytedance.android.anniex.ability.service.AnnieXPitayaProvider;
import com.bytedance.android.anniex.base.service.AnnieXServiceCenter;
import com.bytedance.android.anniex.detect.detection.PartialBlankDetectionStep;
import com.bytedance.android.anniex.detect.detection.PureColorDetectionStep;
import com.bytedance.android.anniex.detect.snapshot.PixelCopyStep;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class AnnieXBlankDetectorManager {
    public static final AnnieXBlankDetectorManager$lastViewHashCodes$1 LIZ = new AnnieXBlankDetectorManager$lastViewHashCodes$1();
    public static final AnnieXBlankDetectorManager$urlLruCache$1 LIZIZ = new AnnieXBlankDetectorManager$urlLruCache$1();
    public static final Map<String, String> LIZJ;
    public static final Lazy LIZLLL;

    public static C547780LTp LIZIZ() {
        return (C547780LTp) LIZLLL.getValue();
    }

    static {
        Map<String, String> mapLIZ;
        C547800LTr c547800LTr;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (c547800LTr = (C547800LTr) iBulletSettingsService.obtainSettings(C547800LTr.class)) != null) {
            mapLIZ = c547800LTr.LIZ();
        } else {
            mapLIZ = null;
        }
        LIZJ = mapLIZ;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(51));
    }

    public static C547790LTq LIZ(ISchemaData iSchemaData) {
        if (iSchemaData == null) {
            HybridLogger.INSTANCE.i("AnnieXBlankDetect", "view  or schemaData is null", null, null);
            return null;
        }
        if (!LIZIZ().LIZ) {
            HybridLogger.INSTANCE.i("AnnieXBlankDetect", "总开关关闭，无需白屏检测", null, null);
            return null;
        }
        if (LIZIZ().LIZJ && !LIZIZ().LIZIZ) {
            AnnieXServiceCenter.LIZ.getClass();
            AnnieXPitayaProvider annieXPitayaProvider = (AnnieXPitayaProvider) AnnieXServiceCenter.LIZLLL(AnnieXPitayaProvider.class, "default_bid");
            if (annieXPitayaProvider == null || true != annieXPitayaProvider.LIZ()) {
                HybridLogger.INSTANCE.i("AnnieXBlankDetect", "Pitaya 没有 Ready 时不开启，无需白屏检测", null, null);
                return null;
            }
        }
        C547810LTs c547810LTs = (C547810LTs) SchemaService.Companion.getInstance().generateSchemaModel(iSchemaData, C547810LTs.class);
        String str = iSchemaData.getQueryItems().get("url");
        if (str == null) {
            return null;
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(it)");
        C1224980hsD c1224980hsD = new C1224980hsD(uri);
        String strLIZIZ = c1224980hsD.LIZIZ();
        if (c547810LTs != null) {
            BooleanParam booleanParam = c547810LTs.LIZ;
            if (booleanParam != null) {
                if (Intrinsics.areEqual(Boolean.TRUE, booleanParam.getValue())) {
                    StringParam stringParam = c547810LTs.LIZIZ;
                    if (stringParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bdhmBid");
                        stringParam = null;
                    }
                    String value = stringParam.getValue();
                    if (value != null) {
                        return new C547790LTq(value, strLIZIZ, c1224980hsD, iSchemaData.getOriginUrl());
                    }
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("enableBlankDetect");
            }
        }
        Map<String, String> map = LIZJ;
        if (map == null) {
            return null;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) entry.getKey(), false, 2, (Object) null)) {
                return new C547790LTq(entry.getValue(), strLIZIZ, c1224980hsD, iSchemaData.getOriginUrl());
            }
        }
        return null;
    }

    public static void LIZJ(View view, ISchemaData iSchemaData) {
        C547790LTq c547790LTqLIZ = LIZ(iSchemaData);
        if (c547790LTqLIZ == null) {
            return;
        }
        AnnieXBlankDetectorManager$urlLruCache$1 annieXBlankDetectorManager$urlLruCache$1 = LIZIZ;
        synchronized (annieXBlankDetectorManager$urlLruCache$1) {
            Long l = (Long) annieXBlankDetectorManager$urlLruCache$1.get((Object) c547790LTqLIZ.LIZIZ);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (l != null && jCurrentTimeMillis - l.longValue() < LIZIZ().LJIIIZ) {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("URL 检测过于频繁，跳过：");
                sb.append(c547790LTqLIZ);
                sb.append(".urlBase");
                String strRelease = StringBuilderCache.release(sb);
                hybridLogger.getClass();
                HybridLogger.LIZIZ("AnnieXBlankDetect", strRelease, null, null);
                return;
            }
            annieXBlankDetectorManager$urlLruCache$1.put(c547790LTqLIZ.LIZIZ, Long.valueOf(jCurrentTimeMillis));
            if (view != null) {
                int iHashCode = view.hashCode();
                AnnieXBlankDetectorManager$lastViewHashCodes$1 annieXBlankDetectorManager$lastViewHashCodes$1 = LIZ;
                if (annieXBlankDetectorManager$lastViewHashCodes$1.containsKey((Object) Integer.valueOf(iHashCode))) {
                    HybridLogger.INSTANCE.i("AnnieXBlankDetect", "View 已检测过，无需重复检测", null, null);
                    return;
                }
                annieXBlankDetectorManager$lastViewHashCodes$1.put(Integer.valueOf(iHashCode), Boolean.TRUE);
                if (Build.VERSION.SDK_INT >= 26) {
                    HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("开启白屏检测, config: ");
                    sb2.append(c547790LTqLIZ);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    hybridLogger2.getClass();
                    HybridLogger.LIZIZ("AnnieXBlankDetect", strRelease2, null, null);
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new PixelCopyStep(LIZIZ().LJ, LIZIZ().LJFF));
                    ArrayList arrayList = new ArrayList();
                    if (LIZIZ().LIZIZ) {
                        arrayList.add(new PureColorDetectionStep(LIZIZ().LJII, LIZIZ().LJI));
                    }
                    if (LIZIZ().LIZJ) {
                        arrayList.add(new PartialBlankDetectionStep(LIZIZ().LJIIIIZZ, new AnnieXBlankDetectorManager$getBlankDetections$1(null)));
                    }
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnnieXBlankDetectorManager$observeAViewResult$1(new C0LTW(new SnapshotPipeline(listListOf), new DetectionPipeline(arrayList, AFLambdaS364S0000000_11.get$arr$(0))), view, c547790LTqLIZ, null), 3, null);
                }
            }
        }
    }
}
