package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0faX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137140faX {
    public final InterfaceC1137250fai LIZ;
    public final InterfaceC782870Ugc LIZIZ;
    public final InterfaceC1136370fZI LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1137140faX) {
            return CheckNpe.checkEqual(((C1137140faX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyBirdAtomicServices:%s,%s,%s", LIZ());
    }

    public C1137140faX(LuckyPageSceneServiceImpl pageSceneService, C800530VLs userStateService, C1134650fWW videoPlayService) {
        Intrinsics.checkNotNullParameter(pageSceneService, "pageSceneService");
        Intrinsics.checkNotNullParameter(userStateService, "userStateService");
        Intrinsics.checkNotNullParameter(videoPlayService, "videoPlayService");
        this.LIZ = pageSceneService;
        this.LIZIZ = userStateService;
        this.LIZJ = videoPlayService;
    }
}
