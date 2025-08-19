package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.abtest.ImChatBgFullScreenAdvanceExperiment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewActivity;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553040Lfn {
    public static void LIZ(FragmentActivity activity, WallpaperPreviewData data, String conversationId, int i, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (ImChatBgFullScreenAdvanceExperiment.LIZIZ()) {
            if (!data.isValidV1()) {
                return;
            }
        } else if (!data.isValid()) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) WallpaperPreviewActivity.class);
        intent.putExtra("key_conversationId", conversationId);
        intent.putExtra("data", data);
        intent.putExtra("enter_from", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
    }
}
