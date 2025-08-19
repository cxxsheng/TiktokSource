package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.commerce_challenge_api.service.ICommerceChallengeService;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.topic.util.ServiceDelegateUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* renamed from: X.0kdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331150kdS implements InterfaceC1331040kdH {
    public final /* synthetic */ String LIZ;

    public C1331150kdS(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC1331040kdH
    public final Object LIZ(C1331140kdR c1331140kdR, Continuation<? super Boolean> continuation) {
        ArrayList arrayList;
        List listFilterNotNull;
        List<Aweme> duetAwemes = c1331140kdR.LIZJ.LIZIZ.getDuetAwemes();
        String id = null;
        if (duetAwemes != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(duetAwemes)) != null) {
            arrayList = new ArrayList();
            for (Object obj : listFilterNotNull) {
                if (C20722815wF.LIZIZ.LIZJ(new C20690415r1((Aweme) obj, "商业化挑战"))) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            C1331100kdN c1331100kdN = c1331140kdR.LIZJ;
            Activity activity = c1331100kdN.LIZ;
            Challenge challenge = c1331100kdN.LIZIZ;
            String str = this.LIZ;
            ICommerceChallengeService iCommerceChallengeServiceLIZ = ServiceDelegateUtils.LIZ();
            Boolean bool = Boolean.TRUE;
            String cid = challenge.getCid();
            CommerceChallengeTask commerceChallengeTask = challenge.getCommerceChallengeTask();
            if (commerceChallengeTask != null) {
                id = commerceChallengeTask.getId();
            }
            iCommerceChallengeServiceLIZ.LJII(bool, arrayList, "challenge", str, cid, id, challenge.getStickerId(), challenge, null);
            ServiceDelegateUtils.LIZ().LIZ(activity);
            return Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(false);
    }
}
