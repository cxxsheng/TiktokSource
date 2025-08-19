package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.158R, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C158R implements InterfaceC205119157y {
    public final InterfaceC1862120yRr LIZ;

    @Override // X.InterfaceC205119157y
    public final void LIZ(C157B noticeCountMessage) {
        Intrinsics.checkNotNullParameter(noticeCountMessage, "noticeCountMessage");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPointListenerProxyKt$unwrap$Internal:%s", this.LIZ);
    }

    public C158R(C1861980yRd real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C158R)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C158R) obj).LIZ}, new Object[]{this.LIZ});
    }
}
