package X;

import Y.ACallableS2S1010000_19;
import Y.ACallableS406S0100000_19;
import android.content.Context;
import bolts.Task;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.locallife.aweme.groupon.experiment.LifeMallFeedsLynxTemplatePreloadExp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basic.experiment.PreDecodeConfig;
import com.ss.android.ugc.aweme.basic.experiment.RefactorConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.DualStrategyConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.NearbyDiamondPreloadConfig;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.NearbyGeckoPreloadOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.helper.DiamondDebugToast;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.task.PreloadDiamondTask;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.task.TriggerAction;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0blk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990330blk {
    public static void LIZ(boolean z) {
        C787920Uol c787920Uol = C787930Uom.LIZ;
        if (c787920Uol == null || !Intrinsics.areEqual(c787920Uol.LIZIZ(), Boolean.TRUE) || PreloadDiamondTask.c) {
            return;
        }
        PreloadDiamondTask.c = true;
        String[] strArrLIZJ = c787920Uol.LIZJ();
        if (strArrLIZJ != null) {
            for (String str : strArrLIZJ) {
                Task.callInBackground(new ACallableS2S1010000_19(str, z, 0));
            }
        }
    }

    public static void LIZIZ(boolean z) {
        DualStrategyConfig dualStrategyConfigLIZ;
        String[] schemaList;
        C787940Uon.LIZ.getClass();
        if (Intrinsics.areEqual(C787940Uon.LIZIZ(), Boolean.TRUE) && (dualStrategyConfigLIZ = C787940Uon.LIZ()) != null && (schemaList = dualStrategyConfigLIZ.getSchemaList()) != null) {
            for (String str : schemaList) {
                if (str != null) {
                    Task.callInBackground(new ACallableS2S1010000_19(str, z, 1));
                }
            }
        }
    }

    public static void LIZJ(Context context) {
        if (context == null) {
            return;
        }
        if (!((Boolean) NearbyGeckoPreloadOptExperiment.LIZ.getValue()).booleanValue()) {
            LIZLLL(TriggerAction.COLD_START);
        }
        C983940bbR c983940bbR = NearbyC2MultiTabOptExperiment.LIZ;
        if (!NearbyC2MultiTabOptExperiment.LIZ(NearbyPageType.TAB_GROUP_BUY) || !PreloadDiamondTask.f) {
            PoiServiceImpl.LLJJJJLIIL().LJJIJIIJI();
        }
    }

    public static void LJ(C990330blk c990330blk) {
        PreDecodeConfig preDecodeConfig;
        NearbyPageType pageType = NearbyPageType.TAB_GROUP_BUY;
        c990330blk.getClass();
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        RefactorConfig refactorConfig = C990340bll.LIZ;
        if (C990340bll.LIZLLL(pageType) && (preDecodeConfig = C990340bll.LIZ.getPreDecodeConfig()) != null && preDecodeConfig.getEnable() && !PreloadDiamondTask.d) {
            PreloadDiamondTask.d = true;
            Task.callInBackground(new ACallableS406S0100000_19(preDecodeConfig, 20));
        }
    }

    public static void LIZLLL(TriggerAction triggerAction) {
        List<C967810bBQ> listLIZIZ;
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        C990390blq c990390blqLIZIZ = NearbyDiamondPreloadConfig.LIZ().LIZIZ();
        if (c990390blqLIZIZ != null && Intrinsics.areEqual(c990390blqLIZIZ.LIZ(), Boolean.TRUE)) {
            if (!PreloadDiamondTask.e) {
                PreloadDiamondTask.e = true;
                List<C990380blp> listLIZJ = NearbyDiamondPreloadConfig.LIZ().LIZJ();
                if (listLIZJ != null) {
                    Iterator<T> it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        String strLIZIZ = ((C990380blp) it.next()).LIZIZ();
                        if (strLIZIZ != null) {
                            PreloadV2.LIZ.getClass();
                            PreloadV2.LJFF(strLIZIZ, "");
                        }
                    }
                }
                Log.d("PreloadDiamondTask", "金刚位Template预加载触发");
                Lazy lazy = DiamondDebugToast.LIZ;
            }
            Lazy lazy2 = LifeMallFeedsLynxTemplatePreloadExp.LIZ;
            C319820CYv c319820CYv = (C319820CYv) LifeMallFeedsLynxTemplatePreloadExp.LIZ.getValue();
            if (c319820CYv != null) {
                listLIZIZ = c319820CYv.LIZIZ();
            } else {
                listLIZIZ = null;
            }
            for (String str : LifeMallFeedsLynxTemplatePreloadExp.LIZ(listLIZIZ, triggerAction)) {
                if (str != null) {
                    PreloadV2.LIZ.getClass();
                    PreloadV2.LJFF(str, "");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("团购feed预加载触发：");
                sb.append(str);
                Log.d("PreloadDiamondTask", StringBuilderCache.release(sb));
            }
        }
    }
}
