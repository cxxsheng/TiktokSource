package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Bin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300100Bin extends BaseStatefulMethod<C300110Bio, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public static JSONObject LJIIIIZZ(Context context, boolean z) {
        String str;
        int i;
        Integer numLIZ = InterfaceC300120Bip.LIZIZ.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1) {
            str = "open";
        } else {
            str = "close";
        }
        if (!C197309121o.LJ(context, "android.permission.ACCESS_FINE_LOCATION") && !C197309121o.LJ(context, "android.permission.ACCESS_COARSE_LOCATION")) {
            i = 0;
        } else {
            i = 1;
        }
        return new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("code", 1), TuplesKt.to("show", Integer.valueOf(z ? 1 : 0)), TuplesKt.to("isAuthorization", Integer.valueOf(i)), TuplesKt.to("status", str)));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C300110Bio c300110Bio, CallContext context) {
        IBaseUser currentUser;
        boolean z;
        Integer numLIZ;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        C300110Bio params = c300110Bio;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        String strLIZJ = params.LIZJ();
        boolean z2 = false;
        int i = 1;
        if (Intrinsics.areEqual(strLIZIZ, FetchV3Method.METHOD_GET)) {
            Context context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService.user()) != null) {
                currentUser = iMiddlewareUserCenterUser2.getCurrentUser();
            } else {
                currentUser = null;
            }
            IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService2.user()) != null && iMiddlewareUserCenterUser.LIZ() && LiveFlavorUtils.isDouyin && currentUser != null && currentUser.getSecret() == 1) {
                z = false;
            } else {
                z = true;
            }
            if (LiveFlavorUtils.isDouyin && (((numLIZ = InterfaceC300120Bip.LIZIZ.LIZ()) == null || numLIZ.intValue() != 1) && !InterfaceC300120Bip.LIZJ.LIZ().booleanValue() && InterfaceC300120Bip.LIZ.LIZ().intValue() <= 3)) {
                z2 = z;
            }
            finishWithResult(LJIIIIZZ(context2, z2));
            PluginProperty<Integer> pluginProperty = InterfaceC300120Bip.LIZ;
            C289910BHu.LJ(pluginProperty, Integer.valueOf(pluginProperty.LIZ().intValue() + 1));
            return;
        }
        if (Intrinsics.areEqual(strLIZIZ, "set")) {
            Context context3 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            PluginProperty<Integer> pluginProperty2 = InterfaceC300120Bip.LIZIZ;
            if (!Intrinsics.areEqual(strLIZJ, "open")) {
                if (Intrinsics.areEqual(strLIZJ, "close")) {
                    i = 0;
                } else {
                    throw new IllegalArgumentException("Invalid parameter - value");
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, numValueOf);
            PluginProperty<Integer> pluginProperty3 = InterfaceC300120Bip.LIZ;
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, 0);
            finishWithResult(LJIIIIZZ(context3, Intrinsics.areEqual(strLIZJ, "open")));
            return;
        }
        throw new IllegalArgumentException("Invalid parameter - type");
    }
}
