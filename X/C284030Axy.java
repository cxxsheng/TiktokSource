package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Axy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284030Axy {
    public static Map<String, String> LIZ = new LinkedHashMap();

    @JvmStatic
    public static final String LIZ(Room room) {
        List<LiveCoreSDKData.Quality> pullQualityList;
        LiveCoreSDKData.Quality quality;
        Intrinsics.checkNotNullParameter(room, "room");
        if (!LIZIZ(false)) {
            List<LiveCoreSDKData.Quality> pullQualityList2 = room.getPullQualityList();
            if (pullQualityList2 == null) {
                pullQualityList2 = new ArrayList<>();
            }
            String strLIZ = C283020AwL.LIZ(room);
            if (!C311760C3v.LIZ(pullQualityList2) && (quality = pullQualityList2.get(0)) != null) {
                Iterator<LiveCoreSDKData.Quality> it = pullQualityList2.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                String sdkKey = quality.sdkKey;
                Intrinsics.checkNotNullExpressionValue(sdkKey, "sdkKey");
                return sdkKey;
            }
            return strLIZ;
        }
        String str = LIZ.get("resolution");
        if (str != null && (pullQualityList = room.getPullQualityList()) != null) {
            Iterator<T> it2 = pullQualityList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (Intrinsics.areEqual(((LiveCoreSDKData.Quality) next).sdkKey, str)) {
                    if (next != null) {
                        return str;
                    }
                }
            }
        }
        return C283020AwL.LIZ(room);
    }

    @JvmStatic
    public static final boolean LIZIZ(boolean z) {
        Map<String, String> linkedHashMap;
        String str;
        LiveData factor$default;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService == null || (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "end_page_strategy", new LinkedHashMap(), z, false, 8, null)) == null || (linkedHashMap = (Map) factor$default.getValue()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        LIZ = linkedHashMap;
        if (linkedHashMap.isEmpty() || (str = LIZ.get("enable")) == null) {
            return false;
        }
        return Boolean.parseBoolean(str);
    }
}
