package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0O2L, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O2L {
    public static final C0O2L LIZ = new C0O2L();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void LIZ(Map params, long j, String streamData, Context context, IHybridLiveBoxView iHybridLiveBoxView, boolean z) {
        String str;
        String str2;
        String strLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = params.get("schema");
        C923160a1P c923160a1P = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (j != 0 && !TextUtils.isEmpty(streamData) && str != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://webcast_room", false, 2, null)) {
                if (str.length() != 0 && StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://webcast_room", false, 2, null)) {
                    Bundle bundle = new Bundle();
                    if (z) {
                        bundle.putString("live.intent.extra.PULL_STREAM_DATA", streamData);
                        bundle.putString("live.intent.extra.PULL_SHARE_URL", streamData);
                        bundle.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", "origin");
                    }
                    bundle.putLong("live.intent.extra.ROOM_ID", j);
                    Uri uri = Uri.parse(str);
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                    String str3 = "";
                    String str4 = null;
                    String str5 = "";
                    String str6 = "";
                    String str7 = "";
                    String str8 = "";
                    String str9 = "";
                    String str10 = "";
                    for (String str11 : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(str11);
                        if (queryParameter != null && (strLIZ = C550160Lb9.LIZ(queryParameter)) != null) {
                            if (str11 != null) {
                                switch (str11.hashCode()) {
                                    case -2012801195:
                                        if (str11.equals("log_extra")) {
                                            str5 = strLIZ;
                                            break;
                                        }
                                        break;
                                    case -1597562310:
                                        if (str11.equals("business_live_params")) {
                                            str9 = strLIZ;
                                            break;
                                        }
                                        break;
                                    case -358273109:
                                        if (str11.equals("creative_id")) {
                                            str10 = strLIZ;
                                            break;
                                        }
                                        break;
                                    case -147132913:
                                        if (str11.equals("user_id")) {
                                            str7 = strLIZ;
                                            break;
                                        }
                                        break;
                                    case 502755361:
                                        if (str11.equals("sec_user_id")) {
                                            str8 = strLIZ;
                                            break;
                                        }
                                        break;
                                    case 956646091:
                                        if (str11.equals("event_params")) {
                                            str6 = strLIZ;
                                            break;
                                        }
                                        break;
                                    case 1337020202:
                                        if (str11.equals("enter_from_merge")) {
                                            str4 = strLIZ;
                                            break;
                                        }
                                        break;
                                }
                            }
                            bundle.putString(str11, strLIZ);
                        }
                    }
                    User user = new User();
                    user.roomId = j;
                    user.roomData = streamData;
                    user.setUid(str7);
                    user.setSecUid(str8);
                    user.ecSchemaBusiness = str9;
                    user.ecSchemaEvent = str6;
                    if (str5.length() > 0 && str10.length() > 0) {
                        bundle.putBoolean("enter_from_effect_ad", true);
                        HashMap map = new HashMap();
                        map.put("value", str10);
                        map.put("log_extra", str5);
                        bundle.putSerializable("live_effect_ad_log_extra_map", map);
                    }
                    if (params.containsKey("animationType")) {
                        Object obj2 = params.get("animationType");
                        if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
                            str3 = str2;
                        }
                        if (TextUtils.equals("alpha", str3)) {
                            bundle.putString("animationType", str3);
                        }
                    }
                    bundle.putString("is_guess_instant", uri.getQueryParameter("is_guess_instant"));
                    c923160a1P = new C923160a1P(context, user);
                    AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                    abstractC922680a0d.LJ = str4;
                    abstractC922680a0d.LJII = bundle;
                    if (iHybridLiveBoxView != null) {
                        c923160a1P.LIZLLL = iHybridLiveBoxView;
                    }
                }
                LiveOuterService.LLLLLLIL().LJJLIL();
                C620150ODy.LIZ.LIZJ(c923160a1P);
                return;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, "aweme://aweme/detaillist", false, 2, null)) {
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                detailFeedRouterBuildRoute.withUrl(str);
                detailFeedRouterBuildRoute.open();
            }
        }
    }
}
