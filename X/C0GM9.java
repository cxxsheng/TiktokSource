package X;

import android.content.Context;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.aigc.model.AICreationLoraCustomBusinessReEnterOriginalParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GM9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GM9 {
    public static C0GL0 LIZ(C0GM9 c0gm9, Context context, ShortVideoContext shortVideoContext, String str, Effect effect, String str2, String str3, String str4, String str5, List list, String str6, boolean z, String str7, String str8, String str9, AIGCMobData aIGCMobData, AICreationRetryContext aICreationRetryContext, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, Boolean bool, AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams, Boolean bool2, LoraUgcPrompt loraUgcPrompt, String str10, List list2, Boolean bool3, AiPortraitModelListResponse aiPortraitModelListResponse, int i) {
        Boolean bool4 = bool3;
        List list3 = list2;
        String str11 = str10;
        LoraUgcPrompt loraUgcPrompt2 = loraUgcPrompt;
        Boolean bool5 = bool2;
        AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams2 = aICreationLoraCustomBusinessReEnterOriginalParams;
        Boolean bool6 = bool;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData2 = aIGCUgcFusionToolsData;
        AICreationRetryContext aICreationRetryContext2 = aICreationRetryContext;
        AIGCMobData aIGCMobData2 = aIGCMobData;
        String str12 = str9;
        String str13 = str8;
        String str14 = str7;
        boolean z2 = z;
        String str15 = str6;
        List list4 = list;
        String str16 = str5;
        String str17 = str4;
        String str18 = str3;
        String stickerId = str2;
        Effect effect2 = effect;
        String creationId = str;
        ShortVideoContext shortVideoContext2 = shortVideoContext;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = null;
        if ((i & 2) != 0) {
            shortVideoContext2 = null;
        }
        if ((i & 4) != 0) {
            creationId = UUID.randomUUID().toString();
        }
        if ((i & 8) != 0) {
            effect2 = null;
        }
        String str19 = "";
        if ((i & 16) != 0) {
            stickerId = "";
        }
        if ((i & 32) != 0) {
            str18 = null;
        }
        if ((i & 64) != 0) {
            str17 = null;
        }
        if ((i & 128) != 0) {
            str16 = null;
        }
        if ((i & 256) != 0) {
            list4 = null;
        }
        if ((i & 512) != 0) {
            str15 = null;
        }
        if ((i & 1024) != 0) {
            z2 = false;
        }
        if ((i & 2048) != 0) {
            str14 = null;
        }
        if ((i & 4096) != 0) {
            str13 = null;
        }
        if ((i & 8192) != 0) {
            str12 = null;
        }
        if ((i & 16384) != 0) {
            aIGCMobData2 = null;
        }
        if ((32768 & i) != 0) {
            aICreationRetryContext2 = null;
        }
        if ((65536 & i) != 0) {
            aIGCUgcFusionToolsData2 = null;
        }
        if ((262144 & i) != 0) {
            bool6 = null;
        }
        if ((524288 & i) != 0) {
            aICreationLoraCustomBusinessReEnterOriginalParams2 = null;
        }
        if ((1048576 & i) != 0) {
            bool5 = null;
        }
        if ((2097152 & i) != 0) {
            loraUgcPrompt2 = null;
        }
        if ((4194304 & i) != 0) {
            str11 = null;
        }
        if ((8388608 & i) != 0) {
            list3 = null;
        }
        if ((16777216 & i) != 0) {
            bool4 = null;
        }
        if ((i & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) == 0) {
            aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        }
        c0gm9.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        if (stickerId.length() != 0 || (effect2 != null && (stickerId = effect2.getEffectId()) != null)) {
            str19 = stickerId;
        }
        return C0GL2.LIZ(context, shortVideoContext2, null, effect2, str19, null, str18, str17, list4, bool5, z2, loraUgcPrompt2, str14, null, bool6, bool4, str11, list3, aICreationLoraCustomBusinessReEnterOriginalParams2, null, str13, null, aIGCMobData2, str15, null, null, str16, null, creationId, null, aiPortraitModelListResponse2, aICreationRetryContext2, aIGCUgcFusionToolsData2, false, str12, 1453334564, 4);
    }
}
