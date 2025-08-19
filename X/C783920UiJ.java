package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("ec_marketing_conf")
/* renamed from: X.0UiJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783920UiJ {
    public static final C783920UiJ LIZ = new C783920UiJ();
    public static final ArrayList<C1111820evh> LIZIZ;

    @Group(isDefault = true)
    public static final C783940UiL LIZJ;
    public static C783940UiL LIZLLL;

    public static C784010UiS LIZ() {
        C783930UiK c783930UiKLIZ = LIZIZ().LIZ();
        if (c783930UiKLIZ != null) {
            return c783930UiKLIZ.LIZ();
        }
        return null;
    }

    static {
        ArrayList<C1111820evh> arrayList = new ArrayList<>();
        LIZIZ = arrayList;
        LIZJ = new C783940UiL(new C783930UiK(new C784010UiS(true, 30L, null, null), null), new C783990UiQ(new C0UXZ(Boolean.TRUE, arrayList), null, 5L, PageSessionHandleDelay.DEFAULT, 1440L, true));
    }

    public static C783940UiL LIZIZ() {
        C783940UiL c783940UiL;
        C783940UiL c783940UiL2 = LIZLLL;
        if (c783940UiL2 != null) {
            Intrinsics.checkNotNull(c783940UiL2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.marketing.impl.settings.MarketingSettingConfigModel");
            return c783940UiL2;
        }
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c783940UiL = LIZJ;
            C783940UiL c783940UiL3 = (C783940UiL) settingsManager.getValueSafely("ec_marketing_conf", C783940UiL.class, c783940UiL);
            if (c783940UiL3 != null) {
                c783940UiL = c783940UiL3;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mar.im.set1.mar26", "gva", "java/lang/Exception", ProfileManager.VERSION);
            c783940UiL = LIZJ;
        }
        LIZLLL = c783940UiL;
        Intrinsics.checkNotNull(c783940UiL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.marketing.impl.settings.MarketingSettingConfigModel");
        return c783940UiL;
    }
}
