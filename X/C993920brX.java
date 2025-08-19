package X;

import com.bytedance.locallife.aweme.groupon.basic.session.NearbyAppSessionManager;
import com.ss.android.ugc.aweme.basicmodule.bytesync.NearbyByteSyncManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993920brX {
    public static C993910brW LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C993910brW c993910brW = new C993910brW();
        c993910brW.LJIIZILJ(C990220blZ.LIZ());
        c993910brW.LJ(NearbyByteSyncManager.LIZJ);
        c993910brW.LJJIIZI(C1004010c7o.LIZIZ());
        c993910brW.LIZJ(NearbyAppSessionManager.LIZ());
        block.invoke(c993910brW);
        return c993910brW;
    }
}
