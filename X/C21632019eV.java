package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19eV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21632019eV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Function0 successAction, final Function0 failAction) {
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        Intrinsics.checkNotNullParameter(failAction, "failAction");
        if (LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            C1EWE.LIZIZ(4, "CloudGamePluginUtils", "intallLivePluginIfNeed livePluginReady");
            successAction.invoke();
        } else {
            C1EWE.LIZIZ(4, "CloudGamePluginUtils", "intallLivePluginIfNeed livePlugin not ready, install");
            LiveOuterService.LLLLLLIL().LLIILZL();
            C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.19eW
                @Override // X.InterfaceC2270331Dmu
                public final void onSuccess() {
                    C1EWE.LIZIZ(4, "CloudGamePluginUtils", "intallLivePluginIfNeed livePlugin install success");
                    successAction.invoke();
                }

                @Override // X.InterfaceC2270331Dmu
                public final void onFail(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("intallLivePluginIfNeed livePlugin install fail, code=");
                    sb.append(i);
                    C1EWE.LIZIZ(4, "CloudGamePluginUtils", StringBuilderCache.release(sb));
                    failAction.invoke();
                }
            }, null);
        }
    }
}
