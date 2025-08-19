package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJJ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SJJ {
    public static String LIZJ(String speakerId) {
        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(speakerId);
        sb.append("_origin_vc_stream_");
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJLL().LIZ(model).LIZLLL(DraftResourceType.VOICE_CONVERSION).getPath());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(VideoPublishEditModel model, String subPath, String suffix) {
        Intrinsics.checkNotNullParameter(subPath, "subPath");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ(model));
        sb.append(subPath);
        sb.append(System.currentTimeMillis());
        sb.append(suffix);
        String strRelease = StringBuilderCache.release(sb);
        FileUtils.LJII(strRelease, true);
        return strRelease;
    }
}
