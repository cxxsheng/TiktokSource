package com.bytedance.android.live.broadcast.dialog;

import X.C0AT7;
import X.C0XNL;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.CoreRoomApi;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LivePromptLocationDialog extends BaseLiveDialog implements View.OnClickListener {
    public Disposable durationDisposable;
    public TextView guideButtonTv;
    public HSImageView guideIcon;
    public TextView guideTitle;
    public final Room room;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_broadcast_dialog_LivePromptLocationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.durationDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void logLocationOpenTipClick() {
        C2359291HGy.LIZLLL().sendLog("livesdk_location_open_tip_click", Room.class, C274780Aj3.class);
    }

    private final void logLocationOpenTipShow() {
        C2359291HGy.LIZLLL().sendLog("livesdk_location_open_tip_show", Room.class, C274780Aj3.class);
    }

    private final void autoDismiss() {
        this.durationDisposable = Observable.timer(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 22), 3));
    }

    private final void bindData() {
        ImageModel avatarThumb;
        User owner = this.room.getOwner();
        HSImageView hSImageView = this.guideIcon;
        String nickName = null;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideIcon");
            hSImageView = null;
        }
        if (owner != null) {
            avatarThumb = owner.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImageUtil.LJIIL(hSImageView, avatarThumb);
        TextView textView = this.guideTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideTitle");
            textView = null;
        }
        if (owner != null) {
            nickName = owner.getNickName();
        }
        textView.setText(nickName);
    }

    public void com_bytedance_android_live_broadcast_dialog_LivePromptLocationDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.kc5) {
                dismiss();
                return;
            }
            if (numValueOf.intValue() != R.id.kcm) {
                return;
            }
            logLocationOpenTipClick();
            PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 1);
            int i = C0AT7.LIZ;
            ((CoreRoomApi) LiveBroadcastBaseClient.LIZ(CoreRoomApi.class)).updateLocationInfo(this.room.getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 23), 3), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(7), 3));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3a75);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        View viewFindViewById = findViewById(R.id.hm4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.guideIcon = (HSImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.hor);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.guideTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.kcm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.guideButtonTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.kc5);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, this);
        }
        TextView textView = this.guideButtonTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideButtonTv");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        bindData();
        autoDismiss();
        logLocationOpenTipShow();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_START_LIVE_HAS_PROMPTED_LOCATION;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePromptLocationDialog(Context context, Room room) {
        super(context, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        this.room = room;
    }

    public static void com_bytedance_android_live_broadcast_dialog_LivePromptLocationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LivePromptLocationDialog livePromptLocationDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_broadcast_dialog_LivePromptLocationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePromptLocationDialog, view);
        } else {
            OperateMonitor.onClick(view, livePromptLocationDialog.getClass().getName());
            com_bytedance_android_live_broadcast_dialog_LivePromptLocationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(livePromptLocationDialog, view);
        }
    }

    public static void com_bytedance_android_live_broadcast_dialog_LivePromptLocationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LivePromptLocationDialog livePromptLocationDialog, View view) {
        String simpleName;
        livePromptLocationDialog.com_bytedance_android_live_broadcast_dialog_LivePromptLocationDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(livePromptLocationDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.LivePromptLocationDialog", "com_bytedance_android_live_broadcast_dialog_LivePromptLocationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
