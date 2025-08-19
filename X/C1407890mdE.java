package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.notification.notificationsetting.api.NotificationSettingStatusApi;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mdE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1407890mdE {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final Map<String, Boolean> LIZJ;

    static {
        Map<String, Boolean> mapLIZ = LivePluginProperties.LIVE_NOTIFICATION_SETTING_SHOW.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
        LIZJ = mapLIZ;
    }

    public static void LIZIZ() {
        LIZ = false;
        Map<String, Boolean> map = LIZJ;
        map.put(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr(), Boolean.valueOf(LIZ));
        PluginProperty<Map<String, Boolean>> pluginProperty = LivePluginProperties.LIVE_NOTIFICATION_SETTING_SHOW;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, map);
    }

    @JvmStatic
    public static final boolean LIZ() {
        boolean zBooleanValue;
        Boolean bool = LIZJ.get(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        LIZ = zBooleanValue;
        if (!zBooleanValue && C07FO.LIZ.getValue().booleanValue() && !LIZIZ) {
            LIZIZ = true;
            ((NotificationSettingStatusApi) LiveClient.get().getService(NotificationSettingStatusApi.class)).getFollowPushStatus(1, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(320), 542), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(321), 542));
        }
        if (!LIZ || !C07FO.LIZ.getValue().booleanValue()) {
            return false;
        }
        return true;
    }
}
