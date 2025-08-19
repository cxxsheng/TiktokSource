package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.mix.ContentType;
import com.ss.android.ugc.aweme.payment.mix.CustomCode;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u8H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696220u8H {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, CustomCode customCode, Throwable th, Aweme aweme, String str2) {
        String value;
        int i;
        Integer numValueOf;
        String str3 = "mix_video_payment_process_in_detail_monitor";
        String str4 = "mix_video_payment_process_in_feed_monitor";
        if (th == null) {
            if (customCode != null) {
                if (Intrinsics.areEqual(str, "compilation_play")) {
                    str3 = "mix_video_payment_process_in_feed_monitor";
                } else if (!Intrinsics.areEqual(str, "compilation_detail")) {
                    str3 = "mix_video_payment_process_in_single_video_monitor";
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("content_type", ContentType.MIX.getValue());
                jSONObject.put("error_code", customCode.getKey());
                if (customCode == CustomCode.ERROR_102) {
                    String value2 = customCode.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(value2);
                    if (aweme != null) {
                        numValueOf = Integer.valueOf(aweme.getSeriesPaidStatus());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    value = StringBuilderCache.release(sb);
                } else {
                    value = customCode.getValue();
                }
                jSONObject.put("error_desc", value);
                CustomCode customCode2 = CustomCode.SUCCESS;
                if (customCode == customCode2) {
                    i = 0;
                } else {
                    i = 3;
                }
                jSONObject.put(PushMessageHelper.ERROR_TYPE, i);
                jSONObject.put("enter_from", str);
                Integer num = 0;
                num.intValue();
                int iIntValue = 1;
                if (customCode == customCode2) {
                    iIntValue = num.intValue();
                }
                jSONObject.put("status", iIntValue);
                jSONObject.put("logid", str2);
                ApmAgent.monitorEvent(str3, jSONObject, null, null);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "compilation_play")) {
            if (Intrinsics.areEqual(str, "compilation_detail")) {
                str4 = "mix_video_payment_process_in_detail_monitor";
            } else {
                str4 = "mix_video_payment_process_in_single_video_monitor";
            }
        }
        C2178271A6s.LJ(str4, th, str2, str, 0, null, ContentType.MIX.getValue(), 48);
    }
}
