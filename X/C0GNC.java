package X;

import android.content.Context;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GNC {
    public static C0GL0 LIZ(Context context, ShortVideoContext shortVideoContext, Effect effect, String str, AiPortraitModelListResponse aiPortraitModelListResponse, String str2, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, String str3, int i) {
        String creationId;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData2 = aIGCUgcFusionToolsData;
        String str4 = str2;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        String str5 = str;
        Effect effect2 = effect;
        ShortVideoContext shortVideoContext2 = shortVideoContext;
        String str6 = null;
        if ((i & 2) != 0) {
            shortVideoContext2 = null;
        }
        if ((i & 4) != 0) {
            effect2 = null;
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
        if ((i & 1024) != 0) {
            str4 = null;
        }
        if ((i & 4096) != 0) {
            aIGCUgcFusionToolsData2 = null;
        }
        if ((i & 8192) == 0) {
            str6 = str3;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return C0GL2.LIZ(context, shortVideoContext2, null, effect2, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, str6, null, new AIGCMobData(null, null, null, null, null), str5, null, null, null, null, creationId, null, aiPortraitModelListResponse2, null, aIGCUgcFusionToolsData2, false, str4, 1586491380, 0);
    }
}
