package com.bytedance.android.live.room.discovery.presenter;

import X.C04YG;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C442650HHg;
import X.InterfaceC1702406ep;
import X.InterfaceC312150C5i;
import X.InterfaceC639450Ovs;
import android.content.SharedPreferences;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.api.ssposter.util.QrCodeConfigHelper;
import com.bytedance.android.live.room.utils.UsbDeviceUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class SoundCardModeManager {
    public static SharedPreferences LIZIZ;
    public static final SoundCardModeManager LIZ = new SoundCardModeManager();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(98));

    public static SharedPreferences LIZIZ() {
        if (LIZIZ == null) {
            LIZIZ = KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "sound_card_manager_sp", 0);
        }
        return LIZIZ;
    }

    public static boolean LIZJ() {
        RoomContext roomContextLIZLLL;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        LiveCore liveCore;
        AudioDeviceModule adm;
        InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
        if ((interfaceC312150C5i != null && interfaceC312150C5i.isConnected()) || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (liveStream = roomContextLIZLLL.getLiveStream()) == null || (value = liveStream.getValue()) == null || (liveCore = value.getLiveCore()) == null || (adm = liveCore.getADM()) == null) {
            return false;
        }
        return adm.isEnableExternalSoundCard();
    }

    public final boolean LIZ() throws JSONException {
        String string;
        boolean z;
        SharedPreferences sharedPreferencesLIZIZ;
        if (LIZJ()) {
            return true;
        }
        SharedPreferences sharedPreferencesLIZIZ2 = LIZIZ();
        if (sharedPreferencesLIZIZ2 == null || (string = sharedPreferencesLIZIZ2.getString("last_connected_device_id", "")) == null) {
            string = "";
        }
        SharedPreferences sharedPreferencesLIZIZ3 = LIZIZ();
        if (sharedPreferencesLIZIZ3 != null) {
            z = sharedPreferencesLIZIZ3.getBoolean("last_connected_status", false);
        } else {
            z = false;
        }
        boolean zContains = ((ArrayList) UsbDeviceUtils.LIZIZ()).contains(string);
        if ((!z || !UsbDeviceUtils.LIZ() || string.length() != 0) && (!zContains || (sharedPreferencesLIZIZ = LIZIZ()) == null || !sharedPreferencesLIZIZ.getBoolean("last_connected_status", false))) {
            return false;
        }
        LJ("", true);
        LIZLLL(string, true);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_soundcard_button_on", MapsKt__MapsKt.mapOf(TuplesKt.to("event_page", "auto_on"), TuplesKt.to("capability_button_action", "on")), Room.class);
        return true;
    }

    public static void LIZLLL(String deviceId, boolean z) {
        SharedPreferences.Editor editorEdit;
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ();
        if (sharedPreferencesLIZIZ != null && (editorEdit = sharedPreferencesLIZIZ.edit()) != null) {
            editorEdit.putString("last_connected_device_id", deviceId);
            editorEdit.putBoolean("last_connected_status", z);
            editorEdit.apply();
        }
    }

    public static void LJ(String str, boolean z) throws JSONException {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        LiveCore liveCore;
        AudioDeviceModule adm;
        int i;
        InterfaceC312150C5i interfaceC312150C5i;
        if (z && (interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class)) != null && interfaceC312150C5i.isConnected()) {
            ToastUtil.centerToast("相机连接过程中暂不支持设置");
            return;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null && (liveCore = value.getLiveCore()) != null && (adm = liveCore.getADM()) != null) {
            adm.enableExternalSoundCard(z);
            Lazy lazy = LIZJ;
            if (!Intrinsics.areEqual(((LiveData) lazy.getValue()).getValue(), Boolean.valueOf(z))) {
                ((LiveData) lazy.getValue()).setValue(Boolean.valueOf(z));
            }
            if (QrCodeConfigHelper.LIZIZ(str)) {
                PadOrientationHelperKt.centerToast(str);
                return;
            }
            if (z) {
                i = R.string.__res_0x7f1151b6;
            } else {
                i = R.string.__res_0x7f1151b7;
            }
            PadOrientationHelperKt.centerToast(C1621630sBy.LJJIII(i));
        }
    }
}
