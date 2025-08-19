package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting;

import X.AnonymousClass0731;
import X.C07F3;
import X.C1678306aw;
import X.C1704406f9;
import X.C1721806hx;
import X.C1738106ka;
import X.C1738206kb;
import X.C1740206kv;
import X.C183P;
import X.C183Q;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC1705106fG;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentStatisticLog;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.base.ReplayPortraitBarrageSettingBaseDialog;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSetting;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPortraitBarrageSettingDialog extends ReplayPortraitBarrageSettingBaseDialog implements InterfaceC1705106fG {
    public static final C1738206kb Companion = new Object() { // from class: X.06kb
    };
    public DataCenter dataCenter;
    public TextView defaultButton;
    public Context mContext;
    public Disposable mDisposable;
    public NestedScrollView mSettingScrollView;
    public long mStartTime;
    public ReplayBarrageSetting setting;

    @Override // com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.base.ReplayPortraitBarrageSettingBaseDialog
    public DataCenter getDataCenter() {
        return this.dataCenter;
    }

    @Override // X.InterfaceC1705106fG
    public boolean isDialogShowing() {
        return isVisible();
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.base.ReplayPortraitBarrageSettingBaseDialog
    public int getLayoutId() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        return ((C1738106ka) ReplayRoomFragmentScopeUtil.LIZ(C1738106ka.class)).LJIIZILJ();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.mDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        storeLocalSetting(this.setting);
        super.onStop();
    }

    public final void sendBarrageSettingDefultClick() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LIZLLL("landscape_barrage_settings_default_setting_click", null, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        ReplayCommentStatisticLog.LJI(System.currentTimeMillis() - this.mStartTime, this.dataCenter);
        super.dismiss();
        C07F3.LIZLLL().LJFF();
        ReplayBarrageSettingDataContext.f.getClass();
        ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ = C1740206kv.LIZ();
        if (replayBarrageSettingDataContextLIZ != null && (interfaceC1162204ZtBl1 = replayBarrageSettingDataContextLIZ.bl1()) != null) {
            interfaceC1162204ZtBl1.setValue(Boolean.FALSE);
        }
    }

    private final void init() {
        ReplayBarrageSetting replayBarrageSetting;
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        this.setting = AnonymousClass0731.LJIIIZ.LIZ();
        Pair pairLIZ = C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(116));
        ReplayBarrageSettingDataContext replayBarrageSettingDataContext = (ReplayBarrageSettingDataContext) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        InterfaceC1702506eq interfaceC1702506eq = (InterfaceC1702506eq) replayBarrageSettingDataContext.c.LIZ(replayBarrageSettingDataContext, ReplayBarrageSettingDataContext.g[1]);
        C1678306aw value = null;
        if (replayDataContextLIZIZ != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
            value = interfaceC1702406epBl1.getValue();
        }
        interfaceC1702506eq.LIZLLL(value);
        this.mDisposable = disposable;
        C183Q.LIZ("ReplayBarrageSettingDataContext", replayBarrageSettingDataContext);
        ReplayBarrageSetting replayBarrageSetting2 = this.setting;
        if (replayBarrageSetting2 == null || Intrinsics.areEqual(Float.valueOf(replayBarrageSetting2.getBarrageArea()), 0.0f) || (replayBarrageSetting = this.setting) == null || replayBarrageSetting.getFontSize() == null) {
            this.setting = ReplayBarrageSettingDataContext.al1();
        }
        replayBarrageSettingDataContext.Zk1().setValue(this.setting);
        replayBarrageSettingDataContext.bl1().setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.base.ReplayPortraitBarrageSettingBaseDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        init();
    }

    public final void storeLocalSetting(ReplayBarrageSetting replayBarrageSetting) {
        if (replayBarrageSetting != null) {
            PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
            PluginProperty<ReplayBarrageSetting> pluginProperty2 = AnonymousClass0731.LJIIIZ;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, replayBarrageSetting);
        }
    }

    @Override // X.InterfaceC1705106fG
    public void showDialog(FragmentManager fragmentManager, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (fragmentManager != null) {
            show(fragmentManager, tag);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o1__res_0x7f0a6438);
        this.defaultButton = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0100000_3(this, 126));
        }
        this.mSettingScrollView = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sr_);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.show(manager, str);
        C07F3.LIZLLL().LIZ();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LIZLLL("shield_comments_set_panel_show", ReplayCommentStatisticLog.LIZ(dataCenter), new Object[0]);
        }
        ReplayBarrageSettingDataContext.f.getClass();
        ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ = C1740206kv.LIZ();
        if (replayBarrageSettingDataContextLIZ != null && (interfaceC1162204ZtBl1 = replayBarrageSettingDataContextLIZ.bl1()) != null) {
            interfaceC1162204ZtBl1.setValue(Boolean.TRUE);
        }
    }
}
