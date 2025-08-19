package X;

import android.content.Context;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMT {
    public static C0GL0 LIZ(Context context, ShortVideoContext shortVideoContext, Effect effect, String str, String str2, String str3, AiPortraitModelListResponse aiPortraitModelListResponse, String str4, AICreationRetryContext aICreationRetryContext, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, int i) {
        String creationId;
        AICreationRetryContext aICreationRetryContext2 = aICreationRetryContext;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        String str5 = str3;
        String str6 = str2;
        String str7 = str4;
        String str8 = str;
        Effect effect2 = effect;
        ShortVideoContext shortVideoContext2 = shortVideoContext;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData2 = null;
        if ((i & 2) != 0) {
            shortVideoContext2 = null;
        }
        if ((i & 4) != 0) {
            effect2 = null;
        }
        if ((i & 16) != 0) {
            str8 = null;
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        if ((i & 64) != 0) {
            str5 = null;
        }
        if ((i & 128) != 0) {
            creationId = UUID.randomUUID().toString();
        } else {
            creationId = null;
        }
        if ((i & 256) != 0) {
            aiPortraitModelListResponse2 = null;
        }
        if ((i & 512) != 0) {
            str7 = null;
        }
        if ((i & 1024) != 0) {
            aICreationRetryContext2 = null;
        }
        if ((i & 2048) == 0) {
            aIGCUgcFusionToolsData2 = aIGCUgcFusionToolsData;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return C0GL2.LIZ(context, shortVideoContext2, null, effect2, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, str6, new AIGCMobData(null, null, null, str8, null), str5, null, null, null, null, creationId, null, aiPortraitModelListResponse2, aICreationRetryContext2, aIGCUgcFusionToolsData2, false, str7, 1587539956, 4);
    }
}
