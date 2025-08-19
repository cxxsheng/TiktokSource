package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cDZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007580cDZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(float f, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (MainPageExperimentServiceImpl.LJI().LJ() && !C994500bsT.LIZ()) {
            C788130Up6.LIZ.getClass();
            InterfaceC1007590cDa interfaceC1007590cDa = (InterfaceC1007590cDa) C788130Up6.LJFF(InterfaceC1007590cDa.class, lifecycleOwner);
            if (interfaceC1007590cDa != null) {
                interfaceC1007590cDa.Qq0(f);
                return;
            }
            return;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C788130Up6.LJFF(InterfaceC1676930tdA.class, lifecycleOwner);
        if (interfaceC1676930tdA == null) {
            return;
        }
        interfaceC1676930tdA.zP0(f, "NearbyCardTitleHelper_updateTabShadowAlpha");
    }
}
