package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419560GQl implements InterfaceC419670GQw {
    public final InterfaceC568000M9j a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCUgcFusionToolsPageQuickSelectorAlbumData:%s", this.a);
    }

    public C419560GQl(InterfaceC568000M9j media) {
        Intrinsics.checkNotNullParameter(media, "media");
        this.a = media;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419560GQl)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C419560GQl) obj).a}, new Object[]{this.a});
    }
}
