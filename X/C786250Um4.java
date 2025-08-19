package X;

import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Um4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786250Um4 implements ActivityStack.OnAppBackGroundListener {
    public static final C786250Um4 a = new C786250Um4();
    public static Function0<Unit> b;
    public static Function0<Unit> c;

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        C789890Urw.LIZIZ.LIZ(new C785940UlZ(true));
        Function0<Unit> function0 = b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        C789890Urw c789890Urw = C789890Urw.LIZIZ;
        c789890Urw.LIZ(new C785940UlZ(false));
        c789890Urw.LIZ(new C785950Ula(false));
        Function0<Unit> function0 = c;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
