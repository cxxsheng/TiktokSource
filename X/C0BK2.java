package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BK2, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BK2 {
    @JvmStatic
    public static boolean LIZIZ() {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 9) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LIZJ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0BK4
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static boolean LIZ() {
        CommonRoomContext commonRoomContext;
        InterfaceC1162204Zt<Room> room;
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        Room value = null;
        if (c1627510sLSLJFF instanceof RoomContext) {
            commonRoomContext = (CommonRoomContext) c1627510sLSLJFF;
        } else {
            commonRoomContext = null;
        }
        if (currentScene == 5) {
            if (commonRoomContext != null && (room = commonRoomContext.getRoom()) != null) {
                value = room.getValue();
            }
            if (!LinkMicPlayMode.isEqualOnVoice(value)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static boolean LIZLLL(int i) {
        int iLJIIIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(i / 2.0f);
        if (!LIZ() || iLJIIIZ <= UtilityKotlinExtentionsKt.LJIIJ(157)) {
            if (LIZIZ() && iLJIIIZ > UtilityKotlinExtentionsKt.LJIIJ(179)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void LJ(String color, Function1 success) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(success, "success");
        Integer numValueOf = null;
        try {
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.w.dec7", "secol", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (numValueOf == null) {
            ALogger.e("DecorationView", "parse color failed, from str: " + success);
            return;
        }
        success.invoke(numValueOf);
    }
}
