package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08UQ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08UQ extends AbstractC1456330ntM {
    public final MessageSource LIZJ;
    public final C21049917Iw LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Function0<Unit> LJI;
    public final String LJII;
    public final Function0<Unit> LJIIIIZZ;

    public final Object[] LJII() {
        return new Object[]{this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08UQ) {
            return CheckNpe.checkEqual(((C08UQ) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatLinkMessage:%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    @Override // X.AbstractC1456330ntM
    public final MessageSource LJFF() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08UQ(MessageSource source, C21049917Iw userInfo, String content, Function0 handleDeny, Function0 handleAccept) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(handleDeny, "handleDeny");
        Intrinsics.checkNotNullParameter(handleAccept, "handleAccept");
        this.LIZJ = source;
        this.LIZLLL = userInfo;
        this.LJ = content;
        this.LJFF = "拒绝";
        this.LJI = handleDeny;
        this.LJII = "接受";
        this.LJIIIIZZ = handleAccept;
    }
}
