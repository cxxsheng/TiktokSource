package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketAfterPublishDialog;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0fqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147120fqd {
    @JvmStatic
    public static void LIZ(FragmentActivity fragmentActivity, C1147290fqu c1147290fqu, Aweme aweme) {
        String str;
        IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
        PopType popType = PopType.POP_TYPE_NATIVE;
        PopKey popKey = PopKey.VIDEO_RED_PACK_PUBLISH;
        iGoldBoosterDialogLIZ.mobTriggerEvent(null, new C0WJ2(popType, popKey.getValue(), -1), false);
        if (fragmentActivity != null) {
            if (fragmentActivity.isFinishing()) {
                str = "activity is finish";
            } else {
                EventBusWrapper.post(new C1147160fqh());
                VideoRedPacketAfterPublishDialog videoRedPacketAfterPublishDialog = new VideoRedPacketAfterPublishDialog();
                videoRedPacketAfterPublishDialog.setData(c1147290fqu, aweme);
                videoRedPacketAfterPublishDialog.show(fragmentActivity.getSupportFragmentManager(), "tag_video_red_packet_after_publish");
                return;
            }
        } else {
            str = "activity is null";
        }
        iGoldBoosterDialogLIZ.mobShowFailureEvent(str, new C0WJ2(popType, popKey.getValue(), -1), false);
    }
}
