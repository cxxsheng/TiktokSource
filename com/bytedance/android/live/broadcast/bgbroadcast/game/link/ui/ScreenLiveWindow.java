package com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui;

import X.C2359291HGy;
import X.C298930Bgu;
import X.C671160QEd;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.config.KtvAudioVolumeAnimConfig;
import com.bytedance.android.livesdk.config.LIVESDK_BROADCAST_ANCHOR_LINK_ENABLE_MUTE_SWITCH;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class ScreenLiveWindow {
    public final DataCenter LIZ;
    public final C298930Bgu LIZIZ;
    public Function2<? super String, ? super Boolean, Unit> LIZJ;
    public AnchorLinkUser LIZLLL;
    public String LJ;

    public final void LIZIZ(AnchorLinkUser anchorLinkUser) {
        ImageModel avatarThumb;
        User user;
        User user2;
        this.LIZLLL = anchorLinkUser;
        C298930Bgu c298930Bgu = this.LIZIZ;
        String nickName = null;
        if (anchorLinkUser != null && (user2 = anchorLinkUser.getUser()) != null) {
            avatarThumb = user2.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        c298930Bgu.setAvatarThumb(avatarThumb);
        C298930Bgu c298930Bgu2 = this.LIZIZ;
        if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
            nickName = user.getNickName();
        }
        c298930Bgu2.setNickName(nickName);
    }

    public final void LIZJ(int i) {
        User user;
        if (i >= 0 && i != 0) {
            AnchorLinkUser anchorLinkUser = this.LIZLLL;
            if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
                int gender = user.getGender();
                int i2 = 1;
                if (gender != 1) {
                    if (gender != 2) {
                        i2 = 0;
                    } else {
                        i2 = 2;
                    }
                }
                C298930Bgu c298930Bgu = this.LIZIZ;
                ((ImageView) c298930Bgu.LIZ(R.id._1go_res_0x7f0ab2cc)).setVisibility(0);
                C671160QEd c671160QEd = C671160QEd.LIZ;
                c671160QEd.getClass();
                ReadOnlyProperty readOnlyProperty = C671160QEd.LJ;
                KProperty<?>[] kPropertyArr = C671160QEd.LIZIZ;
                String strLIZ = ((KtvAudioVolumeAnimConfig) C671160QEd.LIZJ.getValue(c671160QEd, kPropertyArr[0])).LIZ(i2, i, ((Number) readOnlyProperty.getValue(c671160QEd, kPropertyArr[2])).intValue());
                if (strLIZ != null && !TextUtils.isEmpty(strLIZ)) {
                    c298930Bgu.b.invalidateState(strLIZ);
                    return;
                }
                return;
            }
            return;
        }
        this.LIZIZ.b.stopWhenAnimEnd();
    }

    public final void LIZ(boolean z) {
        Integer value;
        String str;
        if (z && (value = LIVESDK_BROADCAST_ANCHOR_LINK_ENABLE_MUTE_SWITCH.INSTANCE.getValue()) != null && value.intValue() == 1) {
            ImageButton muteBtn = this.LIZIZ.getMuteBtn();
            if (muteBtn != null) {
                muteBtn.setVisibility(0);
            }
            C298930Bgu c298930Bgu = this.LIZIZ;
            SharedPreferences sp = SPHelper.getSp();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live.key.KEY_LIVE_GAME_ANCHOR_LINK_MUTE");
            sb.append(DataCenterExtensionsKt.room(this.LIZ).getAnchorId());
            c298930Bgu.setMute(Boolean.valueOf(sp.getBoolean(StringBuilderCache.release(sb), false)));
            HashMap map = new HashMap();
            map.put("anchor_id", DataCenterExtensionsKt.room(this.LIZ).getAnchorId());
            map.put("room_id", String.valueOf(DataCenterExtensionsKt.room(this.LIZ).getId()));
            map.put("game_name_lable", String.valueOf(DataCenterExtensionsKt.room(this.LIZ).gameCategoryInfo.LIZJ()));
            map.put("live_type", "game");
            if (Intrinsics.areEqual(this.LIZIZ.getMute(), Boolean.TRUE)) {
                str = "no_voice";
            } else {
                str = "have_voice";
            }
            map.put("now_voice_status", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_sound_icon_show", map, new Object[0]);
            return;
        }
        ImageButton muteBtn2 = this.LIZIZ.getMuteBtn();
        if (muteBtn2 == null) {
            return;
        }
        muteBtn2.setVisibility(8);
    }

    public ScreenLiveWindow(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        C298930Bgu c298930Bgu = new C298930Bgu(context);
        this.LIZIZ = c298930Bgu;
        this.LIZJ = AFLambdaS417S0000000_4.get$arr$(2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c298930Bgu, new ACListenerS41S0100000_3(this, 14));
        ImageButton muteBtn = c298930Bgu.getMuteBtn();
        if (muteBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(muteBtn, new ACListenerS41S0100000_3(this, 15));
        }
    }
}
