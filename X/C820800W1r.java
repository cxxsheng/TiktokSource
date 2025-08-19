package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.api.PrivacySettingApi;
import com.ss.android.ugc.aweme.setting.api.PrivacySettingInfoResponse;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820800W1r {
    public static final PrivacySettingApi LIZ;

    static {
        PrivacySettingApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PrivacySettingApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (PrivacySettingApi) objCreate;
    }

    @JvmStatic
    public static final Observable<PrivacySettingInfoResponse> LIZ() {
        HashMap map = new HashMap();
        Boolean bool = Boolean.TRUE;
        map.put("need_block_list_settings", bool);
        map.put("need_not_show_list_settings", bool);
        map.put("need_not_see_list_settings", bool);
        map.put("need_recent_dislike_list_settings", bool);
        if (C19362310iI.LIZIZ.LJJII()) {
            map.put("need_not_show_24story_list_settings", bool);
            map.put("need_not_see_24story_list_settings", bool);
        }
        if (C805902yc.LIZ()) {
            map.put("need_include_24story_private_settings", bool);
        }
        Observable<PrivacySettingInfoResponse> observableSubscribeOn = LIZ.getPrivateSettingInfo(map).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}
