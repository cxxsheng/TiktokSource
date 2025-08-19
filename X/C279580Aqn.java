package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Aqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final /* synthetic */ class C279580Aqn implements Function1 {
    public final /* synthetic */ C279570Aqm a;
    public final /* synthetic */ long b;

    public /* synthetic */ C279580Aqn(C279570Aqm c279570Aqm, long j) {
        this.a = c279570Aqm;
        this.b = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C279570Aqm c279570Aqm = this.a;
        long j = this.b;
        Integer num = (Integer) obj;
        if (c279570Aqm.L != null) {
            int iIntValue = num.intValue();
            int i = c279570Aqm.N;
            if (iIntValue <= i && i > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doRemoveRoom: index degrade ");
                sb.append(c279570Aqm.N);
                c279570Aqm.LJJJJIZL(StringBuilderCache.release(sb));
                c279570Aqm.N--;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= c279570Aqm.L.size()) {
                    break;
                }
                long roomId = c279570Aqm.L.get(i2).getRoomId();
                if (roomId >= 0 && roomId == j) {
                    c279570Aqm.L.remove(i2);
                    break;
                }
                i2++;
            }
        }
        c279570Aqm.LJJI();
        return null;
    }
}
