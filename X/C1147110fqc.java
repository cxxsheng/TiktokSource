package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketDialog;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0fqc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147110fqc {
    @JvmStatic
    public static void LIZIZ(FragmentActivity fragmentActivity, C1147270fqs c1147270fqs, InterfaceC1147390fr4 interfaceC1147390fr4) {
        String str;
        IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
        PopType popType = PopType.POP_TYPE_NATIVE;
        PopKey popKey = PopKey.VIDEO_RED_PACK;
        iGoldBoosterDialogLIZ.mobTriggerEvent(null, new C0WJ2(popType, popKey.getValue(), -1), false);
        if (fragmentActivity != null) {
            if (fragmentActivity.isFinishing()) {
                str = "activity is finish";
            } else {
                VideoRedPacketDialog videoRedPacketDialog = new VideoRedPacketDialog();
                videoRedPacketDialog.setData(c1147270fqs, 2);
                videoRedPacketDialog.setOnRedPacketDialogShowListener(interfaceC1147390fr4);
                videoRedPacketDialog.show(fragmentActivity.getSupportFragmentManager(), "tag_video_red_Packet_result");
                return;
            }
        } else {
            str = "activity is null";
        }
        iGoldBoosterDialogLIZ.mobShowFailureEvent(str, new C0WJ2(popType, popKey.getValue(), -1), false);
    }

    @JvmStatic
    public static void LIZ(FragmentActivity fragmentActivity, C1147270fqs c1147270fqs, InterfaceC1147390fr4 interfaceC1147390fr4, Boolean bool) {
        String str;
        IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
        PopType popType = PopType.POP_TYPE_NATIVE;
        PopKey popKey = PopKey.VIDEO_RED_PACK;
        iGoldBoosterDialogLIZ.mobTriggerEvent(null, new C0WJ2(popType, popKey.getValue(), -1), false);
        boolean zBooleanValue = false;
        if (fragmentActivity != null) {
            if (fragmentActivity.isFinishing()) {
                str = "activity is finish";
            } else {
                VideoRedPacketDialog videoRedPacketDialog = new VideoRedPacketDialog();
                videoRedPacketDialog.setData(c1147270fqs, 1);
                videoRedPacketDialog.setOnRedPacketDialogShowListener(interfaceC1147390fr4);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                videoRedPacketDialog.setClickTag(zBooleanValue);
                videoRedPacketDialog.show(fragmentActivity.getSupportFragmentManager(), "tag_video_red_packet");
                return;
            }
        } else {
            str = "activity is null";
        }
        iGoldBoosterDialogLIZ.mobShowFailureEvent(str, new C0WJ2(popType, popKey.getValue(), -1), false);
    }
}
