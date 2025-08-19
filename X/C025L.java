package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("ug_deeplink_request_gd_label_setting")
/* renamed from: X.025L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C025L {
    public static final C025L LIZ = new C025L();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"os_window", "click_schema_lhft_49127520a", "click_schema_lhft_49127512a"});

    @Group
    public static final C025M LIZJ = new C025M(null, 0, 3, null);

    public static C025M LIZIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C025M c025m = LIZJ;
            C025M c025m2 = (C025M) settingsManager.getValueSafely("ug_deeplink_request_gd_label_setting", C025M.class, c025m);
            if (c025m2 != null) {
                return c025m2;
            }
            return c025m;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.set.DeeplinkRequestGdLabelSettings", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZJ;
        }
    }

    public static boolean LIZ(String str) {
        List<String> listLIZ;
        if (str != null && str.length() != 0 && (listLIZ = LIZIZ().LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }
}
