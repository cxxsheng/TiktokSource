package X;

import Y.AObjectS183S0100000_48;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.MultiScreenHelperManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266051Dg0 extends AbsMultiScreenHelper {
    public InterfaceC788930UqO LJFF;
    public final AObjectS183S0100000_48 LJI;

    @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
    public final void LIZ() {
        LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
    public final void LJ() {
        if (this.LJFF == null) {
            LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
    public final void onDestroyView() {
        MutableLiveData<String> mutableLiveData;
        C20317114Va c20317114VaLJIIIZ = LJIIIZ();
        if (c20317114VaLJIIIZ != null && (mutableLiveData = c20317114VaLJIIIZ.c) != null) {
            mutableLiveData.removeObserver(this.LJI);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
    public final void onViewCreated() {
        C20317114Va c20317114VaLJIIIZ;
        MutableLiveData<String> mutableLiveData;
        FragmentActivity fragmentActivity = this.LIZ.LIZ;
        if (fragmentActivity != null && (c20317114VaLJIIIZ = LJIIIZ()) != null && (mutableLiveData = c20317114VaLJIIIZ.c) != null) {
            mutableLiveData.observe(fragmentActivity, this.LJI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Dg8] */
    public final void LJIIL() {
        InterfaceC788930UqO interfaceC788930UqO;
        C140Z c140zLIZIZ = C21600419Yp.LIZIZ(this.LIZ.LIZ);
        if (c140zLIZIZ != null) {
            C788130Up6.LIZ.getClass();
            interfaceC788930UqO = (InterfaceC788930UqO) C788130Up6.LJFF(InterfaceC788930UqO.class, c140zLIZIZ);
        } else {
            interfaceC788930UqO = 0;
        }
        this.LJFF = interfaceC788930UqO;
        if (interfaceC788930UqO != 0) {
            interfaceC788930UqO.t51(this.LIZ.LIZIZ.getViewLifecycleOwner(), new InterfaceC788940UqP() { // from class: X.1Dg8
                @Override // X.InterfaceC788940UqP
                public final void onClose() {
                }

                @Override // X.InterfaceC788940UqP
                public final void onOpen() {
                    C2265941Dfp.LIZJ("click_top_window");
                    C109X.LIZ("MultiScreenSkyLightHelper", "try close drawer because skyLight open");
                    this.LIZ.LJII(true);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2266051Dg0(MultiScreenHelperManager manager) {
        super(manager);
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LJI = new AObjectS183S0100000_48(this, 59);
    }
}
