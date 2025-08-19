package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.page.manager.ObserveManager;
import com.ss.android.ugc.aweme.tetris.page.manager.RouteManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209221BRt extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public FragmentActivity a;
    public final C2209421BSn b;
    public final ObserveManager c;
    public final C2209391BSk d;
    public final RouteManager e;
    public final C2209371BSi f;
    public C2209381BSj g;

    @JvmStatic
    public static final C2209221BRt Yk1(FragmentActivity fragmentActivity) {
        return C2209211BRs.LIZ(fragmentActivity);
    }

    public C2209221BRt(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        C2209421BSn c2209421BSn = new C2209421BSn();
        this.b = c2209421BSn;
        ObserveManager observeManager = new ObserveManager();
        this.c = observeManager;
        this.d = new C2209391BSk(c2209421BSn);
        RouteManager routeManager = new RouteManager(observeManager);
        this.e = routeManager;
        this.f = new C2209371BSi(observeManager, c2209421BSn);
        this.g = new C2209381BSj(routeManager, c2209421BSn, this.a);
    }
}
