package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419630mwA extends BaseStatefulMethod<C1419640mwB, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1419640mwB c1419640mwB, CallContext context) {
        String strLJJIII;
        int i;
        int i2;
        int i3;
        int i4;
        C1419640mwB params = c1419640mwB;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String idString = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
        PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIVE_PRIVILEGE_TOAST_TEXT;
        Map<String, String> mapLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNull(mapLIZ);
        mapLIZ.put(idString, params.LIZJ());
        C289910BHu.LJ(pluginProperty, mapLIZ);
        int iLIZLLL = params.LIZLLL();
        String strLIZIZ = params.LIZIZ();
        String strLJJIII2 = "";
        if (Intrinsics.areEqual(strLIZIZ, "webcast_mystic")) {
            if (iLIZLLL == 1) {
                i4 = R.string.__res_0x7f11abee;
            } else {
                i4 = R.string.__res_0x7f11abec;
            }
            strLJJIII = C1621630sBy.LJJIII(i4);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        } else if (!Intrinsics.areEqual(strLIZIZ, "webcast_invisible")) {
            strLJJIII = "";
        } else {
            if (iLIZLLL == 1) {
                i = R.string.__res_0x7f11abea;
            } else {
                i = R.string.__res_0x7f11abe8;
            }
            strLJJIII = C1621630sBy.LJJIII(i);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        }
        int iLIZLLL2 = params.LIZLLL();
        String strLIZIZ2 = params.LIZIZ();
        if (Intrinsics.areEqual(strLIZIZ2, "webcast_mystic")) {
            if (iLIZLLL2 == 1) {
                i3 = R.string.__res_0x7f11abed;
            } else {
                i3 = R.string.__res_0x7f11abeb;
            }
            strLJJIII2 = C1621630sBy.LJJIII(i3);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        } else if (Intrinsics.areEqual(strLIZIZ2, "webcast_invisible")) {
            if (iLIZLLL2 == 1) {
                i2 = R.string.__res_0x7f11abe9;
            } else {
                i2 = R.string.__res_0x7f11abe7;
            }
            strLJJIII2 = C1621630sBy.LJJIII(i2);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        }
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ != null) {
            interfaceC1635730sYiLJIIIIZZ.Rk1(2000L, strLJJIII, strLJJIII2, null);
        }
    }
}
