package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.onestep.utils.FastStartLiveHelper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i75, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234200i75 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final HashMap<Integer, WeakReference<FastStartLiveHelper>> LIZ = new HashMap<>();

    public final FastStartLiveHelper LIZ(FragmentActivity activity) {
        FastStartLiveHelper fastStartLiveHelper;
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<FastStartLiveHelper> weakReference = this.LIZ.get(Integer.valueOf(activity.hashCode()));
        if (weakReference == null || (fastStartLiveHelper = weakReference.get()) == null) {
            FastStartLiveHelper fastStartLiveHelper2 = new FastStartLiveHelper(activity);
            this.LIZ.put(Integer.valueOf(activity.hashCode()), new WeakReference<>(fastStartLiveHelper2));
            return fastStartLiveHelper2;
        }
        return fastStartLiveHelper;
    }
}
