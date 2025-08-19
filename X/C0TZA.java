package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.ABToolsCompileSingleVideoFile;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.BugfixImageSaveLocalUseCopy;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZA {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String creationId, String originPath) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        File fileLIZ = C1898770zOy.LIZ(originPath, false);
        if (!fileLIZ.exists()) {
            return null;
        }
        if (!((Boolean) BugfixImageSaveLocalUseCopy.LIZ.getValue()).booleanValue()) {
            return originPath;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIIJ().LIZJ(creationId));
        sb.append(FilesKt__UtilsKt.getNameWithoutExtension(fileLIZ));
        sb.append("_save_local");
        String strRelease = StringBuilderCache.release(sb);
        if (!FileUtils.LJFF(originPath, strRelease)) {
            return null;
        }
        return strRelease;
    }

    public static void LIZIZ(InfiniPackData packData, String creationId) {
        boolean z;
        String strRelease;
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (C0TGL.LIZJ(packData).getOutputPath().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (ABToolsCompileSingleVideoFile.LIZ()) {
                UploadData.Video videoLIZJ = C0TGL.LIZJ(packData);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C2268221DjV.LIZ().LJJIIJ().LJIIL(creationId));
                sb.append("parallel_upload_synthesis_");
                sb.append(packData.getUuid());
                sb.append("_video");
                videoLIZJ.setOutputPath(StringBuilderCache.release(sb));
            } else {
                UploadData.Video videoLIZJ2 = C0TGL.LIZJ(packData);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C2268221DjV.LIZ().LJJIIJ().LJIIL(creationId));
                sb2.append("synthesis_");
                sb2.append(packData.getUuid());
                sb2.append("_video");
                videoLIZJ2.setOutputPath(StringBuilderCache.release(sb2));
            }
        }
        if (packData.getSyntheticData().getParallelUploadOutputFile().length() == 0) {
            InfiniPackSyntheticData syntheticData = packData.getSyntheticData();
            if (ABToolsCompileSingleVideoFile.LIZ()) {
                strRelease = C0TGL.LIZJ(packData).getOutputPath();
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(C2268221DjV.LIZ().LJJIIJ().LJJJ(creationId));
                sb3.append("parallel_upload_synthesis_");
                sb3.append(C500380Jd3.LIZ());
                sb3.append("_video");
                strRelease = StringBuilderCache.release(sb3);
            }
            syntheticData.setParallelUploadOutputFile(strRelease);
        }
    }

    public static void LIZJ(InfiniPackData packData, String creationId) {
        boolean z;
        String strRelease;
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (C0TGL.LIZJ(packData).getOutputPath().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            UploadData.Video videoLIZJ = C0TGL.LIZJ(packData);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C2268221DjV.LIZ().LJJIIJ().LJIIL(creationId));
            sb.append("synthesis_");
            sb.append(C500380Jd3.LIZ());
            sb.append("_video");
            videoLIZJ.setOutputPath(StringBuilderCache.release(sb));
        }
        if (packData.getSyntheticData().getParallelUploadOutputFile().length() == 0) {
            InfiniPackSyntheticData syntheticData = packData.getSyntheticData();
            if (ABToolsCompileSingleVideoFile.LIZ()) {
                strRelease = C0TGL.LIZJ(packData).getOutputPath();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C2268221DjV.LIZ().LJJIIJ().LJJJ(creationId));
                sb2.append("parallel_upload_synthesis_");
                sb2.append(C500380Jd3.LIZ());
                sb2.append("_video");
                strRelease = StringBuilderCache.release(sb2);
            }
            syntheticData.setParallelUploadOutputFile(strRelease);
        }
    }
}
