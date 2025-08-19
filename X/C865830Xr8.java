package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865830Xr8 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C863580XnV LIZ;

    public C865830Xr8(String player, C863580XnV c863580XnV, int i) {
        player = (i & 1) != 0 ? "videoplayer" : player;
        c863580XnV = (i & 4) != 0 ? null : c863580XnV;
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZ = c863580XnV;
    }
}
