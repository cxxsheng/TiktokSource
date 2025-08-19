package X;

import android.text.Spannable;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08UW, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08UW extends AbstractC1456330ntM {
    public final MessageSource LIZJ;
    public final Spannable LIZLLL;

    public final Object[] LJII() {
        return new Object[]{this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08UW) {
            return CheckNpe.checkEqual(((C08UW) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatTeamApplyMessage:%s,%s", LJII());
    }

    @Override // X.AbstractC1456330ntM
    public final MessageSource LJFF() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08UW(MessageSource source, Spannable content) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZJ = source;
        this.LIZLLL = content;
    }
}
