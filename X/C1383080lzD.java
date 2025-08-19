package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.face2face.group.Face2FacePermissionActivity;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383080lzD {
    public static void LIZ(Context context, String enterFrom, String str, String str2, HashMap map, HashMap map2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intent intent = new Intent(context, (Class<?>) Face2FacePermissionActivity.class);
        intent.putExtra("enter_from", enterFrom);
        intent.putExtra("enter_type", -1);
        intent.putExtra("face_to_face_enter_from_log", str);
        intent.putExtra("face_to_face_enter_method_log", str2);
        intent.putExtra("ext_mob_params", map);
        intent.putExtra("ext_params", map2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
