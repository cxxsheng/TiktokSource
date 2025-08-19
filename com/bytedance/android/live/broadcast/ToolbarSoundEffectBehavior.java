package com.bytedance.android.live.broadcast;

import X.AbstractC1128204Mr;
import X.AbstractC1799506uU;
import X.C06KB;
import X.C0XNL;
import X.C1435400nLb;
import X.C1437710nPK;
import X.C289910BHu;
import X.InterfaceC312150C5i;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.LiveSoundEffectDialogFragment;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.live.effect.soundeffect.SoundRepelContext;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvConflictScene;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ToolbarSoundEffectBehavior extends AbstractC1799506uU {
    public final EffectLiveBroadcastActivityProxy b;
    public SoundRepelContext c;
    public View d;
    public View e;
    public View f;
    public SoundRepelContext.SoundEffectState g;

    @Override // X.AbstractC1799506uU
    public final int LJ() {
        return R.id.red_dot;
    }

    public ToolbarSoundEffectBehavior(EffectLiveBroadcastActivityProxy mEffectLiveBroadcastActivityProxy) {
        Intrinsics.checkNotNullParameter(mEffectLiveBroadcastActivityProxy, "mEffectLiveBroadcastActivityProxy");
        this.b = mEffectLiveBroadcastActivityProxy;
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJFF(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarSoundEffectBehavior.class.getName());
            LJFF(this, view);
        }
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    public static void LJFF(ToolbarSoundEffectBehavior toolbarSoundEffectBehavior, View v) {
        int i;
        InterfaceC312150C5i interfaceC312150C5i;
        toolbarSoundEffectBehavior.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        SoundRepelContext.SoundEffectState soundEffectState = toolbarSoundEffectBehavior.g;
        if (soundEffectState == null) {
            i = -1;
        } else {
            i = C1437710nPK.LIZ[soundEffectState.ordinal()];
        }
        if (i == 1) {
            ToastUtil.centerToast(R.string.__res_0x7f11afc2);
        } else if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).requestConflictCheck(KtvConflictScene.SCENE_SOUND_EFFECT)) {
            EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = toolbarSoundEffectBehavior.b;
            effectLiveBroadcastActivityProxy.getClass();
            if (C06KB.LIZ.getValue().LIZLLL() && (interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class)) != null && interfaceC312150C5i.isConnected()) {
                ALogger.e("EffectLiveBroadcastActivityProxy", "external camera isConnected");
                ToastUtil.centerToast("相机连接过程中暂不支持设置");
            } else {
                List<String> list = LiveEffectContext.LJII;
                LiveEffectContextFactoryDelegate$Type type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                LiveSoundEffectHelper liveSoundEffectHelperLJII = C1435400nLb.LIZ(type).LIZIZ().LJII();
                if (liveSoundEffectHelperLJII != null) {
                    LiveSoundEffectDialogFragment.Companion.getClass();
                    Intrinsics.checkNotNullParameter(type, "type");
                    LiveSoundEffectDialogFragment liveSoundEffectDialogFragment = new LiveSoundEffectDialogFragment();
                    liveSoundEffectDialogFragment.soundHelper = liveSoundEffectHelperLJII;
                    liveSoundEffectDialogFragment.type = type;
                    effectLiveBroadcastActivityProxy.getClass();
                    FragmentManager supportFragmentManager = effectLiveBroadcastActivityProxy.a.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    liveSoundEffectDialogFragment.show(supportFragmentManager, "soundEffectDialogTag");
                }
            }
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SOUND_EFFECT_ENTRANCE_REDDOT;
            if (pluginProperty.LIZ().booleanValue()) {
                C289910BHu.LJ(pluginProperty, Boolean.FALSE);
            }
            LiveEffectContextFactoryDelegate$Type type2 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            Intrinsics.checkNotNullParameter(type2, "type");
            List<String> list2 = LiveEffectContext.LJII;
            C1435400nLb.LIZ(type2).LJII().sendLog("livesdk_live_take_voice_click", new HashMap<>());
            ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getBroadcastDotManager().LIZJ("room_toolbar_decoration", "SoundEffect");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + toolbarSoundEffectBehavior.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ToolbarSoundEffectBehavior", "com_bytedance_android_live_broadcast_ToolbarSoundEffectBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011e  */
    @Override // X.AbstractC1799506uU, X.C078W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLIL(android.view.View r7, com.bytedance.ies.sdk.widgets.DataCenter r8) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.ToolbarSoundEffectBehavior.LLLLLLIL(android.view.View, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }
}
