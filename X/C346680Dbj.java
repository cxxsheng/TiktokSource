package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleBotInfo;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346680Dbj {
    public static final C346680Dbj LIZIZ = new C346680Dbj();
    public final CopyOnWriteArrayList<AIDoubleBotInfo> LIZ = new CopyOnWriteArrayList<>();

    public static String LIZ(String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        SettingsManager settingsManager = SettingsManager.getInstance();
        C319660CYf c319660CYf = C346670Dbi.LIZ;
        C319660CYf c319660CYf2 = (C319660CYf) settingsManager.getValueSafely("im_ai_list_use_cache_config", C319660CYf.class, c319660CYf);
        if (c319660CYf2 != null) {
            c319660CYf = c319660CYf2;
        }
        HashMap<String, String> mapLIZ = c319660CYf.LIZ();
        if (mapLIZ != null) {
            return mapLIZ.get(enterFrom + '-' + enterMethod);
        }
        return null;
    }
}
