package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nnw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452970nnw extends AbstractC1456330ntM {
    public final MessageSource LIZJ;

    @Override // X.AbstractC1456330ntM
    public final MessageSource LJFF() {
        return this.LIZJ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZJ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatHideMessage:%s", this.LIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1452970nnw(MessageSource source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZJ = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1452970nnw)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1452970nnw) obj).LIZJ}, new Object[]{this.LIZJ});
    }
}
