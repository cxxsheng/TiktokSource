package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;

/* renamed from: X.0UiO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783970UiO {
    public static final ArrayList<Object> LIZ;
    public static final C783960UiN LIZIZ;
    public static C783960UiN LIZJ;

    static {
        ArrayList<Object> arrayList = new ArrayList<>();
        LIZ = arrayList;
        LIZIZ = new C783960UiN(new C783950UiM(new C784000UiR(true, 30L, null, null), null), new C783980UiP(new C0UXY(Boolean.TRUE, arrayList), null, 5L, PageSessionHandleDelay.DEFAULT, 1440L, true));
    }

    public static C783980UiP LIZ() {
        C783960UiN c783960UiN = LIZJ;
        if (c783960UiN == null) {
            try {
                c783960UiN = LIZIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.shoppingIconwidget.mar26", "gva", "java/lang/Exception", ProfileManager.VERSION);
                c783960UiN = LIZIZ;
            }
            LIZJ = c783960UiN;
            if (c783960UiN == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.shoppingIconwidget.MarketingSettingConfigModel");
            }
        }
        return c783960UiN.LIZ();
    }
}
