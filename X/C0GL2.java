package X;

import android.content.Context;
import com.ss.android.ugc.aweme.aigc.model.AICreationLoraCustomBusinessReEnterOriginalParams;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GL2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GL2 {
    public static C0GL0 LIZ(Context context, ShortVideoContext shortVideoContext, String str, Effect effect, String str2, List list, String str3, String str4, List list2, Boolean bool, boolean z, LoraUgcPrompt loraUgcPrompt, String str5, String str6, Boolean bool2, Boolean bool3, String str7, List list3, AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams, String str8, String str9, String str10, AIGCMobData aIGCMobData, String str11, List list4, Map map, String str12, String str13, String str14, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse, AICreationRetryContext aICreationRetryContext, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, boolean z2, String str15, int i, int i2) {
        String json;
        boolean z3 = z2;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData2 = aIGCUgcFusionToolsData;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        AiProfileModelResponse aiProfileModelResponse2 = aiProfileModelResponse;
        String creationId = str14;
        String str16 = str13;
        Map map2 = map;
        Effect effect2 = effect;
        String str17 = str3;
        List list5 = list4;
        List keyword = list;
        String str18 = str11;
        String str19 = str9;
        String str20 = str15;
        String str21 = str8;
        AICreationLoraCustomBusinessReEnterOriginalParams aICreationLoraCustomBusinessReEnterOriginalParams2 = aICreationLoraCustomBusinessReEnterOriginalParams;
        Boolean bool4 = bool3;
        Boolean bool5 = bool2;
        String str22 = str;
        String str23 = str10;
        String str24 = str6;
        LoraUgcPrompt loraUgcPrompt2 = loraUgcPrompt;
        List list6 = list2;
        List list7 = list3;
        String str25 = str4;
        AICreationRetryContext aICreationRetryContext2 = aICreationRetryContext;
        String str26 = str7;
        ShortVideoContext shortVideoContext2 = shortVideoContext;
        AIGCMobData aIGCMobData2 = aIGCMobData;
        String stickerId = str2;
        String str27 = str5;
        String str28 = str12;
        Boolean bool6 = bool;
        if ((i & 2) != 0) {
            shortVideoContext2 = null;
        }
        if ((i & 4) != 0) {
            str22 = null;
        }
        if ((i & 8) != 0) {
            effect2 = null;
        }
        if ((i & 16) != 0) {
            stickerId = "";
        }
        if ((i & 32) != 0) {
            keyword = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 64) != 0) {
            str17 = null;
        }
        if ((i & 128) != 0) {
            str25 = null;
        }
        if ((i & 256) != 0) {
            list6 = null;
        }
        if ((i & 512) != 0) {
            bool6 = null;
        }
        if ((i & 1024) != 0) {
            z = false;
        }
        if ((i & 2048) != 0) {
            loraUgcPrompt2 = null;
        }
        if ((i & 4096) != 0) {
            str27 = null;
        }
        if ((i & 8192) != 0) {
            str24 = null;
        }
        if ((i & 16384) != 0) {
            bool5 = null;
        }
        if ((32768 & i) != 0) {
            bool4 = null;
        }
        if ((65536 & i) != 0) {
            str26 = null;
        }
        if ((131072 & i) != 0) {
            list7 = null;
        }
        if ((262144 & i) != 0) {
            aICreationLoraCustomBusinessReEnterOriginalParams2 = null;
        }
        if ((524288 & i) != 0) {
            str21 = null;
        }
        if ((1048576 & i) != 0) {
            str19 = null;
        }
        if ((2097152 & i) != 0) {
            str23 = null;
        }
        if ((4194304 & i) != 0) {
            aIGCMobData2 = null;
        }
        if ((16777216 & i) != 0) {
            str18 = null;
        }
        if ((33554432 & i) != 0) {
            list5 = null;
        }
        if ((67108864 & i) != 0) {
            map2 = null;
        }
        if ((134217728 & i) != 0) {
            str28 = null;
        }
        if ((268435456 & i) != 0) {
            str16 = null;
        }
        if ((536870912 & i) != 0) {
            creationId = UUID.randomUUID().toString();
        }
        if ((1073741824 & i) != 0) {
            aiProfileModelResponse2 = null;
        }
        if ((i & Integer.MIN_VALUE) != 0) {
            aiPortraitModelListResponse2 = null;
        }
        if ((i2 & 1) != 0) {
            aICreationRetryContext2 = null;
        }
        if ((i2 & 2) != 0) {
            aIGCUgcFusionToolsData2 = null;
        }
        if ((i2 & 4) != 0) {
            z3 = false;
        }
        if ((i2 & 8) != 0) {
            str20 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        AIGCUGCLORAData aIGCUGCLORAData = new AIGCUGCLORAData(bool6, Boolean.valueOf(z), loraUgcPrompt2, null, null, null, null, null, null, str26, str27, null, str24, null, -1, null, null, bool5, null, bool4, null, null, list7, aICreationLoraCustomBusinessReEnterOriginalParams2, null, null, null, null);
        if (effect2 != null) {
            json = GsonUtil.toJson(effect2);
        } else {
            json = null;
        }
        return new C0GL0(context, shortVideoContext2, new AICreationModel(true, effect2, stickerId, keyword, json, str23, str28, str16, str21, null, aIGCMobData2, str17, null, str25, map2, null, null, aIGCUGCLORAData, str19, aiProfileModelResponse2, aiPortraitModelListResponse2, null, null, null, null, list6, null, null, null, list5, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), str18, null, aICreationRetryContext2, null, null, aIGCUgcFusionToolsData2), creationId, str22, z3, str20);
    }
}
