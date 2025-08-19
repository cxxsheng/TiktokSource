package X;

import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.sticker.panel.BaseStickerViewImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xUQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825270xUQ extends BaseStickerViewImpl {
    public final AppCompatActivity l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f3774m;
    public final FragmentManager n;
    public final C1826370xWC o;
    public final C0RSW p;
    public final C1825260xUP q;
    public final InterfaceC700250RSa r;
    public final InterfaceC1825350xUY<C1369710lde, Fragment> s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1826480xWN f3775t;
    public final boolean u;
    public final InterfaceC1825450xUi v;
    public final InterfaceC691960QyN w;

    @Override // X.C0ROC
    public final C1826370xWC My() {
        return this.o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1825270xUQ(AppCompatActivity activity, FrameLayout rootContainer, LifecycleOwner lifecycleOwner, FragmentManager fragmentManager, C1826370xWC stickerViewConfigure, C0RSW requiredDependency, C1825260xUP optionalDependency, InterfaceC700250RSa interfaceC700250RSa, InterfaceC1825350xUY<C1369710lde, Fragment> interfaceC1825350xUY, InterfaceC1826480xWN tabBarProvider, boolean z, InterfaceC1825450xUi searchStickerViewModel) {
        super(lifecycleOwner, requiredDependency.LIZ);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(tabBarProvider, "tabBarProvider");
        Intrinsics.checkNotNullParameter(searchStickerViewModel, "searchStickerViewModel");
        this.l = activity;
        this.f3774m = rootContainer;
        this.n = fragmentManager;
        this.o = stickerViewConfigure;
        this.p = requiredDependency;
        this.q = optionalDependency;
        this.r = interfaceC700250RSa;
        this.s = interfaceC1825350xUY;
        this.f3775t = tabBarProvider;
        this.u = z;
        this.v = searchStickerViewModel;
        this.w = requiredDependency.LIZIZ;
    }
}
