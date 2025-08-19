package Y;

import X.C0HZA;
import X.C0WH4;
import X.C0WH5;
import X.C826450WNk;
import X.C830640WbT;
import android.content.Context;
import android.content.DialogInterface;
import android.view.animation.Animation;
import com.bytedance.android.gamecp.common.ui.LiveDialog;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.widget.view.BaseSysPermissionDialog;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuRemoteGuideAB;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuActionBubble;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.frame.DanmakuDetailPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DanmakuQuickSettingPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DanmakuSettingPanelVM;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ADListenerS429S0200000_20 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onDismiss$4(ADListenerS429S0200000_20 aDListenerS429S0200000_20, DialogInterface dialogInterface) {
        BaseSysPermissionDialog.m653onCreate$lambda2$lambda1((BaseSysPermissionDialog) aDListenerS429S0200000_20.l0, (C0WH4) aDListenerS429S0200000_20.l1, dialogInterface);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$0(ADListenerS429S0200000_20 aDListenerS429S0200000_20, DialogInterface dialogInterface) {
        ((C826450WNk) aDListenerS429S0200000_20.l0).getClass();
        Animation animation = ((LiveDialog) aDListenerS429S0200000_20.l1).mLoadingAnimation;
        if (animation != null && !animation.hasEnded()) {
            ((LiveDialog) aDListenerS429S0200000_20.l1).mLoadingAnimation.cancel();
        }
    }

    public static final void onDismiss$2(ADListenerS429S0200000_20 aDListenerS429S0200000_20, DialogInterface dialogInterface) {
        DanmakuActionBubble danmakuActionBubble = (DanmakuActionBubble) aDListenerS429S0200000_20.l0;
        C830640WbT.LIZ(danmakuActionBubble.LIZ, danmakuActionBubble.LIZIZ).LIZ((DanmakuDetailPanel) aDListenerS429S0200000_20.l1);
    }

    public static final void onDismiss$1(ADListenerS429S0200000_20 aDListenerS429S0200000_20, DialogInterface dialogInterface) {
        Function1<String, Unit> function1;
        String tag = ((com.bytedance.android.push.permission.boot.view.BaseSysPermissionDialog) aDListenerS429S0200000_20.l1).getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on dialog dismiss,activeDismissed:");
        sb.append(((com.bytedance.android.push.permission.boot.view.BaseSysPermissionDialog) aDListenerS429S0200000_20.l1).getActiveDismissed());
        C0HZA.LIZIZ(tag, StringBuilderCache.release(sb));
        if (!((com.bytedance.android.push.permission.boot.view.BaseSysPermissionDialog) aDListenerS429S0200000_20.l1).getActiveDismissed() && (function1 = ((C0WH5) aDListenerS429S0200000_20.l0).LJI) != null) {
            function1.invoke("user dismiss");
        }
    }

    public static final void onDismiss$3(ADListenerS429S0200000_20 aDListenerS429S0200000_20, DialogInterface dialogInterface) {
        Context applicationContext;
        Context applicationContext2;
        if (DanmakuRemoteGuideAB.LIZ() && !((DanmakuSettingPanelVM) aDListenerS429S0200000_20.l0).f && !((DanmakuQuickSettingPanel) aDListenerS429S0200000_20.l1).leaveToastCounter.LIZIZ()) {
            if (PadLongPressSpeedExperiment.LIZ().LIZ()) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context context = ((DanmakuQuickSettingPanel) aDListenerS429S0200000_20.l1).getContext();
                if (context != null && (applicationContext2 = context.getApplicationContext()) != null) {
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext2, "点击更多按钮可以修改弹幕设置", null, null, 0, false, null, false, 252, null);
                } else {
                    return;
                }
            } else {
                DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                Context context2 = ((DanmakuQuickSettingPanel) aDListenerS429S0200000_20.l1).getContext();
                if (context2 == null || (applicationContext = context2.getApplicationContext()) == null) {
                    return;
                } else {
                    DuxToastV2.makeShowSystemToast$default(duxToastV22, applicationContext, "长按视频可修改弹幕设置", null, null, 0, false, null, false, 252, null);
                }
            }
            ((DanmakuQuickSettingPanel) aDListenerS429S0200000_20.l1).leaveToastCounter.LIZ();
        }
    }

    public ADListenerS429S0200000_20(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
