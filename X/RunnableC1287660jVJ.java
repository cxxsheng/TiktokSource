package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0jVJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1287660jVJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ float c;
    public final /* synthetic */ C1287650jVI d;

    @Override // java.lang.Runnable
    public final void run() {
        C1287760jVT c1287760jVT = this.d.b.get(this.a);
        if (c1287760jVT == null) {
            this.d.b.put(this.a, new C1287760jVT(this.c));
        } else {
            c1287760jVT.LIZ += this.c;
            c1287760jVT.LIZJ++;
        }
    }

    public RunnableC1287660jVJ(C1287650jVI c1287650jVI, String str, Map map, float f) {
        this.d = c1287650jVI;
        this.a = str;
        this.b = map;
        this.c = f;
    }
}
