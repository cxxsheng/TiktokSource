package X;

import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.124v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197394124v extends C197378124f {
    public final C124W LIZ;
    public int LIZIZ;

    @Override // X.C197378124f
    public final void LIZIZ() {
        this.LIZIZ = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197394124v(C124W cgTracker) {
        super(cgTracker);
        Intrinsics.checkNotNullParameter(cgTracker, "cgTracker");
        this.LIZ = cgTracker;
    }

    public final void LIZJ(String failInfo, String authMethod) {
        Intrinsics.checkNotNullParameter(failInfo, "failInfo");
        Intrinsics.checkNotNullParameter(authMethod, "authMethod");
        this.LIZ.LJL("livesdk_cg_douyin_gamelogin_failed", MapsKt__MapsKt.mapOf(TuplesKt.to("failed_info", failInfo), TuplesKt.to("auth_method", authMethod)));
    }

    public final void LIZLLL(long j, String authInfo, String authMethod) {
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        Intrinsics.checkNotNullParameter(authMethod, "authMethod");
        this.LIZ.LJL("livesdk_cg_douyin_gamelogin_pullup_success", MapsKt__MapsKt.mapOf(TuplesKt.to("auth_info", authInfo), TuplesKt.to("duration", String.valueOf(j)), TuplesKt.to("auth_method", authMethod)));
    }
}
