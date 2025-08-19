package X;

import android.content.ComponentCallbacks2;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.0XYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854870XYs {
    public static C13EV LIZ() {
        ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof LifecycleOwner) {
            C788130Up6.LIZ.getClass();
            return (C13EV) C788130Up6.LJFF(C13EV.class, (LifecycleOwner) mainActivity);
        }
        return null;
    }
}
