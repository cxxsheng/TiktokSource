package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.challenge.ui.utils.CommerceChallengeUtils;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kdT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331160kdT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, Challenge challenge, String str) {
        String id;
        String id2;
        boolean z;
        Pair[] pairArr = new Pair[4];
        boolean z2 = false;
        pairArr[0] = TuplesKt.to("challenge_id", challenge.getCid());
        pairArr[1] = TuplesKt.to("enter_from", str);
        CommerceChallengeTask commerceChallengeTask = challenge.getCommerceChallengeTask();
        List<Integer> optionalMaterials = null;
        if (commerceChallengeTask != null) {
            id = commerceChallengeTask.getId();
        } else {
            id = null;
        }
        pairArr[2] = TuplesKt.to("task_id", id);
        Object[] objArr = new Object[1];
        Object[] objArr2 = new Object[3];
        objArr2[0] = "commerce";
        objArr2[1] = "task_id";
        CommerceChallengeTask commerceChallengeTask2 = challenge.getCommerceChallengeTask();
        if (commerceChallengeTask2 != null) {
            id2 = commerceChallengeTask2.getId();
        } else {
            id2 = null;
        }
        objArr2[2] = id2;
        objArr[0] = CommonUtilsKt.LJIILLIIL(objArr2);
        pairArr[3] = TuplesKt.to("payload", CommonUtilsKt.LJIILLIIL(objArr).toString());
        JSONObject sourceParamsObj = CommonUtilsKt.LJIIZILJ(pairArr);
        CommerceChallengeUtils.LIZ.getClass();
        Intrinsics.checkNotNullParameter(sourceParamsObj, "sourceParamsObj");
        CommerceChallengeTask commerceChallengeTask3 = challenge.getCommerceChallengeTask();
        if (commerceChallengeTask3 != null) {
            optionalMaterials = commerceChallengeTask3.getOptionalMaterials();
        }
        sourceParamsObj.put("live_sticker_id", challenge.getStickerId());
        if (optionalMaterials != null) {
            int size = optionalMaterials.size();
            for (int i = 0; i < size; i++) {
                if (optionalMaterials.get(i).intValue() == 2) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        sourceParamsObj.put("optional_challenge", z);
        if (optionalMaterials != null) {
            int size2 = optionalMaterials.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                if (optionalMaterials.get(i2).intValue() == 4) {
                    z2 = true;
                    break;
                }
                i2++;
            }
        }
        sourceParamsObj.put("optional_sticker", z2);
        C1440650nU4 c1440650nU4 = new C1440650nU4("aweme://videoRecord/live");
        c1440650nU4.LIZLLL("source_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(sourceParamsObj));
        CommerceChallengeUtils.Companion companion = CommerceChallengeUtils.LIZ;
        String strLJ = c1440650nU4.LJ();
        companion.getClass();
        C21400218iD.LJFF().startAdsAppActivity(context, strLJ);
    }
}
