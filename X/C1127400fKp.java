package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("douyin_pay_tribute_ug_config")
/* renamed from: X.0fKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127400fKp {

    @Group("兜底配置")
    public static final C1127390fKo LIZ;
    public static final C1127390fKo LIZIZ;

    @JvmStatic
    public static final boolean LIZ() {
        C1127390fKo c1127390fKo = LIZIZ;
        if (c1127390fKo == null) {
            c1127390fKo = LIZ;
        }
        return c1127390fKo.LIZLLL();
    }

    static {
        C1127390fKo c1127390fKo = new C1127390fKo(true, new String[]{"homepage.recommend", "homepage.follow", "homepage.nearby", "detail", "search.general", "search.video", "friend", "nearby"}, new String[]{"anti_addiction"}, 3600);
        LIZ = c1127390fKo;
        LIZIZ = (C1127390fKo) SettingsManager.getInstance().getValueSafely("douyin_pay_tribute_ug_config", C1127390fKo.class, c1127390fKo);
    }
}
