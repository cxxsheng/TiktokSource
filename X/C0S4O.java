package X;

import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.ss.android.vesdk.VECommonCallback;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0S4O, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S4O {
    public final CopyOnWriteArrayList<VECommonCallback> LIZ = new CopyOnWriteArrayList<>();
    public final C0S4P LIZIZ = new INLEListenerCommon() { // from class: X.0S4P
        @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
        public final void LLIIIL(int i, long j, float f, String str) {
            Iterator<VECommonCallback> it = this.a.LIZ.iterator();
            while (it.hasNext()) {
                it.next().onCallback(i, (int) j, f, str);
            }
        }
    };
}
