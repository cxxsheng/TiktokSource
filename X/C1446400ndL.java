package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* renamed from: X.0ndL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446400ndL implements InterfaceC1447010neK {
    public final int LIZ;
    public final ArrayList<InterfaceC1446410ndM> LIZIZ;
    public final C1446260nd7 LIZJ;

    @Override // X.InterfaceC1447010neK
    public final C1446260nd7 request() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1447010neK
    public final void Jh() {
        if (this.LIZ >= this.LIZIZ.size()) {
            return;
        }
        for (int i = this.LIZ; i < this.LIZIZ.size(); i++) {
            if (this.LIZIZ.get(i) != null) {
                this.LIZIZ.get(i).onInterceptFinish();
            }
        }
    }

    public final void LIZ() {
        if (this.LIZ >= this.LIZIZ.size()) {
            return;
        }
        for (int i = this.LIZ; i < this.LIZIZ.size(); i++) {
            if (this.LIZIZ.get(i) != null) {
                this.LIZIZ.get(i).LIZ();
            }
        }
    }

    @Override // X.InterfaceC1447010neK
    public final void process() {
        if (this.LIZ >= this.LIZIZ.size()) {
            return;
        }
        C1446400ndL c1446400ndL = new C1446400ndL(this.LIZ + 1, this.LIZIZ, this.LIZJ);
        InterfaceC1446410ndM interfaceC1446410ndM = this.LIZIZ.get(this.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index: ");
        sb.append(this.LIZ);
        sb.append(" , ");
        sb.append(interfaceC1446410ndM.getClass());
        sb.append(", start processing: ");
        sb.append(System.currentTimeMillis());
        ALogger.i("RealStartLiveInterceptorChain", StringBuilderCache.release(sb));
        interfaceC1446410ndM.LIZIZ(c1446400ndL);
    }

    public C1446400ndL(int i, ArrayList<InterfaceC1446410ndM> arrayList, C1446260nd7 c1446260nd7) {
        int size;
        this.LIZ = i;
        this.LIZIZ = arrayList;
        this.LIZJ = c1446260nd7;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptor ini index: ");
        sb.append(i);
        sb.append(", size: ");
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        sb.append(size);
        ALogger.i("RealStartLiveInterceptorChain", StringBuilderCache.release(sb));
    }
}
