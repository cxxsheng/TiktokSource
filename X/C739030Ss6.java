package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher.HashTagExtraStyleFetcher;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ss6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739030Ss6 {
    public final Function1<String, InterfaceC733950Sju> LIZ;
    public final Function0<List<InterfaceC733950Sju>> LIZIZ;
    public final Function0<HashTagExtraStyleFetcher> LIZJ;
    public final Function0<Integer> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C739030Ss6) {
            return CheckNpe.checkEqual(((C739030Ss6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HashTagStickerComponentConfig:%s,%s,%s,%s", LIZ());
    }

    public C739030Ss6(Function0 allStickerService, Function0 styleFetcher, Function0 duration, Function1 stickerContainerService) {
        Intrinsics.checkNotNullParameter(stickerContainerService, "stickerContainerService");
        Intrinsics.checkNotNullParameter(allStickerService, "allStickerService");
        Intrinsics.checkNotNullParameter(styleFetcher, "styleFetcher");
        Intrinsics.checkNotNullParameter(duration, "duration");
        this.LIZ = stickerContainerService;
        this.LIZIZ = allStickerService;
        this.LIZJ = styleFetcher;
        this.LIZLLL = duration;
    }
}
