package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.profile.FormatChatProfileActivity;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C399010Fdw {
    public static void LIZ(Activity context, IMUser user, FormatRoom formatRoom, boolean z, Bundle logExtra, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intent intent = new Intent(context, (Class<?>) FormatChatProfileActivity.class);
        intent.putExtra("simple_uesr", user);
        if (formatRoom != null) {
            intent.putExtra("format_room", formatRoom);
        }
        intent.putExtra("isAnchor", z);
        intent.putExtra("is_stranger", false);
        intent.putExtra("is_author_supporter", false);
        intent.putExtra("log_extra", logExtra);
        intent.putExtra("from_user_sec_uid", user.getSecUid());
        intent.putExtra("from_user_uid", user.getUid());
        intent.putExtra("follow_status", i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(context, intent, 1);
        C1754270vdu.LIZ().LJI();
    }
}
