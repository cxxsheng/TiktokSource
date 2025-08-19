package X;

import android.os.Looper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;

/* renamed from: X.0jCa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276050jCa implements InterfaceC1276080jCd {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ Looper LIZIZ;

    public C1276050jCa(Looper looper, boolean z) {
        this.LIZ = z;
        this.LIZIZ = looper;
    }

    public final void LIZ(int i, int i2, int i3, int i4, CharSequence charSequence) {
        if (this.LIZ || ThreadMethodProxy.getLooperThread(this.LIZIZ) == ThreadMethodProxy.currentThread()) {
            synchronized (C1276040jCZ.LIZJ) {
                LinkedHashMap<Integer, C1276070jCc> linkedHashMap = C1276040jCZ.LIZLLL;
                C1276070jCc c1276070jCc = linkedHashMap.get(Integer.valueOf(i));
                if (c1276070jCc == null) {
                    linkedHashMap.put(Integer.valueOf(i), new C1276070jCc(i, i2, i3, i4, charSequence.toString()));
                } else if (c1276070jCc.LIZLLL != i4) {
                    C1276040jCZ.LJ.add(Integer.valueOf(i));
                }
            }
        }
    }
}
