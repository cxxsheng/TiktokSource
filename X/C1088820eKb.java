package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LifecycleDialogFragment;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088820eKb {
    public static void LIZ(SharePackage sharePackage, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!sharePackage.getExtras().getBoolean("enable_match_room_dialog_anim", false)) {
            CrashlyticsWrapper.log(4, "LiveSharePackage", "KEY_ENABLE_MATCH_ROOM_DIALOG_ANIM value is false,do not need call dialog anim action");
        } else {
            LiveOuterService.LLLLLLIL().matchRoomOnDismissDialog(key);
        }
    }

    public static void LIZIZ(String key, SharePackage sharePackage, LifecycleDialogFragment lifecycleDialogFragment) {
        Bundle extras;
        Intrinsics.checkNotNullParameter(key, "key");
        boolean z = false;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            z = extras.getBoolean("enable_match_room_dialog_anim", false);
        }
        if (!z) {
            CrashlyticsWrapper.log(4, "LiveSharePackage", "KEY_ENABLE_MATCH_ROOM_DIALOG_ANIM value is false,do not need call dialog anim action");
        } else if (lifecycleDialogFragment == null) {
            CrashlyticsWrapper.log(6, "LiveSharePackage", "DialogFragment is null,do not need call dialog anim action");
        } else {
            LiveOuterService.LLLLLLIL().matchRoomOnShowDialog(key, lifecycleDialogFragment, (int) C085A.LIZ(380.0f));
        }
    }
}
