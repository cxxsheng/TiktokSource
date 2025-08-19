package X;

import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247110iRu {
    public static PrivacyEventLegacy LIZ(String str) {
        boolean z;
        String str2;
        PrivacyEventLegacy privacyEventLegacy = new PrivacyEventLegacy(str, null, 0, null, null, null, false, null, null, 0, 0L, null, null, 0L, false, null, 0, null, null, null, null, null, null, null, null, null, -2, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        heliosEnvImpl.LJIILLIIL();
        HeliosEnvImpl heliosEnvImpl2 = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl2, "HeliosEnvImpl.get()");
        InterfaceC1247880iT9 interfaceC1247880iT9 = heliosEnvImpl2.LIZIZ;
        if (interfaceC1247880iT9 != null) {
            interfaceC1247880iT9.LIZLLL();
        }
        C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
        Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
        privacyEventLegacy.Q = c1247950iTG.LJ();
        String strLIZLLL = c1247950iTG.LIZLLL();
        Intrinsics.checkExpressionValueIsNotNull(strLIZLLL, "LifecycleMonitor.get().lastActivityName");
        privacyEventLegacy.S = strLIZLLL;
        int i = c1247950iTG.LJFF;
        if (i == 0) {
            i = c1247950iTG.LJIIJ;
        }
        privacyEventLegacy.T = i;
        String strLIZJ = c1247950iTG.LIZJ();
        Intrinsics.checkExpressionValueIsNotNull(strLIZJ, "LifecycleMonitor.get().activityStackString");
        privacyEventLegacy.P = strLIZJ;
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        String name = threadCurrentThread.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "Thread.currentThread().name");
        privacyEventLegacy.H0 = name;
        String str3 = "";
        if (StringsKt__StringsKt.isBlank("")) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str2 = "";
        } else {
            str2 = "null";
        }
        privacyEventLegacy.V0 = str2;
        if (StringsKt__StringsKt.isBlank("")) {
            str3 = "null";
        }
        privacyEventLegacy.b1 = str3;
        return privacyEventLegacy;
    }
}
