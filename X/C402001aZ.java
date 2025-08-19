package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commercialize.setting.UsingNewAdConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01aZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C402001aZ {
    public static final Object LIZ(Object obj, Object obj2, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        HashMap map = new HashMap();
        map.put("config_name", name);
        map.put("new_config", String.valueOf(obj));
        map.put("old_config", String.valueOf(obj2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ad_new_config_result", map, "com.ss.android.ugc.aweme.commercialize.AdConfigCenterKt", "com.ss.android.ugc.aweme.commercialize.AdConfigCenterKt", "checkConfig", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", ProfileManager.VERSION);
        if (!((Boolean) UsingNewAdConfig.LIZ.getValue()).booleanValue()) {
            return obj2;
        }
        return obj;
    }
}
