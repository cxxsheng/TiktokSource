package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oe8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485330oe8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZ = LivePluginProperties.REQUEST_USER_CONSUME_INFO_TIME_STAMP.LIZ();
        Intrinsics.checkNotNull(lLIZ);
        if (jCurrentTimeMillis - lLIZ.longValue() > new SSettingKey<Long>() { // from class: X.04Tw
        }.getValue().longValue() * 1000) {
            HashMap<String, String> map = new HashMap<>();
            IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
            Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
            map.put("target_uid", currentUser.getIdString());
            map.put("user_open_id", currentUser.getIdString());
            map.put("packed_level", "2");
            map.put("request_from", "gift_effect_config");
            String secUid = currentUser.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            map.put("sec_target_uid", secUid);
            Intrinsics.checkNotNullExpressionValue(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().queryUserWithParamsMap(map).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(302), MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(303), MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)), "subscribe(...)");
        }
    }

    public static void LIZIZ(int i) {
        PluginProperty<Integer> pluginProperty = LivePluginProperties.ROOM_NOTIFY_MESSAGE_SHOWED_COUNT;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, 0);
        PluginProperty<Long> pluginProperty2 = LivePluginProperties.REQUEST_USER_CONSUME_INFO_TIME_STAMP;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, lValueOf);
        PluginProperty<Integer> pluginProperty3 = LivePluginProperties.REQUEST_USER_CONSUME_INFO_LEVEL;
        Integer numValueOf = Integer.valueOf(i);
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, numValueOf);
    }
}
