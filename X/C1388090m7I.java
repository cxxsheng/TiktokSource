package X;

import android.os.Bundle;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388090m7I {
    public static final void LIZ(LaunchConfig launchConfig, Bundle bundle) {
        String[] stringArray;
        String str;
        Mob mob;
        Object obj = null;
        if (bundle != null) {
            stringArray = bundle.getStringArray("topic_list");
        } else {
            stringArray = null;
        }
        if (stringArray != null) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : stringArray) {
                Object objFromJson = GsonProtectorUtils.fromJson(GsonUtil.getGson(), str2, (Class<Object>) MemoriesThemeVideoServerInfo.class);
                Intrinsics.checkNotNull(objFromJson);
                arrayList.add(objFromJson);
            }
            if (!arrayList.isEmpty()) {
                launchConfig.setThemeVideoInfo(arrayList);
            }
        }
        if (bundle != null) {
            obj = bundle.get("past_memory_mob_title");
        }
        if ((obj instanceof String) && (str = (String) obj) != null && str.length() > 0 && (mob = launchConfig.getMob()) != null) {
            mob.setMobTitle(str);
        }
    }
}
