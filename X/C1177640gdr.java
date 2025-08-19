package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImageConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.discover.tab.HotTabColorType;

/* renamed from: X.0gdr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177640gdr {
    public static HotTabColorType LIZ(SearchHeaderBackgroundConfig searchHeaderBackgroundConfig, Context context) {
        BackgroundImageConfig backgroundImageConfigLight;
        String imageUrl;
        HotTabColorType hotTabColorType = HotTabColorType.LIGHT;
        if (searchHeaderBackgroundConfig != null) {
            int headerContentType = searchHeaderBackgroundConfig.getHeaderContentType();
            if (headerContentType != 0) {
                if (headerContentType != 1) {
                    if (headerContentType == 2 && (backgroundImageConfigLight = searchHeaderBackgroundConfig.getBackgroundImageConfigLight()) != null && (imageUrl = backgroundImageConfigLight.getImageUrl()) != null && imageUrl.length() != 0) {
                        return HotTabColorType.LIGHT_WITH_PIC;
                    }
                    return hotTabColorType;
                }
                return HotTabColorType.DARK;
            }
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            if (!C0Z8X.LIZ(context)) {
                return hotTabColorType;
            }
            return HotTabColorType.DARK;
        }
        return hotTabColorType;
    }
}
