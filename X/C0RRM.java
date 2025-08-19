package X;

import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.view.internal.main.DefaultTabBarProvider;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RRM, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RRM implements InterfaceC697190RGg {
    public final InterfaceC700130RRo a;
    public final InterfaceC691960QyN b;
    public final IStickerMob c;
    public final InterfaceC700260RSb d;
    public final InterfaceC708930Rke e;
    public C0RRQ f;
    public InterfaceC699930RQu g;
    public final boolean h;
    public InterfaceC1825350xUY<C1369710lde, Fragment> i;
    public InterfaceC1826480xWN j;
    public InterfaceC700250RSa k;
    public InterfaceC1825450xUi l;

    /* renamed from: m, reason: collision with root package name */
    public final List<InterfaceC696770REq> f2077m;
    public Function1<? super C1826370xWC, Unit> n;
    public final C1826370xWC o;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC697190RGg
    public final C1825270xUQ LIZ(AppCompatActivity activity, FrameLayout rootContainer, LifecycleOwner lifecycleOwner, FragmentManager fragmentManager) {
        C1826370xWC c1826370xWC;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Function1<? super C1826370xWC, Unit> function1 = this.n;
        if (function1 != null) {
            Object[] objArr = 0 == true ? 1 : 0;
            Object[] objArr2 = 0 == true ? 1 : 0;
            Object[] objArr3 = 0 == true ? 1 : 0;
            Object[] objArr4 = 0 == true ? 1 : 0;
            Object[] objArr5 = 0 == true ? 1 : 0;
            Object[] objArr6 = 0 == true ? 1 : 0;
            Object[] objArr7 = 0 == true ? 1 : 0;
            c1826370xWC = new C1826370xWC(0, objArr, null, objArr2, objArr3, objArr4, objArr5, 0L, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr6, objArr7, 0.0f, 1048575);
            function1.invoke(c1826370xWC);
        } else {
            c1826370xWC = this.o;
            if (c1826370xWC == null) {
                Object[] objArr8 = 0 == true ? 1 : 0;
                Object[] objArr9 = 0 == true ? 1 : 0;
                Object[] objArr10 = 0 == true ? 1 : 0;
                Object[] objArr11 = 0 == true ? 1 : 0;
                Object[] objArr12 = 0 == true ? 1 : 0;
                Object[] objArr13 = 0 == true ? 1 : 0;
                Object[] objArr14 = 0 == true ? 1 : 0;
                c1826370xWC = new C1826370xWC(0, objArr8, null, objArr9, objArr10, objArr11, objArr12, 0L, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr13, objArr14, 0.0f, 1048575);
            }
        }
        C0RSW c0rsw = new C0RSW(this.a, this.b, this.c, this.d, this.e, c1826370xWC.LJIIL);
        C1825260xUP c1825260xUP = new C1825260xUP(this.f, this.g, c1826370xWC.LJIIJJI.LJJIFFI, 120);
        InterfaceC700250RSa interfaceC700250RSa = this.k;
        InterfaceC1825350xUY<C1369710lde, Fragment> interfaceC1825350xUY = this.i;
        InterfaceC1826480xWN interfaceC1826480xWN = this.j;
        boolean z = this.h;
        InterfaceC1825450xUi searchStickerViewModel = this.l;
        if (searchStickerViewModel == null) {
            searchStickerViewModel = new SearchStickerViewModel(activity, this.a, this.b, this.e, null, false, false, null);
        }
        C1825270xUQ c1825270xUQ = new C1825270xUQ(activity, rootContainer, lifecycleOwner, fragmentManager, c1826370xWC, c0rsw, c1825260xUP, interfaceC700250RSa, interfaceC1825350xUY, interfaceC1826480xWN, z, searchStickerViewModel);
        Iterator it = ((ArrayList) this.f2077m).iterator();
        while (it.hasNext()) {
            c1825270xUQ.k.LLJ((InterfaceC696770REq) it.next());
        }
        return c1825270xUQ;
    }

    public C0RRM(InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, IStickerMob stickerMobHelper, InterfaceC700260RSb stickerMonitor, InterfaceC708930Rke stickerTagHandler) {
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(stickerMobHelper, "stickerMobHelper");
        Intrinsics.checkNotNullParameter(stickerMonitor, "stickerMonitor");
        Intrinsics.checkNotNullParameter(stickerTagHandler, "stickerTagHandler");
        this.a = stickerDataManager;
        this.b = clickController;
        this.c = stickerMobHelper;
        this.d = stickerMonitor;
        this.e = stickerTagHandler;
        this.h = true;
        this.j = new DefaultTabBarProvider();
        this.f2077m = new ArrayList();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "call the other constructor and call setStickerConfigBuilder to config this")
    public C0RRM(C1826370xWC c1826370xWC, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, IStickerMob stickerMobHelper, InterfaceC700260RSb stickerMonitor, InterfaceC708930Rke stickerTagHandler) {
        this(stickerDataManager, clickController, stickerMobHelper, stickerMonitor, stickerTagHandler);
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(stickerMobHelper, "stickerMobHelper");
        Intrinsics.checkNotNullParameter(stickerMonitor, "stickerMonitor");
        Intrinsics.checkNotNullParameter(stickerTagHandler, "stickerTagHandler");
        this.o = c1826370xWC;
    }
}
