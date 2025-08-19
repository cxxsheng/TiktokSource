package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.LivePreviewTopSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0uuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726050uuO {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Message msg) {
        BaseContent baseContentLIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!((Boolean) LivePreviewTopSetting.LIZ.getValue()).booleanValue()) {
            return false;
        }
        Object contentObj = msg.getContentObj();
        if (!(contentObj instanceof BaseContent) || (baseContentLIZ = (BaseContent) contentObj) == null) {
            baseContentLIZ = C576640Mcl.LIZ(msg);
        }
        if (msg.getMsgType() != 110 || !(baseContentLIZ instanceof ImBulletViewContent) || baseContentLIZ.getType() != 110118) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(Message topMessage) {
        BaseContent baseContentLIZ;
        ImBulletViewContent imBulletViewContent;
        ImDynamicPatch imDynamicPatch;
        Intrinsics.checkNotNullParameter(topMessage, "topMessage");
        Object contentObj = topMessage.getContentObj();
        String str = null;
        if (contentObj instanceof BaseContent) {
            baseContentLIZ = (BaseContent) contentObj;
        } else {
            baseContentLIZ = null;
        }
        if (baseContentLIZ == null) {
            baseContentLIZ = C576640Mcl.LIZ(topMessage);
        }
        if (baseContentLIZ instanceof ImBulletViewContent) {
            imBulletViewContent = (ImBulletViewContent) baseContentLIZ;
        } else {
            imBulletViewContent = null;
        }
        if (imBulletViewContent != null && (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) != null) {
            str = imDynamicPatch.raw_data;
        }
        if (str != null) {
            try {
                boolean z = false;
                String string = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(JSONArrayProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "whole_card"), "action_info"), 0), "params"), "extra_params"), "next_live_time");
                Intrinsics.checkNotNull(string);
                if (string.length() == 0) {
                    z = true;
                }
                if (z) {
                    C1848800y6N.LJJLIIJ("nextLiveTime is null", String.valueOf(topMessage.getMsgId()));
                    String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143ea);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
                return C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143ea) + ' ' + new SimpleDateFormat("M月d号 HH:mm", Locale.getDefault()).format(new Date(Long.parseLong(string) * 1000));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ut.LivePreviewTopMsgUtils", "generateTopLivePreviewMsgContent", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                C1848800y6N.LJJLIIJ(message, String.valueOf(topMessage.getMsgId()));
                IMLog2.LIZJ(IMModuleTag.NewFloatingBar, "generateTopLivePreviewMsgContent error, e: " + e + ", rawData: " + str);
            }
        }
        String string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143ea);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public static Pair LIZJ(Message message) {
        BaseContent baseContentLIZ;
        ImBulletViewContent imBulletViewContent;
        ImDynamicPatch imDynamicPatch;
        String str;
        if (message == null) {
            return null;
        }
        Object contentObj = message.getContentObj();
        if (!(contentObj instanceof BaseContent) || (baseContentLIZ = (BaseContent) contentObj) == null) {
            baseContentLIZ = C576640Mcl.LIZ(message);
        }
        if ((baseContentLIZ instanceof ImBulletViewContent) && (imBulletViewContent = (ImBulletViewContent) baseContentLIZ) != null && (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) != null && (str = imDynamicPatch.raw_data) != null) {
            try {
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(JSONArrayProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "whole_card"), "action_info"), 0), "params"), "extra_params");
                return new Pair(jSONObject.optString("anchor_id"), jSONObject.optString("appointment_id"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ut.LivePreviewTopMsgUtils", "getLivePreviewLogParams", "java/lang/Exception", ProfileManager.VERSION);
                IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getLivePreviewLogParams error, e: ");
                sb.append(e);
                sb.append(", rawData: ");
                sb.append(str);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            }
        }
        return null;
    }
}
