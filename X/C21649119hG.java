package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19hG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21649119hG extends C21648619hB {
    public final FragmentActivity LJIIIIZZ;
    public final InterfaceC2265901Dfl LJIIIZ;
    public Fragment LJIIJ;
    public final String LJIIJJI;

    @Override // X.C21648619hB, X.AbstractC21648819hD
    public final FragmentActivity LIZIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final Fragment getFragment() {
        return this.LJIIJ;
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final String p0() {
        return this.LJIIJJI;
    }

    @Override // X.C21648619hB, X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public final void setFragment(Fragment fragment) {
        this.LJIIJ = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21649119hG(FragmentActivity activity, InterfaceC2265901Dfl containerFragment, Fragment fragment, String splitScreenType) {
        super(activity, containerFragment, fragment, splitScreenType);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
        this.LJIIIIZZ = activity;
        this.LJIIIZ = containerFragment;
        this.LJIIJ = fragment;
        this.LJIIJJI = splitScreenType;
    }
}
