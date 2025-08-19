package X;

import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.service.experiment.SessionForceInsertPrioritySetting;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515820K4r implements InterfaceC503740JiT {
    public static final C515820K4r LIZ = new C515820K4r();
    public static Pair<String, ? extends Set<String>> LIZIZ;

    static {
        BaseSessionListLogic.Companion.LJIIL(new InterfaceC515840K4t() { // from class: X.0K4s
            @Override // X.InterfaceC515840K4t
            public final void insertOrUpdateSessionData(AbstractC1860600yPP data, UpdateConversationInfo updateConversationInfo, TraceLog traceLog) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            }

            @Override // X.InterfaceC515840K4t
            public final void onDeleteSessionData(AbstractC1860600yPP data, TraceLog traceLog) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            }

            @Override // X.InterfaceC515840K4t
            public final void onQuerySessionData(Map<String, AbstractC1860600yPP> dataList, TraceLog traceLog) {
                Intrinsics.checkNotNullParameter(dataList, "dataList");
            }

            @Override // X.InterfaceC515840K4t
            public final void onUpdateBusinessData(List<BaseCellModel> list, TraceLog traceLog) {
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            }

            @Override // X.InterfaceC515840K4t
            public final void onUpdateExternalInteract(AbstractC1861480yQp interact, TraceLog traceLog) {
                Intrinsics.checkNotNullParameter(interact, "interact");
                Intrinsics.checkNotNullParameter(traceLog, "traceLog");
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
            
                r2.remove();
             */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
            
                if (r3.isEmpty() == false) goto L20;
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
            
                r2 = com.bytedance.memoryx.StringBuilderCache.get();
                r2.append("onDeleteInteract,type");
                r0 = X.C515820K4r.LIZIZ;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
            
                if (r0 == null) goto L19;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
            
                r0 = r0.getFirst();
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
            
                r2.append(r0);
                r2.append(" deleted");
                com.ss.android.ugc.aweme.im.service.utils.IMLog.i(com.bytedance.memoryx.StringBuilderCache.release(r2));
                X.C515820K4r.LIZIZ = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
            
                r0 = null;
             */
            @Override // X.InterfaceC515840K4t
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onDeleteExternalInteract(java.lang.String r6, com.bytedance.im.core.model.metrics.TraceLog r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "id"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "traceLog"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    X.0K4r r4 = X.C515820K4r.LIZ
                    monitor-enter(r4)
                    kotlin.Pair<java.lang.String, ? extends java.util.Set<java.lang.String>> r0 = X.C515820K4r.LIZIZ     // Catch: java.lang.Throwable -> L67
                    if (r0 == 0) goto L65
                    java.lang.Object r3 = r0.getSecond()     // Catch: java.lang.Throwable -> L67
                    java.util.Set r3 = (java.util.Set) r3     // Catch: java.lang.Throwable -> L67
                    if (r3 == 0) goto L65
                    java.util.Iterator r2 = r3.iterator()     // Catch: java.lang.Throwable -> L67
                L1d:
                    boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L67
                    if (r0 == 0) goto L65
                    java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L67
                    java.lang.String r0 = "next(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L67
                    java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L67
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)     // Catch: java.lang.Throwable -> L67
                    if (r0 == 0) goto L1d
                    r2.remove()     // Catch: java.lang.Throwable -> L67
                    boolean r0 = r3.isEmpty()     // Catch: java.lang.Throwable -> L67
                    if (r0 == 0) goto L65
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L67
                    java.lang.String r0 = "onDeleteInteract,type"
                    r2.append(r0)     // Catch: java.lang.Throwable -> L67
                    kotlin.Pair<java.lang.String, ? extends java.util.Set<java.lang.String>> r0 = X.C515820K4r.LIZIZ     // Catch: java.lang.Throwable -> L67
                    r1 = 0
                    if (r0 == 0) goto L63
                    java.lang.Object r0 = r0.getFirst()     // Catch: java.lang.Throwable -> L67
                    java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L67
                L51:
                    r2.append(r0)     // Catch: java.lang.Throwable -> L67
                    java.lang.String r0 = " deleted"
                    r2.append(r0)     // Catch: java.lang.Throwable -> L67
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> L67
                    com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)     // Catch: java.lang.Throwable -> L67
                    X.C515820K4r.LIZIZ = r1     // Catch: java.lang.Throwable -> L67
                    goto L65
                L63:
                    r0 = r1
                    goto L51
                L65:
                    monitor-exit(r4)
                    return
                L67:
                    r0 = move-exception
                    monitor-exit(r4)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C515830K4s.onDeleteExternalInteract(java.lang.String, com.bytedance.im.core.model.metrics.TraceLog):void");
            }
        });
    }

    @Override // X.InterfaceC503740JiT
    public final synchronized void LIZ(AbstractC1861480yQp interact, String targetType, Function2<? super Boolean, ? super String, Unit> function2) {
        String first;
        Set<String> second;
        int i;
        Set<String> second2;
        Intrinsics.checkNotNullParameter(interact, "interact");
        Intrinsics.checkNotNullParameter(targetType, "targetType");
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("SessionForceInsertMgr_tryInsertSessionInteract", true);
        Pair<String, ? extends Set<String>> pair = LIZIZ;
        if (pair == null || (first = pair.getFirst()) == null) {
            first = "";
        }
        int iLIZ = SessionForceInsertPrioritySetting.LIZ(targetType);
        int iLIZ2 = SessionForceInsertPrioritySetting.LIZ(first);
        if (iLIZ2 > iLIZ) {
            Pair<String, ? extends Set<String>> pair2 = LIZIZ;
            if (pair2 != null && (second2 = pair2.getSecond()) != null) {
                i = 0;
                for (String str : second2) {
                    i++;
                    C1859830yOA.LJIIIIZZ().getClass();
                    C1859830yOA.LJFF(str, traceLog);
                }
            } else {
                i = 0;
            }
            C1859830yOA.LJIIIIZZ().getClass();
            C1859830yOA.LJIIL(interact, traceLog);
            LIZIZ = new Pair<>(targetType, SetsKt__SetsKt.mutableSetOf(interact.a));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("type:");
            sb.append(targetType);
            sb.append(" replace type=");
            sb.append(first);
            sb.append(",currentShowSize=");
            sb.append(i);
            IMLog.i("SessionForceInsertMgr", StringBuilderCache.release(sb));
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, null);
            }
        } else if (iLIZ == iLIZ2) {
            C1859830yOA.LJIIIIZZ().getClass();
            C1859830yOA.LJIIL(interact, traceLog);
            Pair<String, ? extends Set<String>> pair3 = LIZIZ;
            if (pair3 != null && (second = pair3.getSecond()) != null) {
                second.add(interact.a);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("type:");
            sb2.append(targetType);
            sb2.append(" append session");
            IMLog.i("SessionForceInsertMgr", StringBuilderCache.release(sb2));
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, null);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("request show ");
            sb3.append(targetType);
            sb3.append(" priority is low, current showType is ");
            sb3.append(first);
            String strRelease = StringBuilderCache.release(sb3);
            IMLog.i("SessionForceInsertMgr", strRelease);
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, strRelease);
            }
        }
    }
}
