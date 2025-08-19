package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0kdL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331080kdL implements InterfaceC1331040kdH {
    public final /* synthetic */ Function1<String, String> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1331080kdL(Function1<? super String, String> function1) {
        this.LIZ = function1;
    }

    @Override // X.InterfaceC1331040kdH
    public final Object LIZ(C1331140kdR c1331140kdR, Continuation<? super Boolean> continuation) {
        CommerceChallengeUtils.Companion companion = CommerceChallengeUtils.LIZ;
        Challenge challenge = c1331140kdR.LIZJ.LIZIZ;
        companion.getClass();
        if (!CommerceChallengeUtils.Companion.LJII(challenge)) {
            return Boxing.boxBoolean(false);
        }
        C1331100kdN c1331100kdN = c1331140kdR.LIZJ;
        Activity activity = c1331100kdN.LIZ;
        String dynamicCameraSchema = c1331100kdN.LIZIZ.getDynamicCameraSchema();
        Function1<String, String> function1 = this.LIZ;
        if (function1 != null) {
            dynamicCameraSchema = function1.invoke(dynamicCameraSchema);
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJI(activity, dynamicCameraSchema);
        return Boxing.boxBoolean(true);
    }
}
