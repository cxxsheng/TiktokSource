package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.model.Share$Request;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LGt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544440LGt {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(int i) {
        switch (i) {
            case 1:
            case 3:
            case 5:
                return "image";
            case 2:
            case 4:
                return UGCMonitor.TYPE_VIDEO;
            case 6:
                return "html";
            case 7:
            case 9:
            default:
                return "";
            case 8:
                return "invite_card";
            case 10:
                return "join_group";
            case 11:
                return "micro_app";
            case 12:
                return "dsp_music";
            case 13:
                return "system_share";
        }
    }

    public static Share$Request LIZ(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        Share$Request share$Request = new Share$Request();
        share$Request.fromBundle(bundle);
        return share$Request;
    }

    public static boolean LIZJ(ShareContext shareContext) {
        int shareMobType;
        if (shareContext == null || (shareMobType = shareContext.getShareMobType() & 61440) == 4096) {
            return false;
        }
        if (shareMobType != 8192 && (shareMobType == 12288 || shareMobType == 16384)) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (intent == null) {
            return;
        }
        String strLIZ = C545680LLn.LIZ(activity);
        if (C545680LLn.LIZJ(activity, strLIZ)) {
            String stringExtra = intent.getStringExtra("_aweme_open_sdk_params_caller_package");
            intent.putExtra("_aweme_open_sdk_params_caller_package", strLIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set package= ");
            sb.append(stringExtra);
            sb.append(", originPackage=");
            sb.append(stringExtra);
            C535900KtF.LJ("_SHARE", StringBuilderCache.release(sb));
        }
    }
}
