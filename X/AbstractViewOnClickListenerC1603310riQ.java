package X;

import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.interactivity.barrage.setting.LandscapeBarrageSettingDialog;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import t.TimonTransmit;

/* renamed from: X.0riQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractViewOnClickListenerC1603310riQ implements View.OnClickListener {
    public static boolean b = true;
    public static final RunnableC1603400riZ c = new Runnable() { // from class: X.0riZ
        @Override // java.lang.Runnable
        public final void run() {
            AbstractViewOnClickListenerC1603310riQ.b = true;
        }
    };
    public final long a = 1500;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (b) {
            b = false;
            TimonTransmit.android_view_View_postDelayed(view, c, this.a);
            C1603390riY c1603390riY = (C1603390riY) this;
            LandscapeBarrageSettingDialog landscapeBarrageSettingDialog = c1603390riY.d;
            landscapeBarrageSettingDialog.setting = landscapeBarrageSettingDialog.getDefaultSetting();
            LandscapeBarrageSettingDialog landscapeBarrageSettingDialog2 = c1603390riY.d;
            landscapeBarrageSettingDialog2.storeLocalSetting(landscapeBarrageSettingDialog2.setting);
            c1603390riY.d.alphaSeekBar.setOnSeekBarChangeListener(null);
            LandscapeBarrageSettingDialog landscapeBarrageSettingDialog3 = c1603390riY.d;
            landscapeBarrageSettingDialog3.setUIState(landscapeBarrageSettingDialog3.setting);
            LandscapeBarrageSettingDialog landscapeBarrageSettingDialog4 = c1603390riY.d;
            landscapeBarrageSettingDialog4.alphaSeekBar.setOnSeekBarChangeListener(landscapeBarrageSettingDialog4.onSeekBarChangeListener);
            c1603390riY.d.sendBarrageSettingDefultClick();
            ToastUtil.centerToast("已恢复默认设置");
        }
    }
}
