package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.creativex.stickpoint.core.CXStickPointMusic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900550zRq {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(CukaieManifest.LIZ()));
        sb.append("/music/download");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(DigestUtils.md5Hex(Uri.parse(str).getPath()));
        sb2.append(".json");
        return StringBuilderCache.release(sb2);
    }

    public static String LIZIZ(CXStickPointMusic cXStickPointMusic, InterfaceC1900510zRm musicService) {
        String musicId;
        Intrinsics.checkNotNullParameter(musicService, "musicService");
        if (cXStickPointMusic != null && (musicId = cXStickPointMusic.getMusicId()) != null && musicId.length() != 0) {
            String musicId2 = cXStickPointMusic.getMusicId();
            Intrinsics.checkNotNullExpressionValue(musicId2, "getMusicId(...)");
            return musicService.LIZ(cXStickPointMusic.musicUrl, musicId2);
        }
        return null;
    }
}
