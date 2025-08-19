package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdRealtimeHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21339918Wk {
    public final Context LIZ;
    public final C1758130vk8 LIZIZ;
    public final C18X6 LIZJ;
    public final boolean LIZLLL;

    public C21339918Wk(Context context, C1758130vk8 realtimeConfig, boolean z) {
        C21340518Wq splashAdRealtimeALog = SplashAdRealtimeHelper.LJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(realtimeConfig, "realtimeConfig");
        Intrinsics.checkNotNullParameter(splashAdRealtimeALog, "splashAdRealtimeALog");
        this.LIZ = context;
        this.LIZIZ = realtimeConfig;
        this.LIZJ = splashAdRealtimeALog;
        this.LIZLLL = z;
    }
}
