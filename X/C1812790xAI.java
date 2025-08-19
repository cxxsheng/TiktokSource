package X;

import com.bytedance.android.xr.business.effect.XrGameExtra;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0xAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812790xAI {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        try {
            String extra = LIZ(effect).getExtra();
            if (extra != null) {
                return new JSONObject(extra).optString("name");
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ef.xrg", "grena", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static XrGameExtra LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        try {
            String extra = effect.getExtra();
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGameExtra, extraStr = ");
            sb.append(extra);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameExtraUtils", StringBuilderCache.release(sb), 1);
            Object objFromJson = GsonUtil.fromJson(extra, (Class<Object>) XrGameExtra.class);
            Intrinsics.checkNotNull(objFromJson);
            return (XrGameExtra) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ef.xrg", "ggaex", "java/lang/Exception", ProfileManager.VERSION);
            return new XrGameExtra(-1, -1, "", true, null);
        }
    }
}
