package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YR6, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YR6 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme, String str, String str2, String str3) {
        String groupId;
        String str4;
        String strOptString;
        AwemeStatus status;
        JSONObject extraInfoJson;
        boolean zEquals = TextUtils.equals(str, AccountProxyService.userService().getCurUserId());
        if (str2 == null) {
            if (str3 == null) {
                if (zEquals) {
                    str2 = "personal_homepage";
                } else {
                    str2 = "others_homepage";
                }
            } else {
                str2 = str3;
            }
        }
        Boolean boolValueOf = null;
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        if (groupId == null && !Intrinsics.areEqual(str2, "homepage_hot") && !Intrinsics.areEqual(str2, "homepage_follow")) {
            str4 = "live";
            if (!Intrinsics.areEqual(str2, "live")) {
                str4 = "others";
            }
        } else {
            str4 = UGCMonitor.TYPE_VIDEO;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (aweme != null && (extraInfoJson = aweme.getExtraInfoJson()) != null) {
            try {
                strOptString = extraInfoJson.optString("ecom_group_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.uti.pro83", "genfcon5", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e("ProfileEnterFromContextHelper", O.C("get ecomGroupType error. message: ", th.getMessage()));
                strOptString = "";
            }
        } else {
            strOptString = null;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(strOptString)) {
            strOptString = null;
        }
        if (strOptString == null) {
            strOptString = "0";
        }
        try {
            JSONObject jSONObjectPut = new JSONObject().put("enter_from", str2);
            if (aweme != null && (status = aweme.getStatus()) != null) {
                boolValueOf = Boolean.valueOf(status.isWithGoods());
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut.put("with_fusion_goods", boolValueOf).put("ecom_group_type", strOptString).put("store_group_type", str4));
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.uti.pro83", "genfcon5", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("ProfileEnterFromContextHelper", O.C("getEnterFromContext error. message: ", th2.getMessage()));
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
    }
}
