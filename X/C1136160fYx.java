package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136160fYx {
    public static C1133690fUy[] LIZ;
    public static String LIZIZ;
    public static C1134720fWd LIZJ;

    public static void LIZ(String str, String str2, boolean z) {
        C1133690fUy c1133690fUy;
        if (z) {
            if (str2 != null && StringExtKt.isNotNullOrEmpty(str2)) {
                C1133690fUy[] c1133690fUyArr = (C1133690fUy[]) GsonUtil.fromJson(str2, new TypeToken<C1133690fUy[]>() { // from class: X.0fYy
                }.getType());
                if (c1133690fUyArr == null || c1133690fUyArr.length < 3 || (str != null && Intrinsics.areEqual(str, LIZIZ))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("size is less then 3 cycle:");
                    sb.append(str);
                    sb.append(", lastCycle:");
                    sb.append(LIZIZ);
                    C1137170faa.LIZ(4, "BoxVideoTaskManager", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updatePendantList taskStart:");
                sb2.append(z);
                sb2.append(", cycle");
                sb2.append(str);
                sb2.append(", pendantListData");
                sb2.append(str2);
                sb2.append(' ');
                C1137170faa.LIZ(4, "BoxVideoTaskManager", StringBuilderCache.release(sb2));
                IncentivePendantPresenter.LIZ.getClass();
                LIZJ = IncentivePendantPresenter.LJIIJ();
                LIZ = c1133690fUyArr;
                LIZIZ = str;
                if (c1133690fUyArr != null && (c1133690fUy = c1133690fUyArr[0]) != null) {
                    C1134720fWd c1134720fWdLIZ = C1134370fW4.LIZ(c1133690fUy);
                    C1137170faa.LIZ(4, "BoxVideoTaskManager", "updatePendantList show pendant 0");
                    LuckyBirdServiceImpl.LIZ().LJIJ("box_video_task", c1134720fWdLIZ, AFLambdaS323S0000000_25.get$arr$(580));
                    return;
                }
                return;
            }
            return;
        }
        C1137170faa.LIZ(4, "BoxVideoTaskManager", "resume pendant ui from box video task jsb");
        C1134720fWd c1134720fWd = LIZJ;
        if (c1134720fWd != null) {
            LuckyBirdServiceImpl.LIZ().LJIIZILJ("box_video_task", c1134720fWd, null);
        }
    }
}
