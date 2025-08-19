package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.miniluna.api.ILunaDailyMixApi;
import com.ss.android.ugc.aweme.miniluna.idl.media.UgInfo;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Aix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191441Aix {
    public static final C2191441Aix LIZ = new C2191441Aix();
    public static UgInfo LIZIZ;

    static {
        Lazy lazy = MusicKVUtils.LIZ;
        LIZIZ = (UgInfo) MusicKVUtils.LIZJ(UgInfo.class, "key_ug_info");
    }

    public static ILunaDailyMixApi.NetFeedExtra LIZ() throws JSONException {
        long jLongValue;
        UgInfo ugInfo = LIZIZ;
        if (ugInfo == null) {
            C19813712Xk.LIZIZ.LIZIZ("UgInfoManager#getValidUgInfo: cache null", null, null);
            return null;
        }
        long jLIZ = C0TFK.LIZ();
        Long insertTimeMs = ugInfo.getInsertTimeMs();
        if (insertTimeMs != null) {
            jLongValue = insertTimeMs.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLIZ - jLongValue >= 86400000) {
            LIZIZ = null;
            MusicKVUtils.LJFF(null, "key_ug_info");
            C19813712Xk.LIZIZ.LIZIZ("UgInfoManager#getValidUgInfo: cache expired", null, null);
            return null;
        }
        String str = "";
        ugInfo.setNeedInsert(Integer.valueOf(Intrinsics.areEqual(Boolean.valueOf(Intrinsics.areEqual(MusicKVUtils.LIZLLL("key_last_ug_info_id", ""), ugInfo.getInterestingTrackId()) ^ true), Boolean.TRUE) ? 1 : 0));
        String interestingTrackId = ugInfo.getInterestingTrackId();
        if (interestingTrackId != null) {
            str = interestingTrackId;
        }
        MusicKVUtils.LJI(str, "key_last_ug_info_id");
        C19813712Xk c19813712Xk = C19813712Xk.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgInfoManager#getValidUgInfo: info=");
        sb.append(ugInfo);
        c19813712Xk.LIZJ(StringBuilderCache.release(sb), null);
        ILunaDailyMixApi.NetFeedExtra netFeedExtra = new ILunaDailyMixApi.NetFeedExtra(null);
        netFeedExtra.setUgInfo(ugInfo);
        return netFeedExtra;
    }

    public static void LIZIZ(UgInfo ugInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(ugInfo, "ugInfo");
        LIZIZ = ugInfo;
        MusicKVUtils.LJFF(ugInfo, "key_ug_info");
        MusicKVUtils.LJI("", "key_last_ug_info_id");
        C19813712Xk c19813712Xk = C19813712Xk.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgInfoManager#saveUgInfo: info=");
        sb.append(ugInfo);
        c19813712Xk.LIZJ(StringBuilderCache.release(sb), null);
    }
}
