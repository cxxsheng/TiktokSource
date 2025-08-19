package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECLiveBoxOptimize;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0O2K, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O2K {
    @JvmStatic
    public static void LIZ(Map params, long j, String streamData, Context context, View outerView) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(outerView, "outerView");
        Object obj = params.get("schema");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (j != 0 && !TextUtils.isEmpty(streamData) && str != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://webcast_room", false, 2, null)) {
                C923160a1P c923160a1PLIZIZ = LIZIZ(params, str, outerView, j, streamData, context);
                LiveOuterService.LLLLLLIL().LJJLIL();
                C620150ODy.LIZ.LIZJ(c923160a1PLIZIZ);
            } else {
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme://aweme/detaillist", false, 2, null)) {
                    return;
                }
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                detailFeedRouterBuildRoute.withUrl(str);
                detailFeedRouterBuildRoute.open();
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @JvmStatic
    public static C923160a1P LIZIZ(Map map, String str, View outerView, long j, String str2, Context context) {
        boolean z;
        String str3;
        String strLIZ;
        Intrinsics.checkNotNullParameter(outerView, "outerView");
        Intrinsics.checkNotNullParameter(context, "context");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str4 = null;
        if (z || !StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://webcast_room", false, 2, null)) {
            return null;
        }
        Bundle bundle = new Bundle();
        ECLiveBoxOptimize.LIZ.getClass();
        Lazy lazy = ECLiveBoxOptimize.LIZIZ;
        if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) {
            bundle.putString("live.intent.extra.PULL_STREAM_DATA", str2);
            bundle.putString("live.intent.extra.PULL_SHARE_URL", str2);
            bundle.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", "origin");
            bundle.putLong("live.intent.extra.ROOM_ID", j);
        }
        Uri uri = Uri.parse(str);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        String str5 = "";
        String str6 = "";
        String str7 = "";
        String str8 = "";
        String str9 = "";
        for (String str10 : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str10);
            if (queryParameter != null && (strLIZ = C550160Lb9.LIZ(queryParameter)) != null) {
                if (str10 != null) {
                    switch (str10.hashCode()) {
                        case -2012801195:
                            if (str10.equals("log_extra")) {
                                str9 = strLIZ;
                                break;
                            }
                            break;
                        case -358273109:
                            if (str10.equals("creative_id")) {
                                str6 = strLIZ;
                                break;
                            }
                            break;
                        case -147132913:
                            if (str10.equals("user_id")) {
                                str7 = strLIZ;
                                break;
                            }
                            break;
                        case 502755361:
                            if (str10.equals("sec_user_id")) {
                                str8 = strLIZ;
                                break;
                            }
                            break;
                        case 1337020202:
                            if (str10.equals("enter_from_merge")) {
                                str4 = strLIZ;
                                break;
                            }
                            break;
                    }
                }
                bundle.putString(str10, strLIZ);
            }
        }
        User user = new User();
        user.roomId = j;
        user.roomData = str2;
        user.setUid(str7);
        user.setSecUid(str8);
        if (str9.length() > 0 && str6.length() > 0) {
            bundle.putBoolean("enter_from_effect_ad", true);
            HashMap map2 = new HashMap();
            map2.put("value", str6);
            map2.put("log_extra", str9);
            bundle.putSerializable("live_effect_ad_log_extra_map", map2);
        }
        if (map != null && map.containsKey("animationType")) {
            Object obj = map.get("animationType");
            if ((obj instanceof String) && (str3 = (String) obj) != null) {
                str5 = str3;
            }
        }
        if (TextUtils.equals("alpha", str5)) {
            bundle.putString("animationType", str5);
        }
        C923160a1P c923160a1P = new C923160a1P(context, user);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = str4;
        abstractC922680a0d.LJII = bundle;
        ECLiveBoxOptimize.LIZ.getClass();
        if (((Number) ECLiveBoxOptimize.LIZIZ.getValue()).intValue() == 1 && !TextUtils.equals("alpha", str5)) {
            c923160a1P.LIZLLL = outerView;
        }
        return c923160a1P;
    }
}
