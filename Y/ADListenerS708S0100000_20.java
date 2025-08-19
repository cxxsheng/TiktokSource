package Y;

import X.C0WEG;
import X.C0WEI;
import X.C0WXV;
import X.InterfaceC823860WDl;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.TextView;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.MaskedFullscreenDialogFragment;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuRemoteGuideAB;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListPortraitPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuSettingPanel;
import com.ss.android.ugc.aweme.ml.video.annie.AnnieBottomSheetDialog;
import com.ss.android.ugc.aweme.pad_api.experiment.PadCoreSceneSplitScreenFixExperiment;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.setting.theme.CustomOptionBottomFragment;
import com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public class ADListenerS708S0100000_20 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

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
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
            case 8:
                onDismiss$8(this, dialogInterface);
                break;
            case 9:
                onDismiss$9(this, dialogInterface);
                break;
            case 10:
                onDismiss$10(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$2(ADListenerS708S0100000_20 aDListenerS708S0100000_20, DialogInterface dialogInterface) {
        ((Function0) aDListenerS708S0100000_20.l0).invoke();
    }

    public ADListenerS708S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$1(ADListenerS708S0100000_20 aDListenerS708S0100000_20, DialogInterface dialogInterface) {
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIILJJIL((BaseGamePromoteDialogV2) aDListenerS708S0100000_20.l0);
    }

    public static final void onDismiss$10(ADListenerS708S0100000_20 aDListenerS708S0100000_20, DialogInterface dialogInterface) {
        ((PopupToast) aDListenerS708S0100000_20.l0).LJIILLIIL.invoke(Boolean.FALSE);
    }

    public static final void onDismiss$3(ADListenerS708S0100000_20 aDListenerS708S0100000_20, DialogInterface dialogInterface) {
        InterfaceC823860WDl interfaceC823860WDl = ((MaskedFullscreenDialogFragment) aDListenerS708S0100000_20.l0).callBack;
        if (interfaceC823860WDl != null) {
            interfaceC823860WDl.onHide();
        }
    }

    public static final void onDismiss$4(ADListenerS708S0100000_20 aDListenerS708S0100000_20, DialogInterface dialogInterface) {
        ((DanmakuBlockingWordsListPortraitPanel) aDListenerS708S0100000_20.l0).getDanConfigAdapter().LJFF();
    }

    public static final void onDismiss$7(ADListenerS708S0100000_20 aDListenerS708S0100000_20, DialogInterface dialogInterface) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XYB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                if (mPFTabChangeAbility != null) {
                    mPFTabChangeAbility.bH0(C0XYJ.LJFF);
                }
            }
        });
        if (PadCoreSceneSplitScreenFixExperiment.LIZ()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Observer observer = (Observer) ((Ref.ObjectRef) aDListenerS708S0100000_20.l0).element;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
        }
    }

    public static final void onDismiss$8(ADListenerS708S0100000_20 aDListenerS708S0100000_20, DialogInterface dialogInterface) {
        int currentSettingText;
        TextView textView = (TextView) ((ThemeSwitchActivity) aDListenerS708S0100000_20.l0)._$_findCachedViewById(R.id._1qn_res_0x7f0ab460);
        CustomOptionBottomFragment customOptionBottomFragment = ((ThemeSwitchActivity) aDListenerS708S0100000_20.l0).l;
        if (customOptionBottomFragment != null) {
            currentSettingText = customOptionBottomFragment.getCurrentSettingText();
        } else {
            currentSettingText = 0;
        }
        textView.setText(currentSettingText);
    }

    public static final void onDismiss$9(ADListenerS708S0100000_20 aDListenerS708S0100000_20, DialogInterface dialogInterface) {
        C0WEG c0weg;
        C0WEI c0wei = (C0WEI) aDListenerS708S0100000_20.l0;
        if (!c0wei.f && (c0weg = c0wei.b.LIZLLL) != null) {
            c0weg.LIZ(c0wei.getSelectedIndex());
        }
        ((C0WEI) aDListenerS708S0100000_20.l0).f = false;
    }

    public static final void onDismiss$0(ADListenerS708S0100000_20 aDListenerS708S0100000_20, DialogInterface dialogInterface) {
        Iterator<T> it = ((BaseGamePromoteDialogV2) aDListenerS708S0100000_20.l0).dismissListenerList.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ((BaseGamePromoteDialogV2) aDListenerS708S0100000_20.l0).dismissListenerList.clear();
    }

    public static final void onDismiss$6(ADListenerS708S0100000_20 aDListenerS708S0100000_20, DialogInterface dialogInterface) {
        ((AnnieBottomSheetDialog) aDListenerS708S0100000_20.l0).getDialogListener();
        DialogInterface.OnDismissListener onDismissListener = ((AnnieBottomSheetDialog) aDListenerS708S0100000_20.l0).originDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        List<C0WXV> queryResolver = ((AnnieBottomSheetDialog) aDListenerS708S0100000_20.l0).getQueryResolver();
        AnnieBottomSheetDialog annieBottomSheetDialog = (AnnieBottomSheetDialog) aDListenerS708S0100000_20.l0;
        Iterator<T> it = queryResolver.iterator();
        while (it.hasNext()) {
            ((C0WXV) it.next()).LIZ(annieBottomSheetDialog);
        }
    }

    public static final void onDismiss$5(ADListenerS708S0100000_20 aDListenerS708S0100000_20, DialogInterface dialogInterface) {
        Context applicationContext;
        Context applicationContext2;
        ConfigContentBean configContentBeanLJIIZILJ = ((DanmakuSettingPanel) aDListenerS708S0100000_20.l0).getDanConfigAdapter().LJIIZILJ();
        if (!Intrinsics.areEqual(configContentBeanLJIIZILJ, ((DanmakuSettingPanel) aDListenerS708S0100000_20.l0).snapshotBefore)) {
            ((DanmakuSettingPanel) aDListenerS708S0100000_20.l0).getDanConfigAdapter().LJIIIIZZ(configContentBeanLJIIZILJ, null, "setting_panel");
            ((DanmakuSettingPanel) aDListenerS708S0100000_20.l0).doMobSetting(configContentBeanLJIIZILJ);
        }
        if (DanmakuRemoteGuideAB.LIZ()) {
            DanmakuSettingPanel danmakuSettingPanel = (DanmakuSettingPanel) aDListenerS708S0100000_20.l0;
            if (!danmakuSettingPanel.jumping2NextPageAfterDismiss && !danmakuSettingPanel.leaveToastCounter.LIZIZ()) {
                if (PadLongPressSpeedExperiment.LIZ().LIZ()) {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context context = ((DanmakuSettingPanel) aDListenerS708S0100000_20.l0).getContext();
                    if (context != null && (applicationContext2 = context.getApplicationContext()) != null) {
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext2, "点击更多按钮可以修改弹幕设置", null, null, 0, false, null, false, 252, null);
                    } else {
                        return;
                    }
                } else {
                    DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                    Context context2 = ((DanmakuSettingPanel) aDListenerS708S0100000_20.l0).getContext();
                    if (context2 == null || (applicationContext = context2.getApplicationContext()) == null) {
                        return;
                    } else {
                        DuxToastV2.makeShowSystemToast$default(duxToastV22, applicationContext, "长按视频可修改弹幕设置", null, null, 0, false, null, false, 252, null);
                    }
                }
                ((DanmakuSettingPanel) aDListenerS708S0100000_20.l0).leaveToastCounter.LIZ();
            }
        }
    }
}
