package X;

import android.text.TextUtils;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.iesgurd.meta.PrepareMetaManager;
import java.io.File;
import java.util.Map;
import kotlin.Triple;

/* renamed from: X.0qWR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557440qWR {
    public static Triple<Boolean, Long, Long> LIZ(String str, String str2) {
        long jLongValue;
        Map mapLIZ = PrepareMetaManager.LIZ(str);
        if (mapLIZ != null && !mapLIZ.isEmpty()) {
            String str3 = GeckoGlobalManager.inst().getAccessKeyDirs().get(str);
            if (TextUtils.isEmpty(str3)) {
                return new Triple<>(Boolean.FALSE, null, null);
            }
            Long lInnerGetLatestChannelVersion = ResLoadUtils.innerGetLatestChannelVersion(new File(str3), str, str2);
            if (lInnerGetLatestChannelVersion == null) {
                jLongValue = 0;
            } else {
                jLongValue = lInnerGetLatestChannelVersion.longValue();
            }
            PrepareMeta prepareMeta = (PrepareMeta) mapLIZ.get(str2);
            if (prepareMeta != null && jLongValue != prepareMeta.getVersion()) {
                if (prepareMeta.getFullPackage() != null) {
                    return new Triple<>(Boolean.TRUE, Long.valueOf(prepareMeta.getFullPackage().getLength()), Long.valueOf(prepareMeta.getVersion()));
                }
                return new Triple<>(Boolean.FALSE, null, null);
            }
            return new Triple<>(Boolean.FALSE, null, null);
        }
        return new Triple<>(Boolean.FALSE, null, null);
    }
}
