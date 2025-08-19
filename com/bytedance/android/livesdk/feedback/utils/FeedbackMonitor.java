package com.bytedance.android.livesdk.feedback.utils;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FeedbackMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Monitor {
        public String LIZ = "";
        public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(476));

        /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZLLL() {
            /*
                r3 = this;
                java.lang.String r2 = r3.LIZ
                if (r2 == 0) goto L2a
                int r0 = r2.length()
                if (r0 <= 0) goto L2a
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "the page is "
                r1.append(r0)
                r1.append(r2)
                java.lang.String r0 = ".\n"
                r1.append(r0)
                kotlin.Lazy r0 = r3.LIZIZ
                java.lang.Object r0 = r0.getValue()
                r1.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                if (r1 != 0) goto L3b
            L2a:
                kotlin.Lazy r0 = r3.LIZIZ
                java.lang.Object r0 = r0.getValue()
                java.lang.StringBuilder r0 = (java.lang.StringBuilder) r0
                java.lang.String r1 = r0.toString()
                java.lang.String r0 = "toString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            L3b:
                java.lang.String r0 = "LightFeedbackMonitor"
                com.bytedance.android.live.core.log.ALogger.i(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor.Monitor.LIZLLL():void");
        }

        public final void LIZIZ(Pair... pairs) {
            Object second;
            Intrinsics.checkNotNullParameter(pairs, "pairs");
            for (Pair pair : pairs) {
                if (pair != null && (second = pair.getSecond()) != null) {
                    LIZ(second, (String) pair.getFirst());
                }
            }
        }

        public final void LIZJ(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = (StringBuilder) this.LIZIZ.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(msg);
            sb2.append('\n');
            sb.append(StringBuilderCache.release(sb2));
        }

        public final void LIZ(Object value, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            StringBuilder sb = (StringBuilder) this.LIZIZ.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the ");
            sb2.append(key);
            sb2.append(" is ");
            sb2.append(value);
            sb2.append(".\n");
            sb.append(StringBuilderCache.release(sb2));
        }
    }
}
