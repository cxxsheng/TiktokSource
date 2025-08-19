package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.homepage.tab.monitor.HomeMonitorExp;
import com.ss.android.ugc.aweme.homepage.tab.monitor.HomeMonitorManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790430Uso {
    public static final /* synthetic */ C790430Uso LIZ = new C790430Uso();

    public static InterfaceC790530Usy LIZ(InterfaceC790410Usm idCreator) {
        Intrinsics.checkNotNullParameter(idCreator, "idCreator");
        if (((C0UW9) HomeMonitorExp.LIZIZ.getValue()).LIZLLL()) {
            return new HomeMonitorManager(idCreator);
        }
        return new InterfaceC790530Usy() { // from class: X.0Usr
            @Override // X.InterfaceC790530Usy
            public final void LIZ(int i, String businessId) {
                Intrinsics.checkNotNullParameter(businessId, "businessId");
            }

            @Override // X.InterfaceC790530Usy
            public final void init(Fragment containerFragment) {
                Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
            }

            @Override // X.InterfaceC790530Usy
            public final void onDestroy() {
            }
        };
    }
}
