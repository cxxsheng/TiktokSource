package X;

import android.os.Build;
import com.bytedance.android.livesdk.revenue.service.effect.LivePlayerEffectLogLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZaN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906400ZaN {
    public final String LIZ;
    public final String LIZIZ;
    public final LivePlayerEffectLogLevel LIZJ;
    public C0P75 LIZLLL;
    public C0QHZ LJ;
    public InterfaceC906460ZaT LJFF;

    public C906400ZaN() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        this.LIZ = MODEL;
        this.LIZIZ = "live_player_sdk";
        this.LIZJ = LivePlayerEffectLogLevel.LevelDebug;
    }
}
