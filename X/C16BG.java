package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.model.exception.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.16BG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16BG implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "PoiCityNewRankRouteInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String path;
        if (routeIntent != null && (path = routeIntent.getPath()) != null) {
            return path.equals("/city/new/rank");
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) throws NullValueException {
        if (context == null) {
            return false;
        }
        try {
            LIZ(context, routeIntent);
            return true;
        } catch (com.bytedance.ies.NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.int2.poi190", "ointrou", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return true;
        }
    }

    public static void LIZ(Context context, RouteIntent routeIntent) throws NullValueException {
        Intent extra;
        Bundle extras;
        String string;
        String string2;
        String strLJJI;
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        String strReplace$default4 = null;
        if (routeIntent == null || (extra = routeIntent.getExtra()) == null || (extras = extra.getExtras()) == null || (string = extras.getString("city_code")) == null || (string2 = extras.getString("rank_code")) == null) {
            return;
        }
        String string3 = extras.getString("previous_page");
        if (string3 == null) {
            string3 = "";
        }
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        if (poiSettingLIZ != null) {
            strLJJI = poiSettingLIZ.LJJI();
        } else {
            strLJJI = null;
        }
        String string4 = extras.getString("can_switch");
        if (string4 == null && (string4 = String.valueOf(extras.getInt("can_switch"))) == null) {
            return;
        }
        C16BH c16bh = new C16BH(string, string2, string4, string3, strLJJI);
        String str = c16bh.LJ;
        if (str != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "__city_code", c16bh.LIZ, false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strReplace$default, "__rank_code", c16bh.LIZIZ, false, 4, (Object) null)) != null && (strReplace$default3 = StringsKt__StringsJVMKt.replace$default(strReplace$default2, "__can_switch", c16bh.LIZJ, false, 4, (Object) null)) != null) {
            strReplace$default4 = StringsKt__StringsJVMKt.replace$default(strReplace$default3, "__previous_page", c16bh.LIZLLL, false, 4, (Object) null);
        }
        SmartRouter.buildRoute(context, strReplace$default4).open();
    }
}
