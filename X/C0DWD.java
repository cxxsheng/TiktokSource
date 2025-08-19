package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxyManager;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DWD, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWD {
    public static JediViewHolderProxyManager LIZ(Lifecycle lifecycle, C0D52 c0d52) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        JediViewHolderProxyManager jediViewHolderProxyManager = (JediViewHolderProxyManager) ((WeakHashMap) c0d52.d).get(lifecycle);
        if (jediViewHolderProxyManager == null) {
            JediViewHolderProxyManager jediViewHolderProxyManager2 = new JediViewHolderProxyManager(lifecycle, c0d52);
            ((WeakHashMap) c0d52.d).put(lifecycle, jediViewHolderProxyManager2);
            return jediViewHolderProxyManager2;
        }
        return jediViewHolderProxyManager;
    }
}
