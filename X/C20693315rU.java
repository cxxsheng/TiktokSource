package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.tc21.BaseShareDialog;
import com.ss.android.ugc.aweme.tc21.picture.SharePictureDialog;
import com.ss.android.ugc.aweme.tc21.video.ShareVideoDialog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15rU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20693315rU {
    public static void LIZ(InterfaceC20693515rW interfaceC20693515rW, String str, Context context) {
        if (interfaceC20693515rW != null) {
            interfaceC20693515rW.onSuccess();
        }
        ShareAppJumpUtils.LIZ(ShareManager.inst().getShareItem(str), context, TokenCert.Companion.with("ug_appjump_share_jsb"), true);
    }

    public static void LIZIZ(Context context, InterfaceC20693515rW interfaceC20693515rW, JSONObject jSONObject) throws NumberFormatException {
        String strOptString;
        HashMap<String, String> map;
        String strOptString2 = jSONObject.optString(MiPushMessage.KEY_TITLE, "");
        String strOptString3 = jSONObject.optString("subtitle", "");
        String strOptString4 = jSONObject.optString("shareDesc", "");
        String strOptString5 = jSONObject.optString("sharePlatform", "");
        String strOptString6 = jSONObject.optString("shareScene", "");
        String strOptString7 = jSONObject.optString("shareType", "0");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        int i = Integer.parseInt(strOptString7);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("picInfo");
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("raw_data", "");
        } else {
            strOptString = null;
        }
        String strOptString8 = jSONObject.optString("activityInfo", "");
        String strOptString9 = jSONObject.optString("carrierDepInfo", "");
        String strOptString10 = jSONObject.optString("secActivityInfo", "");
        Map map2 = (Map) GsonProtectorUtils.fromJson(new Gson(), strOptString8, (Type) HashMap.class);
        HashMap<String, String> map3 = new HashMap<>();
        if (map2 != null) {
            map = (HashMap) map2;
        } else {
            map = map3;
        }
        String strOptString11 = jSONObject.optString("query", "");
        if (i != 3 && i != 4) {
            if (i != 5 && i != 6) {
                CrashlyticsWrapper.log(4, "ShareActivity", "not find match share type, just jump to other apps");
                Intrinsics.checkNotNull(strOptString5);
                LIZ(interfaceC20693515rW, strOptString5, context);
                return;
            }
            ShareVideoDialog shareVideoDialog = new ShareVideoDialog(context, interfaceC20693515rW);
            C20693615rX.a = shareVideoDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(shareVideoDialog);
            BaseShareDialog baseShareDialog = C20693615rX.a;
            if (baseShareDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDialog");
                baseShareDialog = null;
            }
            Intrinsics.checkNotNull(strOptString2);
            Intrinsics.checkNotNull(strOptString3);
            Intrinsics.checkNotNull(strOptString5);
            Intrinsics.checkNotNull(strOptString6);
            Intrinsics.checkNotNull(strOptString8);
            Intrinsics.checkNotNull(strOptString9);
            Intrinsics.checkNotNull(strOptString10);
            Intrinsics.checkNotNull(strOptString11);
            ((ShareVideoDialog) baseShareDialog).setData(strOptString2, strOptString3, strOptString5, i, strOptString6, strOptString8, strOptString9, strOptString10, strOptString11, map);
            return;
        }
        if (StringUtilsKt.isNonNullOrEmpty(strOptString)) {
            SharePictureDialog sharePictureDialog = new SharePictureDialog(context, interfaceC20693515rW);
            C20693615rX.a = sharePictureDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(sharePictureDialog);
            BaseShareDialog baseShareDialog2 = C20693615rX.a;
            if (baseShareDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDialog");
                baseShareDialog2 = null;
            }
            Intrinsics.checkNotNull(strOptString2);
            Intrinsics.checkNotNull(strOptString3);
            Intrinsics.checkNotNull(strOptString4);
            Intrinsics.checkNotNull(strOptString5);
            Intrinsics.checkNotNull(strOptString6);
            Intrinsics.checkNotNull(strOptString8);
            Intrinsics.checkNotNull(strOptString);
            ((SharePictureDialog) baseShareDialog2).setData(i, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, strOptString8, strOptString, map);
            return;
        }
        CrashlyticsWrapper.log(4, "ShareActivity", "picture share, but picinfo parse fail");
        Intrinsics.checkNotNull(strOptString5);
        LIZ(interfaceC20693515rW, strOptString5, context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final android.content.Context r10, final X.InterfaceC20693515rW r11, final org.json.JSONObject r12) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20693315rU.LIZJ(android.content.Context, X.15rW, org.json.JSONObject):void");
    }
}
