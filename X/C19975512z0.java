package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.ml.infra.BlockTimeConfigItem;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12z0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19975512z0 {
    public static final Calendar LIZ;
    public static final SimpleDateFormat LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static long LJ;

    static {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        LIZ = calendar;
        LIZIZ = new SimpleDateFormat("HH:mm");
    }

    public static Float LIZJ(SmartSceneConfig smartSceneConfig) {
        List<BlockTimeConfigItem> blockTimeList;
        BlockTimeConfigItem blockTimeConfigItemLIZLLL;
        Float threshold;
        if (smartSceneConfig != null && (blockTimeList = smartSceneConfig.getBlockTimeList()) != null && (blockTimeConfigItemLIZLLL = LIZLLL(blockTimeList)) != null && (threshold = blockTimeConfigItemLIZLLL.getThreshold()) != null) {
            return Float.valueOf(threshold.floatValue());
        }
        return null;
    }

    public static BlockTimeConfigItem LIZLLL(List blockTimeList) {
        BlockTimeConfigItem blockTimeConfigItem;
        boolean z;
        Intrinsics.checkNotNullParameter(blockTimeList, "blockTimeList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJ >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            Calendar calendar = LIZ;
            synchronized (calendar) {
                calendar.setTimeInMillis(jCurrentTimeMillis);
                LIZJ = calendar.get(11);
                LIZLLL = calendar.get(12);
            }
            LJ = jCurrentTimeMillis;
        }
        Iterator it = blockTimeList.iterator();
        while (true) {
            if (it.hasNext()) {
                blockTimeConfigItem = (BlockTimeConfigItem) it.next();
                if (blockTimeConfigItem.hit(LIZJ, LIZLLL)) {
                    break;
                }
            } else {
                blockTimeConfigItem = null;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockTimeConfig hit=");
        if (blockTimeConfigItem != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" cur=");
        sb.append(LIZJ);
        sb.append(':');
        sb.append(LIZLLL);
        sb.append(", result=");
        sb.append(blockTimeConfigItem);
        sb.append(" blockTimeList=");
        sb.append(blockTimeList);
        StringBuilderCache.release(sb);
        return blockTimeConfigItem;
    }

    public static Integer LIZ(SmartSceneConfig smartSceneConfig, String str) {
        List<BlockTimeConfigItem> blockTimeList;
        BlockTimeConfigItem blockTimeConfigItemLIZLLL;
        JsonObject extConfig;
        JsonPrimitive asJsonPrimitive;
        if (smartSceneConfig != null && (blockTimeList = smartSceneConfig.getBlockTimeList()) != null && (blockTimeConfigItemLIZLLL = LIZLLL(blockTimeList)) != null && (extConfig = blockTimeConfigItemLIZLLL.getExtConfig()) != null && (asJsonPrimitive = extConfig.getAsJsonPrimitive(str)) != null) {
            return Integer.valueOf(asJsonPrimitive.getAsInt());
        }
        return null;
    }

    public static float LIZIZ(SmartSceneConfig smartSceneConfig, float f) {
        float fFloatValue;
        String scene;
        Float fLIZJ = LIZJ(smartSceneConfig);
        if (fLIZJ != null) {
            fFloatValue = fLIZJ.floatValue();
        } else {
            fFloatValue = f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ml#");
        if (smartSceneConfig != null) {
            scene = smartSceneConfig.getScene();
        } else {
            scene = null;
        }
        sb.append(scene);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getThreshold returnThreshold:");
        sb2.append(fFloatValue);
        sb2.append(" threshold:");
        sb2.append(f);
        StringBuilderCache.release(sb2);
        return fFloatValue;
    }
}
