package X;

import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.0Mrv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC586040Mrv implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public RunnableC586040Mrv(String str, Object obj, String str2, Object obj2) {
        this.a = obj;
        this.b = obj2;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String jSONString = ECHybridGsonUtilKt.toJSONString(this.a);
        String jSONString2 = ECHybridGsonUtilKt.toJSONString(this.b);
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append(" request api key is ");
        sb.append(this.d);
        sb.append(", request is ");
        sb.append(jSONString);
        sb.append(", header is ");
        sb.append(jSONString2);
        ECMallLogUtil.LJFF(4, c588560Mvz, StringBuilderCache.release(sb), null, 24);
    }
}
