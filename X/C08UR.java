package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08UR, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08UR extends AbstractC1456330ntM {
    public final MessageSource LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Function0<Unit> LJFF;

    public final Object[] LJII() {
        return new Object[]{this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08UR) {
            return CheckNpe.checkEqual(((C08UR) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatWarnMessage:%s,%s,%s,%s", LJII());
    }

    @Override // X.AbstractC1456330ntM
    public final MessageSource LJFF() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08UR(MessageSource source, String content, String action, Function0<Unit> handle) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZJ = source;
        this.LIZLLL = content;
        this.LJ = action;
        this.LJFF = handle;
    }
}
