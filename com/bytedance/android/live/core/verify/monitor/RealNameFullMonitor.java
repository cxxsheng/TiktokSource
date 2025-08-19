package com.bytedance.android.live.core.verify.monitor;

import X.C2237351Cao;
import X.C914880Zo3;
import X.C929660aBt;
import X.C929670aBu;
import X.C944720aaB;
import android.app.Activity;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.verify.responbean.CertificationQuery;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class RealNameFullMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class AlipayCategory {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AlipayCategory[] $VALUES;
        public static final AlipayCategory DOWNGRADE;
        public static final AlipayCategory NORMAL;
        public final String value;

        public static EnumEntries<AlipayCategory> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static AlipayCategory[] values() {
            return (AlipayCategory[]) $VALUES.clone();
        }

        static {
            AlipayCategory alipayCategory = new AlipayCategory("NORMAL", 0, LiveAudienceAvatarConfig.DEFAULT);
            NORMAL = alipayCategory;
            AlipayCategory alipayCategory2 = new AlipayCategory("DOWNGRADE", 1, "downgrade");
            DOWNGRADE = alipayCategory2;
            AlipayCategory[] alipayCategoryArr = {alipayCategory, alipayCategory2};
            $VALUES = alipayCategoryArr;
            $ENTRIES = EnumEntriesKt.enumEntries(alipayCategoryArr);
        }

        public static AlipayCategory valueOf(String str) {
            return (AlipayCategory) Enum.valueOf(AlipayCategory.class, str);
        }

        public AlipayCategory(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CertCategory {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CertCategory[] $VALUES;
        public static final CertCategory ALIPAY;
        public static final CertCategory ALIYUN;
        public static final CertCategory OTHER;
        public static final CertCategory ZIYAN;
        public final String value;

        public static EnumEntries<CertCategory> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static CertCategory[] values() {
            return (CertCategory[]) $VALUES.clone();
        }

        static {
            CertCategory certCategory = new CertCategory("ZIYAN", 0, "ziyan");
            ZIYAN = certCategory;
            CertCategory certCategory2 = new CertCategory("ALIPAY", 1, "zhima");
            ALIPAY = certCategory2;
            CertCategory certCategory3 = new CertCategory("ALIYUN", 2, "aliyun");
            ALIYUN = certCategory3;
            CertCategory certCategory4 = new CertCategory("OTHER", 3, "other");
            OTHER = certCategory4;
            CertCategory[] certCategoryArr = {certCategory, certCategory2, certCategory3, certCategory4};
            $VALUES = certCategoryArr;
            $ENTRIES = EnumEntriesKt.enumEntries(certCategoryArr);
        }

        public static CertCategory valueOf(String str) {
            return (CertCategory) Enum.valueOf(CertCategory.class, str);
        }

        public CertCategory(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static JSONObject LIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("request", jSONObject);
        jSONObject3.put("response", jSONObject2);
        return jSONObject3;
    }

    @JvmStatic
    public static final void LIZLLL(int i, String str) throws JSONException {
        LJ(i, "ttlive_cert_minor_intercept", str, new JSONObject());
    }

    public static void LJ(int i, String str, String str2, JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        if (C914880Zo3.LIZ()) {
            String name = LiveTracingMonitor.EventModule.REAL_NAME.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ(str, name);
            c929660aBtLIZ.LJ = "webcast_client_community";
            c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
            try {
                objCreateFailure = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.ver.mon.rea27", "r", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            c929660aBtLIZ.LJIIIIZZ = (String) objCreateFailure;
            C2237351Cao traceMeta = c929660aBtLIZ.LIZ();
            JSONObject jSONObject2 = new JSONObject();
            if (str2 != null) {
                jSONObject2.put("category_1", str2);
            }
            jSONObject2.put("status_code", i);
            Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
            TraceMonitor.LJI(traceMeta, jSONObject2, null, jSONObject);
            return;
        }
        jSONObject.put("status_code", String.valueOf(i));
        C944720aaB c944720aaB = new C944720aaB(str, LiveTracingMonitor.EventModule.REAL_NAME);
        c944720aaB.LJIILIIL(i);
        c944720aaB.LJ = jSONObject;
        if (str2 != null) {
            c944720aaB.LIZJ(str2);
        }
        c944720aaB.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LJFF(int i, Activity activity, String str, CertificationSubmit certificationSubmit, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("activity", activity);
        jSONObject.put("enterFrom", str);
        JSONObject jSONObject2 = new JSONObject();
        if (certificationSubmit != null) {
            jSONObject2.put("certType", certificationSubmit.certType);
            jSONObject2.put("message", certificationSubmit.message);
            jSONObject2.put("statusCode", certificationSubmit.statusCode);
            jSONObject2.put("url", certificationSubmit.url);
            jSONObject2.put("transactionId", certificationSubmit.transactionId);
            jSONObject2.put("merchantId", certificationSubmit.merchantId);
            jSONObject2.put("msg", str2);
        }
        LJ(i, "ttlive_cert_server_common_submit", null, LIZ(jSONObject, jSONObject2));
    }

    @JvmStatic
    public static final void LIZIZ(String str, boolean z, boolean z2, int i, String str2, int i2, CertificationSubmit certificationSubmit) throws JSONException {
        Integer numValueOf;
        String value;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enterFrom", str);
        jSONObject.put("alipayType", i2);
        if (certificationSubmit != null) {
            numValueOf = Integer.valueOf(certificationSubmit.certType);
        } else {
            numValueOf = null;
        }
        jSONObject.put("certType", numValueOf);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("statusCode", i);
        jSONObject2.put("msg", str2);
        if (z) {
            i = 0;
        }
        if (i2 != 0) {
            if (i2 == 3) {
                LJ(i, "ttlive_cert_aliyun_face", null, LIZ(jSONObject, jSONObject2));
            }
        } else {
            JSONObject jSONObjectLIZ = LIZ(jSONObject, jSONObject2);
            if (z2) {
                value = AlipayCategory.DOWNGRADE.getValue();
            } else {
                value = AlipayCategory.NORMAL.getValue();
            }
            LJ(i, "ttlive_cert_alipay_sdk_app", value, jSONObjectLIZ);
        }
    }

    @JvmStatic
    public static final void LIZJ(boolean z, int i, int i2, boolean z2, Activity activity, CertificationQuery certificationQuery, String str) throws JSONException {
        String value;
        String string;
        if (i2 == 3) {
            value = CertCategory.ALIYUN.getValue();
        } else {
            value = CertCategory.OTHER.getValue();
        }
        JSONObject jSONObject = new JSONObject();
        if (activity != null) {
            string = activity.toString();
        } else {
            string = null;
        }
        jSONObject.put("activity", string);
        jSONObject.put("isSkipRecordVerify", z2);
        JSONObject jSONObject2 = new JSONObject();
        if (certificationQuery != null) {
            jSONObject2.put("result", certificationQuery.toString());
            jSONObject2.put("msg", str);
        }
        if (z) {
            LJ(i, "ttlive_cert_server_query", value, LIZ(jSONObject, jSONObject2));
        } else {
            LJ(i, "ttlive_cert_server_common_query", null, LIZ(jSONObject, jSONObject2));
        }
    }
}
