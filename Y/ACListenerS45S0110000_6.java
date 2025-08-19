package Y;

import X.C0C8B;
import X.InterfaceC292650BSi;
import android.content.DialogInterface;
import android.widget.Switch;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes52.dex */
public class ACListenerS45S0110000_6 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS45S0110000_6(VideoTalkSettingFragment videoTalkSettingFragment, boolean z, int i) {
        this.$t = i;
        this.l0 = videoTalkSettingFragment;
        this.z1 = z;
    }

    public static final void onClick$2(ACListenerS45S0110000_6 aCListenerS45S0110000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((VideoTalkSettingFragment) aCListenerS45S0110000_6.l0).IV(aCListenerS45S0110000_6.z1);
    }

    public static final void onClick$3(ACListenerS45S0110000_6 aCListenerS45S0110000_6, DialogInterface dialogInterface, int i) {
        VideoTalkSettingFragment videoTalkSettingFragment = (VideoTalkSettingFragment) aCListenerS45S0110000_6.l0;
        videoTalkSettingFragment.v = true;
        ((Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoTalkSettingFragment.JV(), R.id.zos)).setChecked(true ^ aCListenerS45S0110000_6.z1);
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS45S0110000_6 aCListenerS45S0110000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.close();
        }
        if (LinkPanelUtilKt.LIZIZ.LIZ()) {
            VideoTalkSettingFragment videoTalkSettingFragment = (VideoTalkSettingFragment) aCListenerS45S0110000_6.l0;
            boolean z = aCListenerS45S0110000_6.z1;
            if (videoTalkSettingFragment.v) {
                videoTalkSettingFragment.v = false;
            } else {
                videoTalkSettingFragment.UV(z);
                videoTalkSettingFragment.IV(z);
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f119b0e);
        }
        LinkPanelUtilKt.LJJIIZ(((VideoTalkSettingFragment) aCListenerS45S0110000_6.l0).r, "confirm");
    }

    public static final void onClick$1(ACListenerS45S0110000_6 aCListenerS45S0110000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.close();
        }
        if (LinkPanelUtilKt.LIZIZ.LIZ()) {
            ((Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((VideoTalkSettingFragment) aCListenerS45S0110000_6.l0).JV(), R.id.zos)).setChecked(!aCListenerS45S0110000_6.z1);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f119b0e);
        }
        LinkPanelUtilKt.LJJIIZ(((VideoTalkSettingFragment) aCListenerS45S0110000_6.l0).r, "confirm");
    }
}
