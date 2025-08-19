package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.mate.operate.MateOperator;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.OperateMateResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10j9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19367610j9 extends AbstractC19368010jD {
    public final C19367410j7 LIZ = new InterfaceC19368310jG() { // from class: X.10j7
        @Override // X.InterfaceC19368310jG
        public final void LIZ(Activity activity, C19345910fe config, C19366110iu state) {
            User user;
            String uid;
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(state, "state");
            C19360110hw c19360110hw = state.LIZ;
            if (c19360110hw != null && (user = c19360110hw.LIZ) != null && (uid = user.getUid()) != null) {
                C1DCZ.LIZIZ.LIZJ().LIZ();
                MateOperator mateOperator = MateOperator.LIZ;
                C19311510a6 c19311510a6 = new C19311510a6(uid);
                c19311510a6.LIZIZ = state.LIZ.LIZ;
                AddMateExtraParams addMateExtraParams = config.LIZ;
                if (addMateExtraParams == null) {
                    addMateExtraParams = new AddMateExtraParams();
                }
                C19367610j9 c19367610j9 = this.LIZ;
                mateOperator.LIZ(activity, addMateExtraParams, c19311510a6, c19367610j9.LIZIZ, c19367610j9.LIZJ);
            }
        }
    };
    public final C19368110jE LIZIZ = new InterfaceC19312310aE() { // from class: X.10jE
        @Override // X.InterfaceC19312310aE
        public final void onDialogDismiss() {
        }

        @Override // X.InterfaceC19312310aE
        public final void onDialogShow() {
        }
    };
    public final C19316310as LIZJ = new InterfaceC19311910aA<AddMateResponse>() { // from class: X.10as
        @Override // X.InterfaceC19311910aA
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC19311910aA
        public final void onRequestFailed(Throwable th) {
        }

        @Override // X.InterfaceC19311910aA
        public final /* bridge */ /* synthetic */ void LIZ(OperateMateResponse operateMateResponse) {
        }
    };

    @Override // X.InterfaceC19368210jF
    public final InterfaceC19368310jG LIZ() {
        return this.LIZ;
    }
}
