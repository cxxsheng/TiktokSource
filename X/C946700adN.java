package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AnchorSceneInfo;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0adN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946700adN {
    public static final /* synthetic */ int LIZ = 0;

    public static AnchorSceneInfo LIZ(CommonAnchorStruct commonAnchorStruct) {
        List<AnchorSceneInfo> list;
        Object obj = null;
        if (commonAnchorStruct == null || (list = commonAnchorStruct.anchorSceneInfoList) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AnchorSceneInfo) next).sceneType == 2) {
                obj = next;
                break;
            }
        }
        return (AnchorSceneInfo) obj;
    }

    public static String LIZIZ(CommonAnchorStruct commonAnchorStruct) {
        List<AnchorSceneInfo> list;
        Object next;
        if (commonAnchorStruct == null || (list = commonAnchorStruct.anchorSceneInfoList) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((AnchorSceneInfo) next).sceneType == 2) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AnchorSceneInfo anchorSceneInfo = (AnchorSceneInfo) next;
        if (anchorSceneInfo == null) {
            return null;
        }
        return anchorSceneInfo.tracerInfo;
    }

    public static Map LIZJ(CommonAnchorStruct commonAnchorStruct) {
        String string;
        try {
            Object objFromJson = GsonUtil.fromJson(LIZIZ(commonAnchorStruct), (Class<Object>) new HashMap().getClass());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            Map map = (Map) objFromJson;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Object obj : map.entrySet()) {
                Object key = ((Map.Entry) obj).getKey();
                Object value = ((Map.Entry) obj).getValue();
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                linkedHashMap.put(key, string);
            }
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ser.he.com289", "gcom1tra1ima", "java/lang/Exception", ProfileManager.VERSION);
            C1053000dOp.LJFF("getCommentTraceInfoMap error");
            return null;
        }
    }
}
