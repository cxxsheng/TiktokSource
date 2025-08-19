package X;

import bolts.Task;
import com.bytedance.user.engagement.service.model.DonationTiming;
import com.ss.android.ugc.aweme.experiment.XiaoyiDonationExperiment;
import com.ss.android.ugc.aweme.xiaoyi.DonationInfoStore;
import com.ss.android.ugc.aweme.xiaoyi.DonationServiceImpl;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0I1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463930I1c implements InterfaceC463880I0x {
    public static boolean LIZ;

    @Override // X.InterfaceC463880I0x
    public final DonationTiming LIZ() {
        return DonationTiming.MAIN_BACKGROUND;
    }

    public static void LIZIZ() {
        if (!XiaoyiDonationExperiment.LIZ() || !LIZ) {
            return;
        }
        Task.callInBackground(new Callable() { // from class: X.13Ix
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (DonationInfoStore.LJ() < 19) {
                    DonationServiceImpl.LIZ.removeAll();
                }
                return Unit.INSTANCE;
            }
        });
    }
}
