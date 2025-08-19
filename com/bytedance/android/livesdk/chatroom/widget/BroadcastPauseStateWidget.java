package com.bytedance.android.livesdk.chatroom.widget;

import X.AnonymousClass0682;
import X.C1572805z1;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C2359291HGy;
import X.C270180Abd;
import X.C274780Aj3;
import X.C669060Q6b;
import X.C902770ZMy;
import X.C907650ZcO;
import X.InterfaceC1554905w8;
import Y.ACListenerS41S0100000_3;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class BroadcastPauseStateWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public boolean a;
    public long c;
    public AnchorPauseTipsView d;
    public LiveMode b = LiveMode.VIDEO;
    public final CompositeDisposable e = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d38ba;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public String getSpm() {
        return "a100.a100.a180";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean Ig() {
        Integer num = (Integer) this.dataCenter.get("cmd_broadcast_game_live_intercept_state", (String) 0);
        if (num != null && num.intValue() == 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        this.dataCenter.removeObserver(this);
        this.containerView.setVisibility(0);
        this.e.clear();
    }

    public static void Jg() {
        HashMap map = new HashMap();
        map.put("is_anchor", ProfileManager.VERSION);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_recover_button_show", map, C274780Aj3.class, Room.class);
    }

    public final void th() {
        ViewGroup viewGroup;
        Integer num = (Integer) this.dataCenter.get("data_screen_orientation", (String) 1);
        if (num != null && num.intValue() == 1 && (viewGroup = this.containerView) != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.05zM
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r4 = this;
                        com.bytedance.android.livesdk.chatroom.widget.BroadcastPauseStateWidget r1 = r4.a
                        boolean r0 = r1.a
                        if (r0 != 0) goto L5c
                        com.bytedance.android.livesdk.common.AnchorPauseTipsView r0 = r1.d
                        if (r0 == 0) goto L5c
                        r3 = 0
                        android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
                        java.lang.String r0 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                        android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
                        com.bytedance.android.livesdk.chatroom.widget.BroadcastPauseStateWidget r0 = r4.a
                        com.bytedance.ies.sdk.widgets.DataCenter r1 = r0.dataCenter
                        if (r1 == 0) goto L5d
                        java.lang.String r0 = "cmd_data_interact_public_screen_height_change"
                        java.lang.Object r1 = r1.get(r0, r3)
                        boolean r0 = r1 instanceof X.C1558305wg
                        if (r0 == 0) goto L27
                        r3 = r1
                    L27:
                        X.05wg r3 = (X.C1558305wg) r3
                        if (r3 == 0) goto L5d
                        int r1 = r3.LIZIZ
                        int r0 = r3.LIZ
                        int r1 = r1 + r0
                    L30:
                        r0 = 74
                        float r0 = (float) r0
                        int r0 = X.C1621630sBy.LIZJ(r0)
                        int r1 = r1 - r0
                        int r0 = r1 / 2
                        r2.bottomMargin = r0
                        java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
                        com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                        com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
                        X.0C3F r0 = r0.getVideoTalkService()
                        int r0 = r0.LJIIIIZZ()
                        float r0 = (float) r0
                        int r0 = X.C1621630sBy.LIZJ(r0)
                        r2.rightMargin = r0
                        com.bytedance.android.livesdk.chatroom.widget.BroadcastPauseStateWidget r0 = r4.a
                        com.bytedance.android.livesdk.common.AnchorPauseTipsView r0 = r0.d
                        if (r0 == 0) goto L5c
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
                    L5c:
                        return
                    L5d:
                        r1 = 0
                        goto L30
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1574905zM.run():void");
                }
            });
        }
    }

    public final void Kg() {
        if (!AnonymousClass0682.LIZ.getValue().LIZ() || !this.a) {
            return;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1191fa);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1191ff);
        Integer num = (Integer) this.dataCenter.get("cmd_broadcast_game_live_intercept_state", (String) 0);
        if (Ig() && num != null) {
            if (num.intValue() == 1) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1191bd);
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1191be);
            } else if (num.intValue() == 3) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1191af);
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1191b0);
            } else if (num.intValue() == 4) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1191fa);
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1191ff);
            }
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.s5s)).setText(strLJJIII);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.vpz)).setText(strLJJIII2);
    }

    public final void Lg() {
        String strLIZLLL;
        ImageModel imageModel;
        User owner;
        String ownerUserIdString;
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.s5c)).setVisibility(0);
        float screenWidth = UIUtils.getScreenWidth(this.context) / UIUtils.getScreenHeight(this.context);
        SettingKey<C907650ZcO> settingKey = C669060Q6b.LIZJ;
        C907650ZcO value = settingKey.getValue();
        Integer num = (Integer) this.dataCenter.get("data_screen_orientation", (String) 1);
        String str = "";
        if (num == null || num.intValue() != 0 ? (strLIZLLL = value.LIZLLL()) != null : (strLIZLLL = value.LIZIZ()) != null) {
            str = strLIZLLL;
        }
        LiveMode liveMode = this.b;
        if (liveMode == LiveMode.AUDIO) {
            Room room = (Room) this.dataCenter.get("data_room");
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            } else {
                ownerUserIdString = "0";
            }
            LiveImageUtils.LJIIZILJ((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.s5c), LiveAudioBgConfig.getBackgroundByUserId(C902770ZMy.LIZ.getValue(), ownerUserIdString), R.drawable.__res_0x7f0860af);
            return;
        }
        if (!this.a) {
            if (liveMode != LiveMode.SCREEN_RECORD && liveMode != LiveMode.THIRD_PARTY) {
                if (settingKey.getValue().LIZ()) {
                    ImageLoader.LJIIJ((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.s5c), str);
                    return;
                }
                Room room2 = (Room) this.dataCenter.get("data_room");
                if (room2 == null || (owner = room2.getOwner()) == null) {
                    return;
                }
                ImageModel avatarMedium = owner.getAvatarMedium();
                if (avatarMedium == null) {
                    String avatarUrl = owner.getAvatarUrl();
                    if (!TextUtils.isEmpty(avatarUrl)) {
                        ArrayList arrayList = new ArrayList();
                        Intrinsics.checkNotNull(avatarUrl);
                        arrayList.add(avatarUrl);
                        avatarMedium = new ImageModel(null, arrayList);
                    }
                }
                ImageLoader.LJIIIZ((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.s5c), avatarMedium, new LiveBlurProcessor(5, screenWidth, null));
                return;
            }
            Room room3 = (Room) this.dataCenter.get("data_room");
            if (value.LIZ()) {
                ImageLoader.LJIIJ((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.s5c), str);
                return;
            } else {
                if (room3 == null || (imageModel = room3.background) == null) {
                    return;
                }
                ImageLoader.LJIIIZ((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.s5c), imageModel, new LiveBlurProcessor(5, screenWidth, null));
                return;
            }
        }
        if (settingKey.getValue().LIZ()) {
            ImageLoader.LJIIJ((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.s5c), str);
            return;
        }
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IUserService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IUserService iUserService = (IUserService) iServiceLJIIJ;
        ImageModel avatarMedium2 = iUserService.user().getCurrentUser().getAvatarMedium();
        if (avatarMedium2 == null) {
            String avatarUrl2 = iUserService.user().getCurrentUser().getAvatarUrl();
            if (!TextUtils.isEmpty(avatarUrl2)) {
                ArrayList arrayList2 = new ArrayList();
                Intrinsics.checkNotNull(avatarUrl2);
                arrayList2.add(avatarUrl2);
                avatarMedium2 = new ImageModel(null, arrayList2);
            }
        }
        ImageLoader.LJIIIZ((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.s5c), avatarMedium2, new LiveBlurProcessor(5, screenWidth, null));
    }

    public final void setLiveMode(LiveMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.b = mode;
        if (!this.a) {
            th();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        Boolean bool = (Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        if (bool != null) {
            this.a = bool.booleanValue();
        }
        this.containerView.setVisibility(8);
        this.d = (AnchorPauseTipsView) findViewById(R.id.ca2);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        LayerContext componentContext;
        InterfaceC1554905w8 interfaceC1554905w8LIZ;
        PropertyOwner loadState;
        Disposable disposableLJ;
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("data_broadcast_pause_state", this);
        dataCenter.observe("data_keyboard_status", this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vpz), new ACListenerS41S0100000_3(this, 164));
        if (!this.a) {
            BroadcastPauseEvent broadcastPauseEvent = (BroadcastPauseEvent) this.dataCenter.get("data_broadcast_pause_state");
            if (broadcastPauseEvent != null && broadcastPauseEvent.LIZ == 1) {
                this.containerView.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ca1).setVisibility(8);
                AnchorPauseTipsView anchorPauseTipsView = this.d;
                if (anchorPauseTipsView != null) {
                    anchorPauseTipsView.setVisibility(0);
                }
            } else {
                this.containerView.setVisibility(8);
            }
        }
        if (C1572805z1.LJIILIIL(getComponentContext()) && (componentContext = getComponentContext()) != null && (interfaceC1554905w8LIZ = C1572805z1.LIZ(componentContext)) != null && (loadState = interfaceC1554905w8LIZ.getLoadState()) != null && (disposableLJ = IComponentAbilityKt.LJ(loadState, new ALambdaS834S0100000_3(this, 312))) != null) {
            RxUtilKt.LIZIZ(disposableLJ, this.e);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        BroadcastPauseEvent broadcastPauseEvent;
        Integer numValueOf;
        KVData kVData = (KVData) obj;
        if (this.context != null && this.isViewValid) {
            String key2 = null;
            if (kVData != null) {
                key = kVData.getKey();
            } else {
                key = null;
            }
            if (Intrinsics.areEqual(key, "data_broadcast_pause_state")) {
                BroadcastPauseEvent broadcastPauseEvent2 = (BroadcastPauseEvent) kVData.getData();
                if (broadcastPauseEvent2 != null && (numValueOf = Integer.valueOf(broadcastPauseEvent2.LIZ)) != null) {
                    if (numValueOf.intValue() == 1) {
                        this.c = 0L;
                        this.containerView.setVisibility(0);
                        if (this.a) {
                            Kg();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ca1).setVisibility(0);
                            AnchorPauseTipsView anchorPauseTipsView = this.d;
                            if (anchorPauseTipsView != null) {
                                anchorPauseTipsView.setVisibility(8);
                            }
                        } else {
                            th();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ca1).setVisibility(8);
                            AnchorPauseTipsView anchorPauseTipsView2 = this.d;
                            if (anchorPauseTipsView2 != null) {
                                anchorPauseTipsView2.setVisibility(0);
                            }
                        }
                        RxBus.LIZJ().LIZ(new LiveEvent(30));
                        Lg();
                        Jg();
                        HashMap map = new HashMap();
                        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
                        if (!C270180Abd.LIZ(linkMode, 32) && !C270180Abd.LIZ(linkMode, 8)) {
                            if (C270180Abd.LIZ(linkMode, 2)) {
                                map.put("interact_function", "audience_connect");
                            } else if (C270180Abd.LIZ(linkMode, 4) || C270180Abd.LIZ(linkMode, 64)) {
                                map.put("interact_function", "anchor_connect");
                            }
                        } else {
                            map.put("interact_function", "chat_room");
                        }
                        map.put("anchor_status", "suspend");
                        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_suspend_reminder_show", map, C274780Aj3.class, Room.class);
                        return;
                    }
                    if (numValueOf.intValue() == 2) {
                        Kg();
                        if (this.containerView.getVisibility() != 0) {
                            this.containerView.setVisibility(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ca1).setVisibility(0);
                            AnchorPauseTipsView anchorPauseTipsView3 = this.d;
                            if (anchorPauseTipsView3 != null) {
                                anchorPauseTipsView3.setVisibility(8);
                            }
                            Lg();
                            Jg();
                        }
                        this.c = broadcastPauseEvent2.LIZJ;
                        if (broadcastPauseEvent2.LIZLLL < 60) {
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.s5f)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.__res_0x7f061d06));
                        } else {
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.s5f)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.white));
                        }
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.s5f)).setText(broadcastPauseEvent2.LIZIZ);
                        return;
                    }
                    if (numValueOf.intValue() == 3) {
                        this.containerView.setVisibility(8);
                        RxBus.LIZJ().LIZ(new LiveEvent(31));
                        return;
                    } else {
                        if (numValueOf.intValue() != 7 || !Ig()) {
                            return;
                        }
                        this.dataCenter.lambda$put$1("cmd_broadcast_game_live_recover_error", Boolean.TRUE);
                        return;
                    }
                }
                return;
            }
            if (kVData != null) {
                key2 = kVData.getKey();
            }
            if (!Intrinsics.areEqual(key2, "data_keyboard_status") || (broadcastPauseEvent = (BroadcastPauseEvent) this.dataCenter.get("data_broadcast_pause_state")) == null || broadcastPauseEvent.LIZ != 1 || this.containerView.getVisibility() != 0 || this.a) {
                return;
            }
            Boolean bool = (Boolean) kVData.getData();
            if (bool != null && bool.booleanValue()) {
                AnchorPauseTipsView anchorPauseTipsView4 = this.d;
                if (anchorPauseTipsView4 == null) {
                    return;
                }
                anchorPauseTipsView4.setVisibility(8);
                return;
            }
            th();
            AnchorPauseTipsView anchorPauseTipsView5 = this.d;
            if (anchorPauseTipsView5 == null) {
                return;
            }
            anchorPauseTipsView5.setVisibility(0);
        }
    }
}
