package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.xiaoyi.DonationFrequencyLimitControllerImpl;
import com.ss.android.ugc.aweme.xiaoyi.experiment.DonationFrequencyController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13EX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13EX {
    public static final /* synthetic */ C13EX LIZ = new C13EX();
    public static final C13EZ LIZIZ = new C13EY() { // from class: X.13EZ
        @Override // X.C13EY
        public final void LIZ() {
        }

        @Override // X.C13EY
        public final boolean LIZIZ() {
            return true;
        }

        @Override // X.C13EY
        public final void LIZJ(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
        }

        @Override // X.C13EY
        public final void LIZLLL() {
        }

        @Override // X.C13EY
        public final void onCancelSuccess() {
        }
    };

    public static C13EY LIZ() {
        if (((Boolean) DonationFrequencyController.LIZJ.getValue()).booleanValue()) {
            return DonationFrequencyLimitControllerImpl.LIZIZ;
        }
        return LIZIZ;
    }
}
