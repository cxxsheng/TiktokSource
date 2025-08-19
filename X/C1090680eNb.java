package X;

import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090680eNb {
    public final QUIManager LIZ;
    public final LongPressPanelContext LIZIZ;
    public final LongPressPanelParams LIZJ;
    public final Map<InterfaceC841560Wt5, List<QUIModule>> LIZLLL;

    public C1090680eNb(QUIManager uiManager, LongPressPanelContext lppContext, LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(lppContext, "lppContext");
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        this.LIZ = uiManager;
        this.LIZIZ = lppContext;
        this.LIZJ = lppParams;
        this.LIZLLL = new LinkedHashMap();
    }

    public final void LIZ(QUIModule qUIModule, LongPressPanelContext longPressPanelContext, LongPressPanelParams longPressPanelParams) {
        LongPressPanelAbsModule longPressPanelAbsModule;
        List<QUIModule> subModules = qUIModule.getSubModules();
        if (subModules != null) {
            for (QUIModule qUIModule2 : subModules) {
                if ((qUIModule2 instanceof LongPressPanelAbsModule) && (longPressPanelAbsModule = (LongPressPanelAbsModule) qUIModule2) != null) {
                    Intrinsics.checkNotNullParameter(this, "<set-?>");
                    longPressPanelAbsModule.b = this;
                    Intrinsics.checkNotNullParameter(longPressPanelParams, "<set-?>");
                    longPressPanelAbsModule.d = longPressPanelParams;
                    Intrinsics.checkNotNullParameter(longPressPanelContext, "<set-?>");
                    longPressPanelAbsModule.c = longPressPanelContext;
                    List<QUIModule> subModules2 = longPressPanelAbsModule.getSubModules();
                    if (subModules2 != null && !subModules2.isEmpty()) {
                        LIZ(longPressPanelAbsModule, longPressPanelContext, longPressPanelParams);
                    }
                }
            }
        }
    }
}
