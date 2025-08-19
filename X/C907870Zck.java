package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Zck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907870Zck {
    public static final List<C1736406kJ> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C1736406kJ[]{new C1736406kJ("240p", "流畅 240P", R.drawable.__res_0x7f086d0b), new C1736406kJ("360p", "标清 360P", R.drawable.__res_0x7f086d0b), new C1736406kJ("480p", "标清 480P", R.drawable.__res_0x7f086d0b), new C1736406kJ("540p", "高清 540P", R.drawable.__res_0x7f086d0d), new C1736406kJ("720p", "高清 720P", R.drawable.__res_0x7f086d0d), new C1736406kJ("1080p", "蓝光 1080P", R.drawable.__res_0x7f086d0e), new C1736406kJ("1080p 50fps", "蓝光 1080P", R.drawable.__res_0x7f086d0e), new C1736406kJ("1080p 60fps", "蓝光 1080P", R.drawable.__res_0x7f086d0e), new C1736406kJ("1080p 120fps", "蓝光 1080P", R.drawable.__res_0x7f086d0e), new C1736406kJ("2k", "2K", R.drawable.__res_0x7f086d0e), new C1736406kJ("4k", "超高清 4K", R.drawable.__res_0x7f086d07), new C1736406kJ("2k 50fps", "2K", R.drawable.__res_0x7f086d0e), new C1736406kJ("4k 50fps", "超高清 4K", R.drawable.__res_0x7f086d07), new C1736406kJ("2k 60fps", "2K", R.drawable.__res_0x7f086d0e), new C1736406kJ("4k 60fps", "4K", R.drawable.__res_0x7f086d07), new C1736406kJ("2k 120fps", "2K", R.drawable.__res_0x7f086d0e), new C1736406kJ("4k 120fps", "4K", R.drawable.__res_0x7f086d07), new C1736406kJ("hdr", "音画增强", R.drawable.__res_0x7f086d0a)});

    @JvmStatic
    public static final VideoResolutionItem LIZIZ(String targetKey) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        Iterator<T> it = LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(targetKey, ((C1736406kJ) next).LIZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1736406kJ c1736406kJ = (C1736406kJ) next;
        if (c1736406kJ == null || (str = c1736406kJ.LIZIZ) == null) {
            str = targetKey;
        }
        return new VideoResolutionItem(targetKey, str);
    }

    @JvmStatic
    public static final boolean LIZJ(String str) {
        String str2;
        Object next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is HDR resolution:");
        sb.append(str);
        ALogger.d("ReplayResolutionManager", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(str, "hdr")) {
            Iterator<T> it = LIZ.iterator();
            while (true) {
                str2 = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1736406kJ) next).LIZ, "hdr")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1736406kJ c1736406kJ = (C1736406kJ) next;
            if (c1736406kJ != null) {
                str2 = c1736406kJ.LIZIZ;
            }
            if (!Intrinsics.areEqual(str, str2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @JvmStatic
    public static final Resolution LIZ(Resolution[] resolutionArr, Context context) {
        if (context == null) {
            return Resolution.Standard;
        }
        if (resolutionArr != null && resolutionArr.length != 0) {
            SettingKey<C907880Zcl> settingKey = ReplayConfigSettingKeys.LIVE_REPLAY_DEFAULT_RESOLUTION;
            String strLIZIZ = settingKey.getValue().LIZIZ();
            String strLIZ = settingKey.getValue().LIZ();
            if (!NetworkUtils.isWifi(context)) {
                strLIZIZ = strLIZ;
            }
            for (Resolution resolution : resolutionArr) {
                if (Intrinsics.areEqual(resolution.toString(VideoRef.TYPE_VIDEO), strLIZIZ)) {
                    return resolution;
                }
            }
            return resolutionArr[RangesKt___RangesKt.coerceAtLeast(resolutionArr.length - 1, 0)];
        }
        return Resolution.Standard;
    }
}
