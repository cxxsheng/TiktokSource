package com.bytedance.android.live.broadcast.setting;

import X.C07RT;
import X.C1621630sBy;
import X.C1904207Rd;
import X.C2359291HGy;
import X.C289910BHu;
import X.InterfaceC1485280oe3;
import X.InterfaceC1950507dk;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarApi;
import com.bytedance.android.live.core.setting.LIVE_AUDIO_SUBTITLE_SETTING;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS74S0110000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PreviewAudioSubtitleSettingItem extends C1904207Rd {
    public final boolean r;
    public final InterfaceC1950507dk s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5641t;

    @Override // X.C1904207Rd
    public final void LJFF() {
        super.LJFF();
    }

    @Override // X.C1904207Rd
    public final boolean LIZJ(boolean z) {
        if (this.f5641t) {
            return true;
        }
        return false;
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        String currentUserIdStr;
        String str;
        String str2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.f5641t) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a2e3));
            return;
        }
        this.n = z;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_FIRST_SHOW;
        if (!pluginProperty.LIZ().booleanValue()) {
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("live_type", "voice_live");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        linkedHashMap.put("user_id", currentUserIdStr);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        linkedHashMap.put("click_status", str);
        LIVE_AUDIO_SUBTITLE_SETTING live_audio_subtitle_setting = LIVE_AUDIO_SUBTITLE_SETTING.INSTANCE;
        String lowerCase = live_audio_subtitle_setting.getValue().getAudioSubtitleSwitchName().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        linkedHashMap.put("entrance_name", lowerCase);
        if (this.r) {
            str2 = "party";
        } else {
            str2 = "radio";
        }
        linkedHashMap.put("function_type", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_takepage_second_entrance_click", linkedHashMap, Room.class);
        this.f5641t = true;
        this.o = ((PreviewToolbarApi) LiveClient.get().getService(PreviewToolbarApi.class)).updateCreateInfoRequest(live_audio_subtitle_setting.getValue().getAudioSubtitleSwitchName(), z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS74S0110000_3(this, z, 0), 11), new AConsumerS91S0100000_3((Function1) new ALambdaS74S0110000_3(this, z, 1), 11));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PreviewAudioSubtitleSettingItem(boolean z, boolean z2, InterfaceC1950507dk ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a2de);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2df);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        super(z, !LivePluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_FIRST_SHOW.LIZ().booleanValue(), false, strLJJIII, strLJJIII2, null, 112);
        this.r = z2;
        this.s = ability;
    }
}
