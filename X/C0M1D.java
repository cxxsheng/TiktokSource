package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0M1D, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M1D {
    @JvmStatic
    public static C1BQH LIZ(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1BQH) ViewModelProviders.of(activity, new ViewModelProvider.Factory() { // from class: X.0M1C
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                final C2209221BRt c2209221BRtLIZ = C2209211BRs.LIZ(activity);
                return new C1BQH(c2209221BRtLIZ) { // from class: X.1BTk
                    public final C1BQJ b;

                    @Override // X.AbstractC2209641BTj
                    public final C1BQJ Yk1() {
                        return this.b;
                    }

                    @Override // X.AbstractC2209641BTj
                    public final Fragment getCurFragment() {
                        return this.b.getCurFragment();
                    }

                    @Override // androidx.lifecycle.ViewModel
                    public final void onCleared() {
                        this.b.onCleared();
                    }

                    @Override // X.AbstractC2209641BTj
                    public final void onDestroyView() {
                        this.b.onDestroyView();
                    }

                    @Override // X.AbstractC2209641BTj, X.InterfaceC1020910cZ4
                    public final String sc() {
                        return this.b.sc();
                    }

                    @Override // X.AbstractC2209641BTj, X.InterfaceC1020910cZ4
                    public final Fragment F3(String str) {
                        return cQ0(str);
                    }

                    @Override // X.AbstractC2209641BTj
                    public final Fragment cQ0(String str) {
                        return this.b.cQ0(str);
                    }

                    @Override // X.AbstractC2209641BTj
                    public final void lR0(Bundle bundle) {
                        this.b.vh0(bundle);
                    }

                    @Override // X.AbstractC2209641BTj, X.InterfaceC1020910cZ4
                    public final void Wh(InterfaceC2209471BSs listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        this.b.Wh(listener);
                    }

                    @Override // X.AbstractC2209641BTj, X.InterfaceC1020910cZ4
                    public final void x7(InterfaceC2209471BSs listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        this.b.x7(listener);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c2209221BRtLIZ, "tetrisPage");
                        this.b = C1BXN.LIZIZ.V7(c2209221BRtLIZ);
                    }
                };
            }
        }).get(C1BQH.class);
    }
}
