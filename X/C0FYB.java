package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.detail.ImAvatarPreviewActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYB, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FYB {
    public static void LIZ(Activity activity, String str, Boolean bool) {
        Float fValueOf = Float.valueOf(1.0f);
        Boolean bool2 = Boolean.FALSE;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ImAvatarPreviewActivity.e = null;
        Intent intent = new Intent(activity, (Class<?>) ImAvatarPreviewActivity.class);
        intent.putExtra("conversationId", str);
        intent.putExtra("show_menu", bool);
        intent.putExtra("wh_ratio", fValueOf);
        intent.putExtra("is_half", bool2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 235);
    }
}
