package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendLabelInfoUtils;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0hsg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225270hsg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context, Aweme aweme, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme == null) {
            return;
        }
        Uri.Builder builderBuildUpon = Uri.parse("snssdk568863://update_ug_info").buildUpon();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("ug_source_type", "recommend_panel_jingxuan_label");
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        jsonObject.addProperty("gid", aid);
        jsonObject.addProperty("aweme_uid", AccountService.LIZLLL().userService().getCurUserId());
        if (AccountService.LIZLLL().userService().isLogin()) {
            str2 = "12";
        } else {
            str2 = "14";
        }
        jsonObject.addProperty("aweme_ut", str2);
        jsonObject.addProperty("timestamp", Long.valueOf(System.currentTimeMillis()));
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = builderBuildUpon.appendQueryParameter("ug_recommed_info", string).build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        if (ThirdApkUtils.isAppInstall(context, "com.ss.android.yumme.video")) {
            C1280340jJV.LIZ("bpea-recommend_label_jump_jingxuan", string2, "50674243a");
        } else {
            C1280340jJV.LIZIZ("bpea-recommend_label_jump_jingxuan", string2, "50674243a");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
        if (FamiliarRecommendLabelInfoUtils.LJI(aweme, true)) {
            eventMapBuilderNewBuilder.appendParam("recommend_from_appid", "568863");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_list_from_select_label_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendJxLabelUtil", "com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendJxLabelUtil", "mobRecommendListFromSelectLabelCliCk", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    public static Drawable LIZ(Context context, int i, int i2, int i3) {
        int intrinsicWidth;
        int intrinsicHeight;
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f081dc6);
        if (drawableLJIIJJI != null) {
            drawableLJIIJJI.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
            Integer numValueOf = Integer.valueOf(i);
            Integer numValueOf2 = Integer.valueOf(i2);
            if (numValueOf != null) {
                intrinsicWidth = numValueOf.intValue();
            } else {
                intrinsicWidth = drawableLJIIJJI.getIntrinsicWidth();
            }
            if (numValueOf2 != null) {
                intrinsicHeight = numValueOf2.intValue();
            } else {
                intrinsicHeight = drawableLJIIJJI.getIntrinsicHeight();
            }
            int i4 = C08XI.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 == 3) {
                        drawableLJIIJJI.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(intrinsicWidth * 1.3f), MathKt__MathJVMKt.roundToInt(intrinsicHeight * 1.3f));
                        return drawableLJIIJJI;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                drawableLJIIJJI.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(intrinsicWidth * 1.15f), MathKt__MathJVMKt.roundToInt(intrinsicHeight * 1.15f));
                return drawableLJIIJJI;
            }
            drawableLJIIJJI.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            return drawableLJIIJJI;
        }
        return null;
    }
}
