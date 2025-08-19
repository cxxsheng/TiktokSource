package X;

import android.view.View;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563310LwM {
    public final WeakHashMap<View, WeakReference<C563320LwN>> LIZ = new WeakHashMap<>();

    public final C563320LwN LIZ(int i, View view) {
        C563320LwN c563320LwN;
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            WeakReference<C563320LwN> weakReference = this.LIZ.get(view);
            if (weakReference != null && (c563320LwN = weakReference.get()) != null) {
                c563320LwN.LIZIZ = i;
                return c563320LwN;
            }
            C563320LwN c563320LwN2 = new C563320LwN(new WeakReference(view), i);
            synchronized (this.LIZ) {
                this.LIZ.put(view, new WeakReference<>(c563320LwN2));
            }
            return c563320LwN2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.mem17.vie33", "g", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try exception occur ");
            sb.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            return new C563320LwN(new WeakReference(view), i);
        }
    }
}
