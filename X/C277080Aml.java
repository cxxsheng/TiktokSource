package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.AdDataParams;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Aml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277080Aml {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZIZ(HashMap<String, String> adInfoMap) throws JSONException {
        Intrinsics.checkNotNullParameter(adInfoMap, "adInfoMap");
        JSONObject jSONObject = new JSONObject();
        String str = adInfoMap.get("rit");
        if (str != null) {
            jSONObject.put("rit", str);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @JvmStatic
    public static final PluginProperty<Boolean> LJFF(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_card_shown_");
        sb.append(key);
        return new PluginProperty<>(StringBuilderCache.release(sb), Boolean.FALSE);
    }

    @JvmStatic
    public static final PluginProperty<Boolean> LJI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_first_show_fold_transform_widget_");
        sb.append(key);
        return new PluginProperty<>(StringBuilderCache.release(sb), Boolean.TRUE);
    }

    @JvmStatic
    public static final PluginProperty<Boolean> LJII(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_first_show_unfold_transform_widget_");
        sb.append(key);
        return new PluginProperty<>(StringBuilderCache.release(sb), Boolean.TRUE);
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(LiveMode liveMode) {
        if (liveMode == null || !LiveFlavorUtils.isDouyin) {
            return false;
        }
        if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.SCREEN_RECORD && liveMode != LiveMode.THIRD_PARTY && liveMode != LiveMode.AUDIO) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final PluginProperty<Boolean> LJIIIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transform_widget_fold_pop_up_shown_");
        sb.append(key);
        return new PluginProperty<>(StringBuilderCache.release(sb), Boolean.FALSE);
    }

    @JvmStatic
    public static final PluginProperty<Boolean> LJIIJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transform_widget_unfold_pop_up_shown_");
        sb.append(key);
        return new PluginProperty<>(StringBuilderCache.release(sb), Boolean.FALSE);
    }

    @JvmStatic
    public static final String LIZ(AdDataParams adDataParam) throws JSONException {
        String strOptString = GeckoXAdapter.INVALID_BUCKET_ID;
        Intrinsics.checkNotNullParameter(adDataParam, "adDataParam");
        JSONObject jSONObject = new JSONObject();
        try {
            strOptString = new JSONObject(adDataParam.getLog_extra()).optString("rit", GeckoXAdapter.INVALID_BUCKET_ID);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.liv67", "gadexd", "java/lang/Exception", ProfileManager.VERSION);
        }
        jSONObject.put("rit", strOptString);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static HashMap LJ(Room room) {
        String strBuildPullUrl;
        String str;
        User owner;
        String nickName;
        User owner2;
        ImageModel avatarThumb;
        List<String> list;
        HashMap map = new HashMap();
        String str2 = "";
        if (room == null || (strBuildPullUrl = room.buildPullUrl()) == null) {
            strBuildPullUrl = "";
        }
        map.put("live_url", strBuildPullUrl);
        Long lValueOf = null;
        if (room == null || (owner2 = room.getOwner()) == null || (avatarThumb = owner2.getAvatarThumb()) == null || (list = avatarThumb.mUrls) == null || !(!list.isEmpty()) || (str = list.get(0)) == null) {
            str = "";
        }
        map.put("live_user_avatar", str);
        if (room != null && (owner = room.getOwner()) != null && (nickName = owner.getNickName()) != null) {
            str2 = nickName;
        }
        map.put("live_user_name", str2);
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        }
        map.put("live_room_id", String.valueOf(lValueOf));
        return map;
    }

    @JvmStatic
    public static final String LIZJ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("logExtra", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("creativeID", str2);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @JvmStatic
    public static final void LIZLLL(Bundle bundle, String extraStr) {
        boolean z;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(extraStr, "extraStr");
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(extraStr);
            String strOptString = jSONObject.optString("category_detail");
            String strOptString2 = jSONObject.optString("new_filter_words");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() <= 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
            }
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() > 0) {
            }
            bundle.putSerializable("extra_params_live_ad_enter_room", map);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ut.liv67", "hadenexp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
