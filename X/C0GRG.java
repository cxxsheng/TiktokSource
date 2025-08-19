package X;

import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GRG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GRG {
    public static C0GL0 LIZ(Context context, ShortVideoContext shortVideoContext, Effect effect, String str, List list, String str2, String str3, AIGCMobData aIGCMobData, String str4, AICreationRetryContext aICreationRetryContext, String str5, int i) {
        String str6 = str4;
        AIGCMobData aIGCMobData2 = aIGCMobData;
        String str7 = str3;
        String str8 = str2;
        AICreationRetryContext aICreationRetryContext2 = aICreationRetryContext;
        List keyword = list;
        String str9 = str;
        Effect effect2 = effect;
        ShortVideoContext shortVideoContext2 = shortVideoContext;
        String str10 = null;
        if ((i & 2) != 0) {
            shortVideoContext2 = null;
        }
        if ((i & 4) != 0) {
            effect2 = null;
        }
        if ((i & 8) != 0) {
            str9 = null;
        }
        if ((i & 16) != 0) {
            keyword = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 32) != 0) {
            str8 = null;
        }
        if ((i & 64) != 0) {
            str7 = null;
        }
        if ((i & 128) != 0) {
            aIGCMobData2 = null;
        }
        if ((i & 512) != 0) {
            str6 = null;
        }
        if ((i & 1024) != 0) {
            aICreationRetryContext2 = null;
        }
        if ((i & 2048) == 0) {
            str10 = str5;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (str9 == null) {
            str9 = "";
        }
        return C0GL2.LIZ(context, shortVideoContext2, null, effect2, str9, keyword, null, null, null, null, false, null, null, null, null, null, null, null, null, str8, null, str7, aIGCMobData2, null, null, null, str6, str10, null, null, null, aICreationRetryContext2, null, false, null, -476577852, 14);
    }
}
