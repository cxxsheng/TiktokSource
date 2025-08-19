package X;

import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVS {
    public final String LIZ;
    public final String LIZIZ;
    public final AbstractC1790870waw LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final List<C1790480waJ> LJFF;
    public final C853280XSp LJI;
    public InterfaceC2210491BWq LJII;
    public Function1<? super BadgeTask, Unit> LJIIIIZZ;
    public Function3<? super C2210601BXb, ? super Boolean, ? super BadgeTask, Unit> LJIIIZ;
    public Function2<? super Integer, ? super Runnable, Unit> LJIIJ;

    public C1BVS(String str, String str2, AbstractC1790870waw callFrom, String badgeType, String componentId, List<C1790480waJ> list, C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(callFrom, "callFrom");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = callFrom;
        this.LIZLLL = badgeType;
        this.LJ = componentId;
        this.LJFF = list;
        this.LJI = c853280XSp;
    }
}
