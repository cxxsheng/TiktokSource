package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.1CfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240191CfO {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance r8, com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            java.lang.String r0 = "entrance"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7 = 0
            if (r9 == 0) goto L13
            boolean r0 = r8.getEnable()
            if (r0 != 0) goto L14
            java.lang.String r0 = "canShow false: disabled"
            LIZIZ(r8, r9, r0)
        L13:
            return r7
        L14:
            X.1CfP r0 = com.ss.android.ugc.aweme.feed.llm.store.LLMBarState.Companion
            r0.getClass()
            java.util.Map<java.lang.Integer, com.ss.android.ugc.aweme.feed.llm.store.LLMBarState> r1 = com.ss.android.ugc.aweme.feed.llm.store.LLMBarState.stateMap
            r0 = 0
            int r0 = X.C411540Fy9.LIZ(r9, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L38
            com.ss.android.ugc.aweme.feed.llm.store.LLMBarState r0 = com.ss.android.ugc.aweme.feed.llm.store.LLMBarState.STATE_HIDE
            if (r1 == r0) goto L13
            com.ss.android.ugc.aweme.feed.llm.store.LLMBarState r0 = com.ss.android.ugc.aweme.feed.llm.store.LLMBarState.STATE_EXCLUDE
            if (r1 == r0) goto L13
            com.ss.android.ugc.aweme.feed.llm.store.LLMBarState r0 = com.ss.android.ugc.aweme.feed.llm.store.LLMBarState.STATE_PREPARE
            if (r1 == r0) goto L38
        L36:
            r7 = 1
            return r7
        L38:
            long r0 = java.lang.System.currentTimeMillis()
            long r4 = r8.getLastShowTS()
            long r2 = r0 - r4
            float r6 = (float) r2
            float r5 = r8.getSInterval()
            r3 = 60000(0xea60, double:2.9644E-319)
            float r2 = (float) r3
            float r5 = r5 * r2
            int r2 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r2 >= 0) goto L56
            java.lang.String r0 = "canShow false: interval check"
            LIZIZ(r8, r9, r0)
            return r7
        L56:
            long r2 = r8.getLastShowTS()
            java.util.Calendar r4 = java.util.Calendar.getInstance()
            r4.setTimeInMillis(r0)
            r0 = 6
            int r1 = r4.get(r0)
            r4.setTimeInMillis(r2)
            int r0 = r4.get(r0)
            if (r1 != r0) goto L36
            java.lang.String r0 = "canShow false: frequency check"
            LIZIZ(r8, r9, r0)
            int r1 = r8.getShowTimesToday()
            int r0 = r8.getSMaximumShowTimesPerDay()
            if (r1 >= r0) goto L13
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2240191CfO.LIZ(com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static void LIZIZ(LLMEntrance lLMEntrance, Aweme aweme, String str) {
        String type;
        StringBuilder sb = StringBuilderCache.get();
        String aid = null;
        if (lLMEntrance != null) {
            type = lLMEntrance.getType();
        } else {
            type = null;
        }
        sb.append(type);
        sb.append("; ");
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append("; ");
        sb.append(str);
        StringBuilderCache.release(sb);
    }
}
