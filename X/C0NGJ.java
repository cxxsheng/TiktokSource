package X;

import android.content.ComponentCallbacks2;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.0NGJ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NGJ {
    public static final /* synthetic */ C0NGJ LIZ = new C0NGJ();

    public static C0NE6 LIZ() {
        ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof LifecycleOwner) {
            C788130Up6.LIZ.getClass();
            return (C0NE6) C788130Up6.LJFF(C0NE6.class, (LifecycleOwner) mainActivity);
        }
        return null;
    }
}
