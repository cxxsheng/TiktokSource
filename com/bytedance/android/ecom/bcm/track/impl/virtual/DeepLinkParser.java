package com.bytedance.android.ecom.bcm.track.impl.virtual;

import X.C1362430lRu;
import android.net.Uri;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class DeepLinkParser {
    public static final /* synthetic */ int LIZ = 0;

    public static BcmParams LIZ(String str) {
        ALogger.INSTANCE.btm("VirtualNodeManager", false, new ALambdaS105S1000000_7(str, 49));
        if (str == null) {
            return null;
        }
        List<C1362430lRu> listLIZ = VirtualNodeSetting.LIZ().LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1362430lRu c1362430lRu : listLIZ) {
            Iterator<String> it = c1362430lRu.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"."}, false, 0, 6, (Object) null);
                    try {
                        Object queryParameter = Uri.parse(str).getQueryParameter((String) CollectionsKt___CollectionsKt.first(listSplit$default));
                        if (queryParameter != null) {
                            for (String str2 : CollectionsKt___CollectionsKt.slice(listSplit$default, RangesKt___RangesKt.until(1, listSplit$default.size()))) {
                                try {
                                    queryParameter = new JSONObject(String.valueOf(queryParameter)).opt(str2);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.virtual.DeepLinkParser", "parseFromPath", "java/lang/Exception", ProfileManager.VERSION);
                                    try {
                                        queryParameter = new JSONObject(URLDecoder.decode(String.valueOf(queryParameter), "UTF-8")).opt(str2);
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.a.eco.bc.tr.im.virtual.DeepLinkParser", "parseFromPath", "java/lang/Exception", ProfileManager.VERSION);
                                        queryParameter = null;
                                    }
                                }
                            }
                            if (queryParameter != null) {
                                linkedHashMap.put(c1362430lRu.LIZ(), queryParameter);
                                break;
                            }
                        } else {
                            continue;
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.eco.bc.tr.im.virtual.DeepLinkParser", "parseFromPath", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        ALogger.INSTANCE.btm("VirtualNodeManager", false, new ALambdaS838S0100000_7((Map) linkedHashMap, 133));
        BcmParams.Companion.getClass();
        return BcmParams.Companion.LIZ(linkedHashMap);
    }
}
