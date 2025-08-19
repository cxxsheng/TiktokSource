package X;

import android.content.ComponentCallbacks2;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBar;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.03rC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1014703rC {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ() {
        ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof LifecycleOwner) {
            C788130Up6.LIZ.getClass();
            C1BRK c1brk = (C1BRK) C788130Up6.LJFF(C1BRK.class, (LifecycleOwner) mainActivity);
            if (c1brk != null && (c1brk instanceof InterfaceC1015203rH)) {
                MainTitleBar mainTitleBarLJJIIJ = ((InterfaceC1015203rH) c1brk).LJJIIJ();
                if (mainTitleBarLJJIIJ instanceof View) {
                    return mainTitleBarLJJIIJ;
                }
            }
        }
        return null;
    }
}
