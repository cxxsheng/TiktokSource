package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketShareDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0foF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145640foF {
    public static void LIZ(FragmentActivity fragmentActivity, Integer num, String str, C1147410fr6 c1147410fr6, C1147400fr5 c1147400fr5) {
        String str2;
        IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
        PopType popType = PopType.POP_TYPE_NATIVE;
        PopKey popKey = PopKey.VIDEO_RED_PACK_SHARE;
        iGoldBoosterDialogLIZ.mobTriggerEvent(null, new C0WJ2(popType, popKey.getValue(), -1), false);
        if (fragmentActivity != null) {
            if (fragmentActivity.isFinishing()) {
                str2 = "activity is finish";
            } else {
                VideoRedPacketShareDialog videoRedPacketShareDialog = new VideoRedPacketShareDialog();
                videoRedPacketShareDialog.setData(num, str, c1147410fr6, c1147400fr5);
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.add(videoRedPacketShareDialog, "tag_video_red_packet_share");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
        } else {
            str2 = "activity is null";
        }
        iGoldBoosterDialogLIZ.mobShowFailureEvent(str2, new C0WJ2(popType, popKey.getValue(), -1), false);
    }
}
