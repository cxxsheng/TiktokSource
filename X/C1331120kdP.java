package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331120kdP implements InterfaceC1331040kdH {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ Function0<Unit> LIZIZ;

    public C1331120kdP(String str, Function0<Unit> function0) {
        this.LIZ = str;
        this.LIZIZ = function0;
    }

    @Override // X.InterfaceC1331040kdH
    public final Object LIZ(C1331140kdR c1331140kdR, Continuation<? super Boolean> continuation) {
        CommerceChallengeUtils.Companion companion = CommerceChallengeUtils.LIZ;
        Challenge challenge = c1331140kdR.LIZJ.LIZIZ;
        companion.getClass();
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        if (challenge.getCommerceChallengeTask() != null) {
            CommerceChallengeTask commerceChallengeTask = challenge.getCommerceChallengeTask();
            Intrinsics.checkNotNull(commerceChallengeTask);
            if (!TextUtils.isEmpty(commerceChallengeTask.getId())) {
                CommerceChallengeTask commerceChallengeTask2 = challenge.getCommerceChallengeTask();
                Intrinsics.checkNotNull(commerceChallengeTask2);
                Integer taskType = commerceChallengeTask2.getTaskType();
                if (taskType != null && taskType.intValue() == 6) {
                    C1331100kdN c1331100kdN = c1331140kdR.LIZJ;
                    C1331160kdT.LIZ(c1331100kdN.LIZ, c1331100kdN.LIZIZ, this.LIZ);
                    Function0<Unit> function0 = this.LIZIZ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    c1331140kdR.LIZLLL.LIZ = false;
                    return Boxing.boxBoolean(true);
                }
            }
        }
        return Boxing.boxBoolean(false);
    }
}
