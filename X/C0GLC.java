package X;

import android.content.Context;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLC {
    public static C0GL0 LIZ(Context context, ShortVideoContext shortVideoContext, Effect effect, String str, boolean z, LoraUgcPrompt loraUgcPrompt, String str2, List list, String str3, AIGCMobData aIGCMobData, AiPortraitModelListResponse aiPortraitModelListResponse, boolean z2, String str4, int i) {
        boolean z3 = z2;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        AIGCMobData aIGCMobData2 = aIGCMobData;
        List list2 = list;
        String str5 = str2;
        LoraUgcPrompt loraUgcPrompt2 = loraUgcPrompt;
        boolean z4 = z;
        Effect effect2 = effect;
        String str6 = str3;
        String str7 = str;
        ShortVideoContext shortVideoContext2 = shortVideoContext;
        String str8 = null;
        if ((i & 2) != 0) {
            shortVideoContext2 = null;
        }
        if ((i & 4) != 0) {
            effect2 = null;
        }
        if ((i & 8) != 0) {
            str7 = null;
        }
        if ((i & 16) != 0) {
            z4 = false;
        }
        if ((i & 32) != 0) {
            loraUgcPrompt2 = null;
        }
        if ((i & 64) != 0) {
            str5 = null;
        }
        if ((i & 256) != 0) {
            list2 = null;
        }
        if ((i & 1024) != 0) {
            str6 = null;
        }
        if ((i & 2048) != 0) {
            aIGCMobData2 = null;
        }
        if ((i & 4096) != 0) {
            aiPortraitModelListResponse2 = null;
        }
        if ((i & 8192) != 0) {
            z3 = false;
        }
        if ((i & 16384) == 0) {
            str8 = str4;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if (str7 == null) {
            str7 = "";
        }
        return C0GL2.LIZ(context, shortVideoContext2, null, effect2, str7, null, null, null, null, null, z4, loraUgcPrompt2, str5, null, null, null, null, list2, null, null, str6, null, aIGCMobData2, null, null, null, null, null, null, null, aiPortraitModelListResponse2, null, null, z3, str8, 2141570020, 3);
    }
}
