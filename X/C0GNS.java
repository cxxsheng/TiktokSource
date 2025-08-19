package X;

import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0GNS, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0GNS {
    void endConcurrentReportableProcedure(String str, String str2, C0GNG c0gng, Long l, Function1<? super C0GNX, Unit> function1);

    void endReportableProcedure(String str, String str2, Long l, Function1<? super C0GNX, Unit> function1);

    C0GNG startConcurrentReportableProcedure(String str, String str2, AIGCMobParams aIGCMobParams, Long l, Function1<? super C0GNX, Unit> function1);

    void startReportableProcedure(String str, String str2, Long l, Function1<? super C0GNP, ? extends List<C0GNQ>> function1, Function1<? super C0GNX, Unit> function12);

    void stepConcurrentEndAndReport(String str, String str2, C0GNG c0gng, Long l, Function1<? super C0GK2, Unit> function1);

    void stepConcurrentStartAndReport(String str, String str2, C0GNG c0gng, Long l, Function1<? super C0GK2, Unit> function1);

    void stepEndAndReport(String str, String str2, Long l, Function1<? super C0GK2, Unit> function1);

    void stepStartAndReport(String str, String str2, Long l, Function1<? super C0GK2, Unit> function1);
}
