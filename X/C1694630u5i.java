package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.experiment.PaymentDashEncryptPrepareExp;
import com.ss.android.ugc.aweme.feed.experiment.PaymentMP4EncryptPrepareExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.payment.experiment.IAARefreshTimeOptimize;
import com.ss.ugc.aweme.EntVideoDetailStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694630u5i {
    @JvmStatic
    public static final boolean LIZ(Aweme toPrepareAweme) {
        Video video;
        boolean z;
        BitRate bitRate;
        UrlModel playAddr;
        String aKVar;
        BitRate bitRate2;
        List<BitRate> rawBitRate;
        String str;
        BitRate bitRate3;
        BitRate bitRate4;
        Intrinsics.checkNotNullParameter(toPrepareAweme, "toPrepareAweme");
        boolean z2 = false;
        if (!toPrepareAweme.isSeriesAweme() || (video = toPrepareAweme.getVideo()) == null) {
            return false;
        }
        if (video.hasDashBitrate()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        String str3 = null;
        if (z && (rawBitRate = video.getRawBitRate()) != null && (!rawBitRate.isEmpty()) && ((Boolean) PaymentDashEncryptPrepareExp.LIZ.getValue()).booleanValue()) {
            List<BitRate> rawBitRate2 = video.getRawBitRate();
            if (rawBitRate2 != null && (bitRate4 = rawBitRate2.get(0)) != null) {
                str = bitRate4.videoExtra;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    List<BitRate> rawBitRate3 = video.getRawBitRate();
                    if (rawBitRate3 != null && (bitRate3 = rawBitRate3.get(0)) != null) {
                        str3 = bitRate3.videoExtra;
                    }
                    JSONObject jSONObject = new JSONObject(new JSONObject(new JSONObject(str3).optString("sub_info")).optString("encrypt_info"));
                    boolean zOptBoolean = jSONObject.optBoolean("encrypt");
                    String strOptString = jSONObject.optString("spade_a");
                    if (strOptString != null) {
                        str2 = strOptString;
                    }
                    if (!zOptBoolean || !TextUtils.isEmpty(str2)) {
                        return false;
                    }
                    LIZIZ(video, toPrepareAweme);
                    z2 = true;
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.con2.pay27", "intpre2", "java/lang/Exception", ProfileManager.VERSION);
                    return z2;
                }
            }
        }
        if (video.getBitRate() != null && (!r0.isEmpty())) {
            List<BitRate> bitRate5 = video.getBitRate();
            if (bitRate5 != null && (bitRate2 = (BitRate) CollectionsKt___CollectionsKt.firstOrNull((List) bitRate5)) != null) {
                str3 = bitRate2.format;
            }
            if (TextUtils.equals(str3, "mp4") && ((Boolean) PaymentMP4EncryptPrepareExp.LIZ.getValue()).booleanValue()) {
                List<BitRate> bitRate6 = video.getBitRate();
                if (bitRate6 != null && (bitRate = (BitRate) CollectionsKt___CollectionsKt.firstOrNull((List) bitRate6)) != null && (playAddr = bitRate.getPlayAddr()) != null && (aKVar = playAddr.getaK()) != null) {
                    str2 = aKVar;
                }
                EntVideoDetailStruct entVideoDetailStruct = toPrepareAweme.entVideoDetail;
                if (entVideoDetailStruct != null && entVideoDetailStruct.isEntEncryptVideo && TextUtils.isEmpty(str2)) {
                    LIZIZ(video, toPrepareAweme);
                    return true;
                }
            }
        }
        C1694250u56 c1694250u56LIZ = IAARefreshTimeOptimize.LIZ();
        if (c1694250u56LIZ == null || !c1694250u56LIZ.LIZJ()) {
            return false;
        }
        return C1694520u5X.LIZIZ.LJ(toPrepareAweme);
    }

    public static void LIZIZ(Video video, Aweme aweme) {
        String string;
        BitRate bitRate;
        BitRate bitRate2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptPrepare, awemeId: ");
        sb.append(aweme.getAid());
        sb.append(", video: ");
        sb.append(video);
        sb.append(", bitRate: ");
        List<BitRate> rawBitRate = video.getRawBitRate();
        String str = null;
        if (rawBitRate != null && (bitRate2 = rawBitRate.get(0)) != null) {
            string = bitRate2.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", videoExtra: ");
        List<BitRate> rawBitRate2 = video.getRawBitRate();
        if (rawBitRate2 != null && (bitRate = rawBitRate2.get(0)) != null) {
            str = bitRate.videoExtra;
        }
        sb.append(str);
        ALogger.i("PaymentVideoPrepareInterceptor", StringBuilderCache.release(sb));
    }
}
