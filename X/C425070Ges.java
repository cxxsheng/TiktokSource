package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Ges, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425070Ges {
    public static final Map<String, List<AigcSlotParams>> LIZ = new LinkedHashMap();
    public static final ConcurrentHashMap<String, AigcItem> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, NLEModel> LIZLLL = new ConcurrentHashMap<>();

    public static List LIZJ(String str) {
        if (str != null && str.length() != 0) {
            return (List) ((LinkedHashMap) LIZ).get(str);
        }
        return null;
    }

    public static String LIZ(AigcItem aigcItem) {
        String preAigcPath;
        String preAigcID;
        if (aigcItem == null || ((((preAigcPath = aigcItem.getPreAigcPath()) == null || preAigcPath.length() == 0) && (aigcItem == null || (preAigcID = aigcItem.getPreAigcID()) == null || preAigcID.length() == 0)) || aigcItem == null)) {
            return null;
        }
        String preAigcID2 = aigcItem.getPreAigcID();
        if (preAigcID2 == null) {
            return aigcItem.getPreAigcPath();
        }
        return preAigcID2;
    }

    public static AigcItem LIZIZ(String str, AigcItem aigcItem) {
        String strLIZ;
        if (str != null && str.length() != 0 && (strLIZ = LIZ(aigcItem)) != null && strLIZ.length() != 0) {
            ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPipResultCache AigcKey:");
            sb.append(str);
            sb.append(LIZ(aigcItem));
            sb.append("  result: ");
            ConcurrentHashMap<String, AigcItem> concurrentHashMap = LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(LIZ(aigcItem));
            sb.append(concurrentHashMap.get(StringBuilderCache.release(sb2)));
            ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append(LIZ(aigcItem));
            return concurrentHashMap.get(StringBuilderCache.release(sb3));
        }
        return null;
    }
}
