package X;

import com.benchmark.collection.ByteBenchV2;
import com.benchmark.collection.service.ByteBenchProcessInterface;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Callable;

/* renamed from: X.1Diq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class CallableC2267811Diq implements Callable<Void> {
    public final /* synthetic */ String a;
    public final /* synthetic */ ByteBenchV2 b;

    @Override // java.util.concurrent.Callable
    public final Void call() {
        int iLoadByteBench;
        C2267801Dip c2267801Dip = this.b.LIZIZ;
        String str = this.a;
        ByteBenchProcessInterface byteBenchProcessInterface = c2267801Dip.LJFF;
        if (byteBenchProcessInterface != null && str != null) {
            iLoadByteBench = byteBenchProcessInterface.loadByteBench(str);
        } else {
            iLoadByteBench = -100;
        }
        if (iLoadByteBench == 0) {
            this.b.LIZ.LIZIZ(103, "load Task success");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mProcess.loadByteBench failed: ");
        sb.append(iLoadByteBench);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZIZ("BytebenchV2");
        this.b.LIZ.LIZ(103, iLoadByteBench, "loadBytebenchToNative failed");
        return null;
    }

    public CallableC2267811Diq(ByteBenchV2 byteBenchV2, String str) {
        this.b = byteBenchV2;
        this.a = str;
    }
}
