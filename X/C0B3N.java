package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0B3N, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B3N {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Intent intent) {
        Bundle bundle;
        Bundle enterLiveExtra;
        Bundle extras = intent.getExtras();
        if (extras == null || (bundle = extras.getBundle("live_play_params")) == null || (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) == null) {
            return "";
        }
        return enterLiveExtra.getString("gd_label", "");
    }

    public static void LIZIZ(Context context, Bundle bundle) {
        Intent intent;
        if (!(context instanceof Activity) || bundle == null || (intent = ((Activity) context).getIntent()) == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("gd_label");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = LIZ(intent);
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            bundle.putString("gd_label", stringExtra);
        }
    }

    public static void LIZJ(Context context, Map map) {
        Intent intent;
        if (!(context instanceof Activity) || (intent = ((Activity) context).getIntent()) == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("gd_label");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = LIZ(intent);
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            ((HashMap) map).put("gd_label", stringExtra);
        }
    }

    public static void LIZLLL(String str, Map map) {
        Object obj;
        String definition;
        int iLIZ;
        if (!TextUtils.isEmpty(str) && !str.startsWith("livesdk_") && !"live_enter".equals(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livesdk_");
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        map.put("sdk_version", String.valueOf(C468020IGv.LIZ));
        map.put("_param_live_platform", "live");
        C277790Anu.LIZIZ().getClass();
        boolean z = C277790Anu.LIZLLL;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_first_start", obj);
        InterfaceC281700AuD interfaceC281700AuD = C277790Anu.LIZIZ().LIZ;
        if (interfaceC281700AuD == null) {
            definition = "";
        } else {
            definition = interfaceC281700AuD.getDefinition();
        }
        map.put("definition", definition);
        InterfaceC276940AmX interfaceC276940AmX = C277790Anu.LIZIZ().LIZJ;
        if (interfaceC276940AmX == null) {
            iLIZ = -1;
        } else {
            iLIZ = interfaceC276940AmX.LIZ();
        }
        map.put("downstream_throughput_kbps", String.valueOf(iLIZ));
        map.put("net_quality", String.valueOf(C277790Anu.LIZIZ().LIZ()));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(FoldScreenUtils.LIZ());
        sb2.append("");
        map.put("fold_state", StringBuilderCache.release(sb2));
        if (!FoldScreenUtils.LJFF()) {
            str2 = "0";
        }
        map.put("is_fold", str2);
        C308730Bwi.a.f9(str, map);
        LiveFeedContext.hostService().log().logV3(str, map);
    }
}
