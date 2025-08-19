package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceExp;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSyncOpenTipDialogFragment;

/* renamed from: X.0LgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553490LgW {
    public static WallpaperSyncOpenTipDialogFragment LIZ(String str) {
        if (IMChatThemeEntranceExp.LIZ()) {
            return null;
        }
        WallpaperSyncOpenTipDialogFragment wallpaperSyncOpenTipDialogFragment = new WallpaperSyncOpenTipDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", str);
        wallpaperSyncOpenTipDialogFragment.setArguments(bundle);
        return wallpaperSyncOpenTipDialogFragment;
    }
}
