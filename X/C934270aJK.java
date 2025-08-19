package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934270aJK implements WeakHandler.IHandler {
    public boolean a;
    public boolean b = true;
    public final List<Integer> c = new ArrayList();
    public final WeakHandler d;
    public final int e;
    public boolean f;

    public C934270aJK() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "NearbyC2ScrollMonitor_<init>_mHandler");
        this.d = weakHandler;
        this.e = 1001;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0097, code lost:
    
        r6 = r0;
     */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r11) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C934270aJK.handleMsg(android.os.Message):void");
    }

    public final void LIZ(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        boolean z = C012R.LIZ;
        if (C012R.LIZ) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    if (!this.f) {
                        this.b = true;
                    }
                    QmiHandler.removeMessages2(this.d, this.e);
                    return;
                }
                return;
            }
            this.b = false;
            this.f = true;
            ((ArrayList) this.c).clear();
            return;
        }
        this.d.sendEmptyMessageDelayed(this.e, 300L);
    }
}
