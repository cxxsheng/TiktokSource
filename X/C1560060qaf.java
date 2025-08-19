package X;

import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qaf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560060qaf {
    public static final AtomicInteger LIZ = new AtomicInteger(1);
    public static String LIZIZ = "";

    public static boolean LIZIZ(String str, String str2) {
        String str3 = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return Intrinsics.areEqual(str3, StringBuilderCache.release(sb));
    }

    public static void LIZ(List list, final C1559740qa9 c1559740qa9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateQueue add: ");
        sb.append(list.size());
        sb.append('-');
        sb.append(c1559740qa9.LJIIJ.ordinal());
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final PrepareMeta prepareMeta = (PrepareMeta) it.next();
            if (prepareMeta.getTimeAddQueue() == 0) {
                prepareMeta.setTimeAddQueue(System.currentTimeMillis());
            }
            final int iOrdinal = ((3 - c1559740qa9.LJIIJ.ordinal()) * 10000000) + LIZ.getAndIncrement();
            ReqType reqType = prepareMeta.getReqType();
            String accessKey = prepareMeta.getAccessKey();
            String groupName = prepareMeta.getGroupName();
            prepareMeta.getChannel();
            final C1560700qbh c1560700qbh = new C1560700qbh(reqType, accessKey, groupName);
            ((ExecutorC436800Gxn) GeckoExecutors.LIZJ.getValue()).execute(new AbstractRunnableC1560600qbX(iOrdinal, c1560700qbh) { // from class: X.0qb8
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:108:0x02a8  */
                /* JADX WARN: Removed duplicated region for block: B:110:0x02ac  */
                /* JADX WARN: Removed duplicated region for block: B:113:0x02b5  */
                /* JADX WARN: Removed duplicated region for block: B:117:0x02d7  */
                /* JADX WARN: Removed duplicated region for block: B:140:0x032a  */
                /* JADX WARN: Removed duplicated region for block: B:204:0x043b  */
                /* JADX WARN: Removed duplicated region for block: B:99:0x0277  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 1329
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1560350qb8.run():void");
                }
            });
        }
    }
}
