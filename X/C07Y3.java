package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.uicomponent.FlavorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Y3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07Y3 {
    public static final PluginProperty<Boolean> LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZIZ().LIZ() > 0) {
            return true;
        }
        return false;
    }

    public static C2279361E3n LIZIZ() {
        C2279361E3n value = new SettingKey<C2279361E3n>() { // from class: X.07Y4
            {
                new C2279361E3n();
                new C2279361E3n();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    static {
        boolean z;
        if (LIZIZ().LIZ() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = new PluginProperty<>("live_anchor_asr_show_bubble", Boolean.valueOf(z));
    }

    @JvmStatic
    public static final boolean LIZJ(RoomContext roomContext) {
        RoomAuthStatus roomAuthStatus;
        if (FlavorUtils.Companion.isHuoshan() || PadConfigUtils.LIZJ()) {
            return false;
        }
        if ((roomContext == null && (roomContext = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null) || !roomContext.isAnchor().getValue().booleanValue() || LIZIZ().LIZ() == 0 || (roomAuthStatus = roomContext.getRoom().getValue().getRoomAuthStatus()) == null || !roomAuthStatus.isEnableAnchorAsr() || !C1905807Rt.LIZJ() || roomContext.LLFZ() || roomContext.isMediaRoom() || roomContext.getRoom().getValue().getStreamType() == LiveMode.SCREEN_RECORD) {
            return false;
        }
        return true;
    }
}
