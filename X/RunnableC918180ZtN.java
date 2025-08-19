package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0ZtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC918180ZtN implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Map<String, String> b;

    public RunnableC918180ZtN(boolean z, Map<String, String> map) {
        this.a = z;
        this.b = map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r13 = this;
            boolean r0 = r13.a
            r6 = 0
            if (r0 != 0) goto L23
            java.util.Map<java.lang.String, java.lang.String> r1 = r13.b
            if (r1 == 0) goto L1a
            java.lang.String r0 = "definition"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L1a
            int r0 = r1.hashCode()
            switch(r0) {
                case 853726: goto L62;
                case 1075212: goto L73;
                case 1151264: goto L85;
                case 1257005: goto L97;
                default: goto L1a;
            }
        L1a:
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter r0 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.b
            r0.getClass()
            r0 = 4
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.LJIIJJI(r0)
        L23:
            r11 = -1
            r7 = 0
            r10 = 0
        L27:
            java.util.List<java.lang.String> r9 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.W
            int r0 = r9.size()
            r2 = 0
            if (r7 >= r0) goto Laa
            android.util.SparseArray<java.lang.Long> r8 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.V
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.Object r0 = r8.get(r7, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            long r4 = r0.longValue()
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter r0 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.b
            com.bytedance.android.live.core.utils.IKevaOrSpHelper r1 = r0.LJII()
            java.lang.Object r0 = r9.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            long r0 = r1.getLong(r0, r2)
            long r4 = r4 + r0
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            r8.put(r7, r0)
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r0 >= 0) goto L5f
            r10 = r7
            r11 = r4
        L5f:
            int r7 = r7 + 1
            goto L27
        L62:
            java.lang.String r0 = "标清"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1a
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter r0 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.b
            r0.getClass()
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.LJIIJJI(r6)
            goto L23
        L73:
            java.lang.String r0 = "蓝光"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1a
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter r0 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.b
            r0.getClass()
            r0 = 3
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.LJIIJJI(r0)
            goto L23
        L85:
            java.lang.String r0 = "超清"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1a
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter r0 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.b
            r0.getClass()
            r0 = 2
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.LJIIJJI(r0)
            goto L23
        L97:
            java.lang.String r0 = "高清"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1a
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter r0 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.b
            r0.getClass()
            r0 = 1
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.LJIIJJI(r0)
            goto L23
        Laa:
            com.bytedance.android.live.impl.service.FeatureManager r5 = com.bytedance.android.live.impl.service.FeatureManager.LIZ
            java.util.HashMap<java.lang.Integer, java.lang.String> r1 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.f5805X
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            java.lang.Object r4 = r1.get(r0)
            com.bytedance.android.live.feature.api.FeatureType r1 = com.bytedance.android.live.feature.api.FeatureType.DYNAMIC
            java.lang.String r0 = "watch_most_definition"
            r5.LJIILL(r0, r4, r1)
            boolean r0 = r13.a
            if (r0 != 0) goto Lea
        Lc1:
            android.util.SparseArray<java.lang.Long> r1 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.V
            int r0 = r1.size()
            if (r6 >= r0) goto Lea
            com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter r0 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.b
            com.bytedance.android.live.core.utils.IKevaOrSpHelper r5 = r0.LJII()
            java.util.List<java.lang.String> r0 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.W
            java.lang.Object r4 = r0.get(r6)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.Object r1 = r1.get(r6, r0)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r5.put(r4, r1)
            int r6 = r6 + 1
            goto Lc1
        Lea:
            android.util.SparseArray<java.lang.Long> r0 = com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter.V
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC918180ZtN.run():void");
    }
}
