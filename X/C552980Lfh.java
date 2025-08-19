package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImChatBgFullScreenAdvanceExperiment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewData;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewDialogFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552980Lfh {
    public static WallpaperPreviewDialogFragment LIZ(WallpaperPreviewData data, String conversationId, String str, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (ImChatBgFullScreenAdvanceExperiment.LIZIZ()) {
            if (!data.isValidV1()) {
                return null;
            }
        } else if (!data.isValid()) {
            return null;
        }
        WallpaperPreviewDialogFragment wallpaperPreviewDialogFragment = new WallpaperPreviewDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_conversationId", conversationId);
        bundle.putSerializable("data", data);
        bundle.putSerializable("enter_from", str);
        wallpaperPreviewDialogFragment.setArguments(bundle);
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WallpaperSettingDialogFragment bind chatRoomFragment : ");
        sb.append(fragmentManager);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        wallpaperPreviewDialogFragment.chatRoomFragmentManager = fragmentManager;
        return wallpaperPreviewDialogFragment;
    }
}
