package X;

import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qqa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1569930qqa {
    public final C1569890qqW LIZ;
    public final Function1<C1569840qqR, Unit> LIZIZ;
    public final List<String> LIZJ;
    public final List<InterfaceC1570100qqr> LIZLLL;
    public final InterfaceC1561150qcQ LJ;
    public final InterfaceC1570150qqw LJFF;
    public HashMap<String, Object> LJI;

    public C1569930qqa(C1569890qqW landingPagePreloadConfig, Function1 sendReport, List customizedChecker, InterfaceC1561150qcQ interfaceC1561150qcQ, InterfaceC1570150qqw interfaceC1570150qqw, int i) {
        String landPageServiceName;
        if ((i & 2) != 0) {
            landPageServiceName = "__any__";
        } else {
            landPageServiceName = null;
        }
        sendReport = (i & 4) != 0 ? AFLambdaS389S0000000_31.get$arr$(0) : sendReport;
        customizedChecker = (i & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : customizedChecker;
        interfaceC1561150qcQ = (i & 32) != 0 ? null : interfaceC1561150qcQ;
        interfaceC1570150qqw = (i & 64) != 0 ? null : interfaceC1570150qqw;
        Intrinsics.checkNotNullParameter(landingPagePreloadConfig, "landingPagePreloadConfig");
        Intrinsics.checkNotNullParameter(landPageServiceName, "landPageServiceName");
        Intrinsics.checkNotNullParameter(sendReport, "sendReport");
        Intrinsics.checkNotNullParameter(customizedChecker, "customizedChecker");
        this.LIZ = landingPagePreloadConfig;
        this.LIZIZ = sendReport;
        this.LIZJ = null;
        this.LIZLLL = customizedChecker;
        this.LJ = interfaceC1561150qcQ;
        this.LJFF = interfaceC1570150qqw;
    }
}
