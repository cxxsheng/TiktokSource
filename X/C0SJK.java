package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJK, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SJK {
    public static String LIZJ(String speakerId) {
        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(speakerId);
        sb.append("_origin_vc_stream_");
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJLL().LJ(str).LIZLLL(DraftResourceType.VOICE_CONVERSION).getPath());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String subPath, String str, String suffix) {
        Intrinsics.checkNotNullParameter(subPath, "subPath");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ(str));
        sb.append(subPath);
        sb.append(System.currentTimeMillis());
        sb.append(suffix);
        String strRelease = StringBuilderCache.release(sb);
        FileUtils.LJII(strRelease, true);
        return strRelease;
    }
}
