package X;

import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Up2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788090Up2 {
    public static long LIZ = Long.MAX_VALUE;
    public static boolean LIZIZ;
    public static TransmitHandler LIZJ;
    public static boolean LIZLLL;
    public static long LJ;
    public static final ActivityStack.OnAppBackGroundListener LJFF = new ActivityStack.OnAppBackGroundListener() { // from class: X.0Up3
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            C788090Up2.LJ = System.currentTimeMillis();
        }
    };
}
