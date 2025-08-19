package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yUU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863750yUU {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1863750yUU) {
            return CheckNpe.checkEqual(((C1863750yUU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GlobalPlaneTopWindowMobParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1863750yUU(String enterFrom, String eventType, String showType, String previousTab, String closeType, String chatCellCnt, String messageShowCnt, String noticeList, String duration, String skylightProcessDuration) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(previousTab, "previousTab");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        Intrinsics.checkNotNullParameter(chatCellCnt, "chatCellCnt");
        Intrinsics.checkNotNullParameter(messageShowCnt, "messageShowCnt");
        Intrinsics.checkNotNullParameter(noticeList, "noticeList");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(skylightProcessDuration, "skylightProcessDuration");
        this.LIZ = enterFrom;
        this.LIZIZ = eventType;
        this.LIZJ = showType;
        this.LIZLLL = previousTab;
        this.LJ = closeType;
        this.LJFF = chatCellCnt;
        this.LJI = "number_dot";
        this.LJII = messageShowCnt;
        this.LJIIIIZZ = noticeList;
        this.LJIIIZ = duration;
        this.LJIIJ = skylightProcessDuration;
    }
}
