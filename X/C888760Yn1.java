package X;

import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Yn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888760Yn1 {
    @JvmStatic
    public static Map LIZ(Map map, ChannelLogData channelLogData) {
        if (map == null || channelLogData == null) {
            return map;
        }
        map.putAll(channelLogData.getMMergedCommonLogData());
        return map;
    }

    @JvmStatic
    public static Map LIZLLL(Map map, Map map2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (map2 != null) {
            linkedHashMap.putAll(map2);
        }
        return linkedHashMap;
    }

    @Deprecated(message = "use addChannelLogData instead", replaceWith = @ReplaceWith(expression = "addChannelLogData", imports = {}))
    @JvmStatic
    public static Map LIZIZ(Map map, ChannelLogData channelLogData, Set set, boolean z) {
        Map<String, String> mMergedServerLogData;
        Map<String, String> mMergedCommonLocalLogData;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (z) {
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                if (((CharSequence) ((Map.Entry) it.next()).getValue()).length() == 0) {
                    it.remove();
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (channelLogData != null && (mMergedCommonLocalLogData = channelLogData.getMMergedCommonLocalLogData()) != null) {
            linkedHashMap2.putAll(mMergedCommonLocalLogData);
        }
        linkedHashMap2.putAll(linkedHashMap);
        if (channelLogData != null) {
            mMergedServerLogData = channelLogData.getMMergedServerLogData();
        } else {
            mMergedServerLogData = null;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (mMergedServerLogData != null) {
            linkedHashMap3.putAll(mMergedServerLogData);
        }
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            if (linkedHashMap3.containsKey(entry.getKey())) {
                if (set == null || !set.contains(entry.getKey())) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            } else {
                linkedHashMap3.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap3;
    }
}
