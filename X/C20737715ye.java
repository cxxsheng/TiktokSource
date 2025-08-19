package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.HttpUrl;

/* renamed from: X.15ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20737715ye {
    @JvmStatic
    public static final String LIZ(Aweme aweme, String str) {
        if (aweme != null && aweme.getVideo() != null) {
            Video video = aweme.getVideo();
            Intrinsics.checkNotNull(video);
            if (video.isNeedSetCookie() && str != null && !TextUtils.isEmpty(str)) {
                Video video2 = aweme.getVideo();
                Intrinsics.checkNotNull(video2);
                if (video2.isNeedSetCookie() && StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null)) {
                    ShareProxyService.extService().LJI(str);
                    return str;
                }
                HttpUrl httpUrl = HttpUrl.parse(str);
                if (httpUrl != null && httpUrl.queryParameter("ss_is_p_v_ss") == null) {
                    HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
                    builderNewBuilder.setQueryParameter("ss_is_p_v_ss", ProfileManager.VERSION);
                    return builderNewBuilder.toString();
                }
            }
        }
        return str;
    }

    @JvmStatic
    public static final String LIZIZ(String str, Video video) {
        if (video != null && video.isNeedSetCookie() && str != null && !TextUtils.isEmpty(str)) {
            if (video.isNeedSetCookie() && StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null)) {
                ShareProxyService.extService().LJI(str);
                return str;
            }
            HttpUrl httpUrl = HttpUrl.parse(str);
            if (httpUrl != null && httpUrl.queryParameter("ss_is_p_v_ss") == null) {
                HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
                builderNewBuilder.setQueryParameter("ss_is_p_v_ss", ProfileManager.VERSION);
                return builderNewBuilder.toString();
            }
            return str;
        }
        return str;
    }
}
