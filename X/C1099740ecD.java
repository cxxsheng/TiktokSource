package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ecD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1099740ecD {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public final byte[] LIZIZ() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        try {
            try {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.ba.co.TemaiReadMessage", "tjsonstr", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.eco.pig.ba.co.TemaiReadMessage", "toPayload", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.LIZ)) {
            jSONObject.put("conversation_id", this.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJ)) {
            jSONObject.put("biz_conversation_id", this.LJ);
        }
        jSONObject.put("user_id", this.LIZIZ);
        if (!TextUtils.isEmpty(this.LIZLLL)) {
            String str = this.LIZLLL;
            Intrinsics.checkNotNull(str);
            jSONObject.put("pigeon_biz_type", Long.parseLong(str));
        }
        long j = this.LIZJ;
        if (j > 0) {
            jSONObject.put("create_time", String.valueOf(j));
        }
        boolean z = this.LJFF;
        if (z) {
            jSONObject.put("need_check_cid", z);
        }
        return jSONObject;
    }

    public C1099740ecD(String str) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZLLL = "";
        this.LJ = "";
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("conversation_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "dataObj.optString(\"conversation_id\")");
            this.LIZ = strOptString;
            String strOptString2 = jSONObject.optString("user_id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "dataObj.optString(\"user_id\")");
            this.LIZIZ = strOptString2;
            try {
                String strOptString3 = jSONObject.optString("create_time");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "dataObj.optString(\"create_time\")");
                this.LIZJ = Long.parseLong(strOptString3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.ba.co.TemaiReadMessage", "<i", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZJ = 0L;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String strOptString4 = jSONObject.optString("pigeon_biz_type", "");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "dataObj.optString(\"pigeon_biz_type\", \"\")");
            this.LIZLLL = strOptString4;
            String strOptString5 = jSONObject.optString("biz_conversation_id", "");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "dataObj.optString(\"biz_conversation_id\", \"\")");
            this.LJ = strOptString5;
            if (TextUtils.isEmpty(strOptString5)) {
                this.LJ = this.LIZ;
            }
            if (this.LIZJ == 0) {
                this.LIZJ = 1L;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.eco.pig.ba.co.TemaiReadMessage", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public C1099740ecD(String conversationId, String bizConversationId, String userId, String pigeonBizType) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LIZ = conversationId;
        this.LJ = bizConversationId;
        this.LIZIZ = userId;
        this.LIZLLL = pigeonBizType;
    }

    public C1099740ecD(long j, String conversationId, String bizConversationId, String otherUserId, String pigeonBizType, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(otherUserId, "otherUserId");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LIZ = conversationId;
        this.LJ = bizConversationId;
        this.LIZIZ = otherUserId;
        this.LIZJ = j;
        this.LIZLLL = pigeonBizType;
        this.LJFF = z;
    }
}
