package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.HalfChatChangeHeightSetting;
import com.ss.android.ugc.aweme.im.abtest.HalfChatScaleFeedSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752640vbH {
    public static InterfaceC1752780vbV LIZIZ;
    public static boolean LIZLLL;
    public static SessionInfo LJ;
    public static final C1752640vbH LIZ = new C1752640vbH();
    public static boolean LIZJ = true;
    public static boolean LJFF = true;

    public static boolean LIZ() {
        SessionInfo sessionInfo = LJ;
        if (sessionInfo != null && sessionInfo.getScene() == 2) {
            return true;
        }
        return false;
    }

    public static void LIZLLL() {
        if (!HalfChatScaleFeedSetting.LIZ()) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        LIZJ = platformAbility.getPlayer().isPlaying();
        if (LIZ() && LIZJ && LIZLLL) {
            platformAbility.getPlayer().LJIIIZ();
            LIZJ = false;
        }
    }

    public static void LJ() {
        if (!HalfChatScaleFeedSetting.LIZ()) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        LIZJ = platformAbility.getPlayer().isPlaying();
        if (LIZ() && !LIZJ && LIZLLL) {
            platformAbility.getPlayer().tryResumePlay();
            LIZJ = true;
        }
    }

    public static void LIZIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (HalfChatScaleFeedSetting.LIZ() && LIZ() && (context instanceof FragmentActivity)) {
            PlatformAbility.LIZIZ.getCommonFeed().LJ((FragmentActivity) context, z);
        }
    }

    public static void LIZJ(float f, float f2) {
        InterfaceC1752780vbV interfaceC1752780vbV;
        if (LIZ()) {
            if ((((Boolean) HalfChatChangeHeightSetting.LIZ.getValue()).booleanValue() || f != f2) && (interfaceC1752780vbV = LIZIZ) != null) {
                interfaceC1752780vbV.onShowHeightChange(f, f2);
            }
        }
    }
}
