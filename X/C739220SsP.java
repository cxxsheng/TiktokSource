package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739220SsP {
    public final Function0<InterfaceC733950Sju> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlashMobStickerComponentConfig:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C739220SsP(Function0<? extends InterfaceC733950Sju> stickerContainerService) {
        Intrinsics.checkNotNullParameter(stickerContainerService, "stickerContainerService");
        this.LIZ = stickerContainerService;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C739220SsP)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C739220SsP) obj).LIZ}, new Object[]{this.LIZ});
    }
}
