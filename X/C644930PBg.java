package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0PBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644930PBg {
    public static final void LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoChorusLog, ");
        sb.append(tag);
        sb.append(", ");
        sb.append(str);
        ALogger.i("ttlive_ktv_karaoke_video_chorus", StringBuilderCache.release(sb));
    }

    public static final void LIZ(String sei, String tag, String source) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            if (StringsKt__StringsKt.indexOf$default((CharSequence) sei, "ktv_sei", 0, false, 6, (Object) null) != -1) {
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(sei), "ktv_sei");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ktv_sei", jSONObject);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("sei", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                jsonObject.addProperty("current_time", Long.valueOf(System.currentTimeMillis()));
                C645250PCm.LIZLLL("realtime_chorus", jsonObject, "onSeiReceiver");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.vi.VideoChorusHelperKt", "processSeiData", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSei, Error parsing JSON in sei: ");
            sb.append(sei);
            sb.append(", Error: ");
            sb.append(e.getMessage());
            LIZIZ(tag, StringBuilderCache.release(sb));
        }
    }
}
