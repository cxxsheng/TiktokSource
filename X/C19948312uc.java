package X;

import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19948312uc implements InterfaceC594602Dl {
    public static final C19948312uc a = new C19948312uc();
    public static final Set<String> b = SetsKt__SetsJVMKt.setOf("video_block");
    public static final Map<String, String> c = MapsKt__MapsKt.mapOf(new Pair("video_block", "block_cnt"), new Pair("video_block", "block_wait_time"));

    @Override // X.InterfaceC594602Dl
    public final Set<String> LIZ() {
        return b;
    }

    @Override // X.InterfaceC594602Dl
    public final void LIZIZ(String event, C19948512ue params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        C19948412ud c19948412ud = C19948412ud.LIZIZ;
        c19948412ud.getClass();
        if (C19948412ud.LIZJ && Intrinsics.areEqual(event, "video_block")) {
            float fLJ = params.LJ("duration");
            c19948412ud.LIZ("block_wait_time", Float.valueOf(fLJ), false);
            if (fLJ >= 1000.0f) {
                c19948412ud.LIZ("block_cnt", Float.valueOf(1.0f), false);
            }
        }
    }
}
