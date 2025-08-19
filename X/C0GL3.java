package X;

import android.content.Context;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GL3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GL3 {
    public static C0GL0 LIZ(Context context, ShortVideoContext shortVideoContext, boolean z, boolean z2, LoraUgcPrompt loraUgcPrompt, String str, Effect effect, String str2, String str3, String str4, String str5, String str6, List list, AiPortraitModelListResponse aiPortraitModelListResponse, List list2, AIGCMobData aIGCMobData, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, int i) {
        String creationId;
        AIGCMobData aIGCMobData2 = aIGCMobData;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        List list3 = list;
        String str7 = str6;
        String str8 = str5;
        String str9 = str4;
        String str10 = str3;
        String str11 = str2;
        Effect effect2 = effect;
        List list4 = list2;
        String str12 = str;
        LoraUgcPrompt loraUgcPrompt2 = loraUgcPrompt;
        boolean z3 = z2;
        boolean z4 = z;
        ShortVideoContext shortVideoContext2 = shortVideoContext;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData2 = null;
        if ((i & 2) != 0) {
            shortVideoContext2 = null;
        }
        if ((i & 4) != 0) {
            z4 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        if ((i & 16) != 0) {
            creationId = UUID.randomUUID().toString();
        } else {
            creationId = null;
        }
        if ((i & 32) != 0) {
            loraUgcPrompt2 = null;
        }
        if ((i & 64) != 0) {
            str12 = null;
        }
        if ((i & 128) != 0) {
            effect2 = null;
        }
        if ((i & 256) != 0) {
            str11 = null;
        }
        if ((i & 512) != 0) {
            str10 = null;
        }
        if ((i & 1024) != 0) {
            str9 = null;
        }
        if ((i & 2048) != 0) {
            str8 = null;
        }
        if ((i & 4096) != 0) {
            str7 = null;
        }
        if ((i & 8192) != 0) {
            list3 = null;
        }
        if ((i & 16384) != 0) {
            aiPortraitModelListResponse2 = null;
        }
        if ((32768 & i) != 0) {
            list4 = null;
        }
        if ((65536 & i) != 0) {
            aIGCMobData2 = null;
        }
        if ((i & 262144) == 0) {
            aIGCUgcFusionToolsData2 = aIGCUgcFusionToolsData;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (str12 == null) {
            str12 = "";
        }
        return C0GL2.LIZ(context, shortVideoContext2, null, effect2, str12, null, null, null, null, null, z4, loraUgcPrompt2, str11, null, null, null, null, list3, null, str7, str8, str8, aIGCMobData2, str10, list4, null, null, null, creationId, null, aiPortraitModelListResponse2, null, aIGCUgcFusionToolsData2, z3, str9, 1552278500, 0);
    }
}
