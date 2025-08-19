package com.bytedance.android.livesdk.arch.task;

import X.AbstractC1621970sCW;
import X.AbstractC1622330sD6;
import X.AbstractC1622700sDh;
import X.C1622070sCg;
import X.InterfaceC1622720sDj;
import X.InterfaceC1622870sDy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LogRecordTask extends AbstractC1622700sDh {
    public LogRecordTask() {
        super(TaskId.LogRecord);
    }

    @Override // X.AbstractC1622700sDh
    public final void LJFF(InterfaceC1622870sDy session) {
        Intrinsics.checkNotNullParameter(session, "session");
        AbstractC1621970sCW abstractC1621970sCWLJIILL = ((C1622070sCg) session.LJ()).LJIILL();
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0 = session.LIZJ().LX0(abstractC1621970sCWLJIILL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("容器-");
        sb.append(abstractC1621970sCWLJIILL.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("\npending", CollectionsKt___CollectionsKt.joinToString$default(interfaceC1622720sDjLX0.LJIIIZ(), null, null, null, 0, null, AFLambdaS390S0000000_32.get$arr$(92), 31, null));
        linkedHashMap.put("\nshowing", CollectionsKt___CollectionsKt.joinToString$default(interfaceC1622720sDjLX0.LLILLL(), null, null, null, 0, null, AFLambdaS390S0000000_32.get$arr$(93), 31, null));
        linkedHashMap.put("\nwaiting", CollectionsKt___CollectionsKt.joinToString$default(interfaceC1622720sDjLX0.LJIIIIZZ(), null, null, null, 0, null, AFLambdaS390S0000000_32.get$arr$(94), 31, null));
        AbstractC1622700sDh.LJII(strRelease, linkedHashMap);
        AbstractC1622700sDh.LIZLLL(this);
    }
}
