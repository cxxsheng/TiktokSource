package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.collection.WeakContainer;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.0Wbc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830730Wbc {
    public static final C830730Wbc LIZ = new C830730Wbc();
    public static final LinkedList<Activity> LIZIZ = new LinkedList<>();
    public static final WeakContainer<Activity> LIZJ = new WeakContainer<>();

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized Activity LIZ() {
        Iterator<Activity> it = LIZJ.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if ((next instanceof LifecycleOwner) && ((LifecycleOwner) next).getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                return next;
            }
        }
        return null;
    }
}
