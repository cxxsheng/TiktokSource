package X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoLogic;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681040tjn {
    public static InterfaceC1662260tFV LIZIZ(String playerKey) {
        Intrinsics.checkNotNullParameter(playerKey, "playerKey");
        HashMap<String, InterfaceC1662260tFV> map = FormatLiveVideoLogic.playerPool;
        InterfaceC1662260tFV interfaceC1662260tFV = map.get(playerKey);
        if (interfaceC1662260tFV == null) {
            InterfaceC1662260tFV interfaceC1662260tFVCreatePlayer = C01VX.LIZ().createPlayer();
            map.put(playerKey, interfaceC1662260tFVCreatePlayer);
            return interfaceC1662260tFVCreatePlayer;
        }
        return interfaceC1662260tFV;
    }

    public static void LIZJ(String playerKey) {
        Intrinsics.checkNotNullParameter(playerKey, "playerKey");
        if (playerKey.length() == 0) {
            return;
        }
        try {
            FormatLiveVideoLogic.Companion.getClass();
            HashMap<String, InterfaceC1662260tFV> map = FormatLiveVideoLogic.playerPool;
            InterfaceC1662260tFV interfaceC1662260tFV = map.get(playerKey);
            if (interfaceC1662260tFV == null) {
                return;
            }
            interfaceC1662260tFV.stop();
            interfaceC1662260tFV.release();
            Result.m1866constructorimpl(map.remove(playerKey));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.ri.vi.FormatLiveVideoLogic$Companion", "relpla", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static FrameLayout LIZ(Context context, FrameLayout frameLayout, int i, int i2, int i3) {
        boolean zIsNavBarVisible;
        if (context == null) {
            context = C442650HHg.LIZ();
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            mainActivity = ActivityStack.getValidTopActivity();
        }
        int screenWidth = ScreenUtils.getScreenWidth(mainActivity);
        int i4 = 0;
        if (mainActivity != null) {
            zIsNavBarVisible = com.bytedance.android.live.core.utils.ScreenUtils.isNavBarVisible(mainActivity);
        } else {
            zIsNavBarVisible = false;
        }
        int navBarHeight = com.bytedance.android.live.core.utils.ScreenUtils.getNavBarHeight();
        int screenHeight = ScreenUtils.getScreenHeight(mainActivity);
        if (zIsNavBarVisible) {
            i4 = navBarHeight;
        }
        int i5 = screenHeight - i4;
        float f = i5;
        float f2 = screenWidth;
        float f3 = i2 / i;
        if (f / f2 >= f3) {
            screenWidth = (int) (f / f3);
        } else {
            i5 = (int) (f2 * f3);
        }
        Pair pair = new Pair(Integer.valueOf(screenWidth), Integer.valueOf(i5));
        if (frameLayout != null) {
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue()));
        }
        ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = i3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams2);
        return frameLayout2;
    }
}
