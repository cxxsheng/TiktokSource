package X;

import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0HBF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HBF implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C0HBG b;

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.a);
        Iterator it = ((ArrayList) this.b.d).iterator();
        while (it.hasNext()) {
            CrossProcessHelper.getInstance().callMethod((ProcessEnum) it.next(), "onAppStatusChanged", arrayList);
        }
    }

    public C0HBF(C0HBG c0hbg, String str) {
        this.b = c0hbg;
        this.a = str;
    }
}
