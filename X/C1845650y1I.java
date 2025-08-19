package X;

import Y.ACallableS15S1000000_36;
import Y.AContinuationS661S0100000_9;
import bolts.Task;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y1I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845650y1I {
    public static final boolean LIZJ(C1754050vdY c1754050vdY, String str) {
        Intrinsics.checkNotNullParameter(c1754050vdY, "<this>");
        if (str == null) {
            return false;
        }
        Keva keva = c1754050vdY.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IM_ANIMATION_AFTER_CREATE_GROUP_");
        sb.append(str);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public static final void LJ(GetGroupNormalRecommendResponse resp, C1754050vdY c1754050vdY) {
        Intrinsics.checkNotNullParameter(c1754050vdY, "<this>");
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (resp.LJJLIIIJLJLI() != null) {
            NoticeSessionUtilsKt.LIZJ("storeNormalGroupRecommendResp", new ALambdaS561S0200000_36(resp, c1754050vdY, 152), true);
        }
    }

    public static final void LIZ(C1754050vdY c1754050vdY, Function1<? super GetGroupNormalRecommendResponse, Unit> callback) {
        Intrinsics.checkNotNullParameter(c1754050vdY, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String string = c1754050vdY.LIZ.getString("IM_NORMAL_GROUP_RECOMMEND_KEY", "");
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            ImTask.callInBackground("IMSPKt_getNormalGroupRecommendResp", new ACallableS15S1000000_36(string, 1)).continueWith(new AContinuationS661S0100000_9(callback, 6), Task.UI_THREAD_EXECUTOR);
        } else {
            callback.invoke(null);
        }
    }

    public static final void LIZIZ(Function1 mapScope, Function1 function1, C1754050vdY c1754050vdY) {
        Intrinsics.checkNotNullParameter(c1754050vdY, "<this>");
        Intrinsics.checkNotNullParameter(mapScope, "mapScope");
        LIZ(c1754050vdY, new ALambdaS259S0300000_36(function1, (Function1<? super GetGroupNormalRecommendResponse, Unit>) mapScope, (Function1<? super GetGroupNormalRecommendResponse.RecommendNormalGroupStruct, GetGroupNormalRecommendResponse.RecommendNormalGroupStruct>) c1754050vdY, (C1754050vdY) 19));
    }

    public static final void LIZLLL(C1754050vdY c1754050vdY, String str, boolean z) {
        Intrinsics.checkNotNullParameter(c1754050vdY, "<this>");
        if (str == null) {
            return;
        }
        Keva keva = c1754050vdY.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IM_ANIMATION_AFTER_CREATE_GROUP_");
        sb.append(str);
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }
}
