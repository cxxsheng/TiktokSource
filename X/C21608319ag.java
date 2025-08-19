package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.digg.InteractionLikeAlienationOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DiggAlienationInfo;
import com.ss.android.ugc.aweme.feed.model.MainArchCommon;
import com.ss.ugc.aweme.DiggLottie;
import kotlin.jvm.JvmStatic;

/* renamed from: X.19ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21608319ag {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(int i, Aweme aweme) {
        boolean z;
        String gaiyaToken;
        String str;
        DiggAlienationInfo diggAlienationInfo;
        String str2;
        DiggAlienationInfo diggAlienationInfo2;
        if (!InteractionLikeAlienationOptExp.LIZ() || aweme == null) {
            return;
        }
        int i2 = 0;
        if (aweme.diggLottie == null && aweme.diggBtnType == null) {
            z = false;
        } else {
            z = true;
        }
        MainArchCommon mainArchCommon = aweme.mainArchCommon;
        Long activityStartTime = null;
        if (mainArchCommon != null && (diggAlienationInfo2 = mainArchCommon.diggAlienationInfo) != null) {
            gaiyaToken = diggAlienationInfo2.getGaiyaToken();
        } else {
            gaiyaToken = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C427220GiL.LIZ(z));
        sb.append('_');
        if (i == 100) {
            i2 = 1;
        }
        sb.append(i2);
        C1259590im2.LIZIZ("is_likeAlienation", StringBuilderCache.release(sb));
        String str3 = "";
        if (gaiyaToken == null) {
            str = "";
        } else {
            str = gaiyaToken;
        }
        C1259590im2.LIZIZ("gaiya_resource_id", str);
        String str4 = aweme.diggBtnType;
        DiggLottie diggLottie = aweme.diggLottie;
        if (diggLottie != null && (str2 = diggLottie.lottieId) != null) {
            str3 = str2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("digg_style_resource_");
        sb2.append(str4);
        sb2.append(str3);
        C1259590im2.LIZIZ("gecko_like_resource", StringBuilderCache.release(sb2));
        if (gaiyaToken != null) {
            JsonObject jsonObject = new JsonObject();
            MainArchCommon mainArchCommon2 = aweme.mainArchCommon;
            if (mainArchCommon2 != null && (diggAlienationInfo = mainArchCommon2.diggAlienationInfo) != null) {
                activityStartTime = diggAlienationInfo.getActivityStartTime();
            }
            jsonObject.addProperty("activityTime", activityStartTime);
            C1259590im2.LIZLLL(gaiyaToken, "SPEC_LIKE", i, jsonObject);
        }
    }
}
