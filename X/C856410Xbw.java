package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.main.IMainActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856410Xbw {
    public static final String LIZIZ() {
        String strRQ;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return null;
        }
        if (currentActivity instanceof IMainActivity) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null || (strRQ = bottomTabAbility.rQ()) == null) {
                return "";
            }
            return strRQ;
        }
        return currentActivity.getClass().getSimpleName();
    }

    public static final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("PizzaPopView", msg);
    }

    public static final void LIZ(String componentId, String errorMsg, List locs) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }
}
