package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X5J, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X5J extends AbstractC19823812aX<View> {
    public static final Keva b = Keva.getRepo("head_pose_guide_repo");

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Keva keva = b;
        keva.storeInt("head_pose_guide_show_times", keva.getInt("head_pose_guide_show_times", 0) + 1);
        View view = (View) PopViewManager.LIZLLL("VRDetailHeadPoseGuideTrigger");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLIZJ);
            builder.setNeedArrow(true);
            builder.setArrowOffset(C23573095k.LIZIZ(CameraPositionSearchWaitTime.DEFAULT));
            builder.setTextSize(12.0f);
            builder.setUseDefaultView(true);
            builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
            builder.LJFF = true;
            builder.setOutSideTouchable(true);
            builder.setXOffset(C23573095k.LIZLLL(-170));
            builder.setYOffset(C23573095k.LIZLLL(-11));
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
            builder.setBubbleText("点击固定当前视角，再次点击取消");
            DuxPopover duxPopoverBuild = builder.build();
            duxPopoverBuild.setFocusable(false);
            duxPopoverBuild.show(view, 48, false);
            return duxPopoverBuild.getContentView();
        }
        return null;
    }
}
