package X;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0IX0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IX0 {
    public static final C0IX0 LIZ = new C0IX0();
    public static volatile C0ISG LIZIZ;

    public final SchemaInfo LIZ(Context context, SchemaInfo schemaInfo) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        C0ISG c0isg = LIZIZ;
        if (c0isg == null) {
            synchronized (this) {
                c0isg = LIZIZ;
                if (c0isg == null) {
                    c0isg = new C0ISG(((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_poi_dym_plugin_aweme"));
                    LIZIZ = c0isg;
                }
            }
        }
        String appId = schemaInfo.getAppId();
        Iterable iterableUntil = RangesKt___RangesKt.until(0, c0isg.LIZ.length());
        if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
            z = false;
        } else {
            Iterator<Integer> it = iterableUntil.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(c0isg.LIZ.optString(((IntIterator) it).nextInt()), appId)) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (!z) {
            BdpLogger.i("PoiPluginHelper", "appId not match, skip replace");
            return schemaInfo;
        }
        String scene = schemaInfo.getScene();
        Iterable iterableUntil2 = RangesKt___RangesKt.until(0, c0isg.LIZIZ.length());
        if (!(iterableUntil2 instanceof Collection) || !((Collection) iterableUntil2).isEmpty()) {
            Iterator<Integer> it2 = iterableUntil2.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(c0isg.LIZIZ.optString(((IntIterator) it2).nextInt()), scene)) {
                    Map<String, String> startPageQuery = schemaInfo.getStartPageQuery();
                    if (startPageQuery != null) {
                        str = startPageQuery.get("isSingleSpu");
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                        BdpLogger.i("PoiPluginHelper", "query not contains isSingleSpu=1, skip replace");
                        return schemaInfo;
                    }
                    String strOptString = c0isg.LIZLLL.optString(schemaInfo.getStartPagePath(), null);
                    if (strOptString == null) {
                        BdpLogger.i("PoiPluginHelper", "startPage not match, skip replace");
                        return schemaInfo;
                    }
                    SchemaInfo.Builder builder = new SchemaInfo.Builder(schemaInfo);
                    builder.startPageAndQuery(strOptString, startPageQuery);
                    if (!startPageQuery.containsKey("bdp_miniapp_version")) {
                        builder.customField("bdp_miniapp_version", c0isg.LIZJ);
                    }
                    SchemaInfo schemaInfoBuild = builder.build();
                    Intrinsics.checkNotNull(schemaInfoBuild);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("replace schema, before: ");
                    sb.append(schemaInfo.toSchema());
                    sb.append(", after: ");
                    sb.append(schemaInfoBuild.toSchema());
                    BdpLogger.i("PoiPluginHelper", StringBuilderCache.release(sb));
                    return schemaInfoBuild;
                }
            }
        }
        BdpLogger.i("PoiPluginHelper", "scene not match, skip replace");
        return schemaInfo;
    }
}
