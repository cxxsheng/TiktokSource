package X;

import X.C1243490iM4;
import X.C1243720iMR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iMQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243710iMQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, Integer num, String str3, String str4, String str5, String str6, long j, int i) {
        final long j2 = j;
        final String str7 = str6;
        final String str8 = str4;
        final Integer num2 = num;
        final String str9 = str2;
        final String str10 = str5;
        final String str11 = str;
        final String str12 = null;
        if ((i & 1) != 0) {
            str11 = null;
        }
        if ((i & 2) != 0) {
            str9 = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) == 0) {
            str12 = str3;
        }
        if ((i & 16) != 0) {
            str8 = "";
        }
        if ((i & 32) != 0) {
            str10 = "";
        }
        if ((i & 64) != 0) {
            str7 = "";
        }
        if ((i & 128) != 0) {
            j2 = 0;
        }
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new Function0<Unit>() { // from class: com.bytedance.timon.av_matcher.utils.AvMatcherUtil$reportAvRecordAppLog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                String str13 = str12;
                String strRelease = "AvMatcherUtil[";
                if (str13 != null) {
                    jSONObject.put("bpea_cert_token", str13);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AvMatcherUtil[");
                    sb.append("bpea_cert_token:");
                    sb.append(str12);
                    sb.append(',');
                    strRelease = StringBuilderCache.release(sb);
                }
                Integer num3 = num2;
                if (num3 != null) {
                    num3.intValue();
                    jSONObject.put("api_id", num2.intValue());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("api_id:");
                    sb2.append(num2);
                    sb2.append(',');
                    strRelease = StringBuilderCache.release(sb2);
                }
                String str14 = str9;
                if (str14 != null) {
                    jSONObject.put("method_name", str14);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("method_name:");
                    sb3.append(str9);
                    sb3.append(',');
                    strRelease = StringBuilderCache.release(sb3);
                }
                String str15 = str11;
                if (str15 != null) {
                    jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str15);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append("class_name:");
                    sb4.append(str11);
                    sb4.append(',');
                    strRelease = StringBuilderCache.release(sb4);
                }
                String str16 = str8;
                if (str16 != null) {
                    jSONObject.put("av_session_id", str16);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease);
                    sb5.append("av_session_id:");
                    sb5.append(str8);
                    sb5.append(',');
                    strRelease = StringBuilderCache.release(sb5);
                }
                String str17 = str7;
                if (str17 != null) {
                    jSONObject.put("event_ids", str17);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease);
                    sb6.append("event_ids:");
                    sb6.append(str7);
                    sb6.append(',');
                    strRelease = StringBuilderCache.release(sb6);
                }
                jSONObject.put("stay_time", j2);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strRelease);
                sb7.append("stay_time:");
                sb7.append(j2);
                sb7.append(',');
                String strRelease2 = StringBuilderCache.release(sb7);
                String str18 = str10;
                if (str18 != null) {
                    jSONObject.put("current_page", str18);
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(strRelease2);
                    sb8.append("current_page:");
                    sb8.append(str10);
                    sb8.append(',');
                    strRelease2 = StringBuilderCache.release(sb8);
                }
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(strRelease2);
                sb9.append("]");
                try {
                    C1243720iMR.LJ("timon_privacy_audio_camera_data", StringBuilderCache.release(sb9));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.tim.av_matcher.ut.AvMatcherUtil", "i", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                C1243490iM4.LIZ().log("timon_privacy_audio_camera_data", jSONObject);
                return Unit.INSTANCE;
            }
        });
    }
}
