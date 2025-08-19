package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.fund.base.RedPacketFullEmojiActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0jmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298250jmO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1298230jmM params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!StringExtKt.isNotNullOrEmpty(params.LIZ)) {
            C1AYN.LJII("context or emojiSourceName is null or empty", false, params);
            InterfaceC1297890jlo interfaceC1297890jlo = params.LIZLLL;
            if (interfaceC1297890jlo != null) {
                interfaceC1297890jlo.LIZ(false);
                return;
            }
            return;
        }
        if (!StringExtKt.isNotNullOrEmpty(params.LIZ)) {
            C1AYN.LJII("context or emojiSourceName is null or empty", false, params);
            InterfaceC1297890jlo interfaceC1297890jlo2 = params.LIZLLL;
            if (interfaceC1297890jlo2 != null) {
                interfaceC1297890jlo2.LIZ(false);
                return;
            }
            return;
        }
        RedPacketFullEmojiActivity.e = params;
        Activity topActivity = ActivityStack.getTopActivity();
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            if (topActivity == null) {
                return;
            }
        } else {
            topActivity = activityLJ;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(topActivity, new Intent(topActivity, (Class<?>) RedPacketFullEmojiActivity.class));
    }

    public static void LIZ(FragmentActivity ctx, String str) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            IMExtKt.LJIIJJI(ctx, new ALambdaS178S1100000_1((Context) ctx, str, 29), 50L);
        }
    }
}
