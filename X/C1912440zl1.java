package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.settings.DefaultDitoSettingsProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1912440zl1 {
    public <T> T LIZ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (Intrinsics.areEqual(clazz, InterfaceC2262508my.class)) {
            t2 = (T) new InterfaceC2262508my() { // from class: X.0zl2
                @Override // X.InterfaceC2262508my
                public final boolean LIZ(DitoFragment ditoFragment) {
                    Intrinsics.checkNotNullParameter(ditoFragment, "ditoFragment");
                    return Dito.LIZJ().getUseDitoRecyclerViewV2();
                }

                @Override // X.InterfaceC2262508my
                public final boolean LIZIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
                        return true;
                    }
                    return false;
                }
            };
        } else if (Intrinsics.areEqual(clazz, AbstractC1913480zmh.class)) {
            t2 = (T) new AbstractC1913480zmh() { // from class: X.0zl5
            };
        } else if (Intrinsics.areEqual(clazz, InterfaceC1916680zrr.class)) {
            t2 = (T) new C1912500zl7() { // from class: X.0zl6
            };
        } else if (Intrinsics.areEqual(clazz, InterfaceC1910360zhf.class)) {
            t2 = (T) Dito.LJII.getValue();
        } else if (Intrinsics.areEqual(clazz, InterfaceC1912460zl3.class)) {
            t2 = (T) DefaultDitoSettingsProvider.LIZ;
        } else if (Intrinsics.areEqual(clazz, InterfaceC1909750zgg.class)) {
            t2 = (T) C1909920zgx.LIZ;
        } else if (Intrinsics.areEqual(clazz, InterfaceC1911280zj9.class)) {
            t2 = (T) new InterfaceC1911280zj9() { // from class: X.0zl4
                @Override // X.InterfaceC1911280zj9
                public final boolean LIZ() {
                    return false;
                }
            };
        } else {
            if (Intrinsics.areEqual(clazz, InterfaceC1905930zaW.class)) {
                t2 = (T) new InterfaceC1905930zaW() { // from class: X.0zaV
                    @Override // X.InterfaceC1905930zaW
                    public final C1905320zZX LIZ(DitoViewModel viewModel) {
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1905320zZX(null, null, null);
                    }
                };
            }
            return null;
        }
        if (t2 != null) {
            return t2;
        }
        return null;
    }
}
