package X;

import com.ss.android.ugc.aweme.live.Live;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295050jhE {
    public C1295050jhE() {
        Live.initLiveInitConfig();
    }

    public final C1295040jhD LIZ() {
        Live.preInitLiveInBoot("getLiveOuterSettingService");
        if (C1295040jhD.LIZ == null) {
            synchronized (C1295040jhD.class) {
                if (C1295040jhD.LIZ == null) {
                    C1295040jhD.LIZ = new C1295040jhD();
                }
            }
        }
        C1295040jhD c1295040jhD = C1295040jhD.LIZ;
        Intrinsics.checkNotNullExpressionValue(c1295040jhD, "getInstance(...)");
        return c1295040jhD;
    }
}
