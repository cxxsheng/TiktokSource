package X;

import android.content.Context;
import android.net.Uri;
import bytedance.util.BdFileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$ImageInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$VideoInfo;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0wCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775880wCl {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(MediaModel mediaModel) {
        String strLJIIJ = FileAdapterUtils.LJIIJ(mediaModel);
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        String[] strArr = (String[]) new Regex(separator).split(strLJIIJ, 0).toArray(new String[0]);
        if (strArr.length >= 2) {
            return strArr[strArr.length - 2];
        }
        return "";
    }

    public static Pair LIZIZ(Context context, MediaModel mediaModel) {
        String strLJIIJ;
        if (mediaModel.getRelativePath() == null) {
            strLJIIJ = BdFileUtils.convertUriToPath(context, FileAdapterUtils.LJII(mediaModel.getFileLocalUriPath()));
        } else {
            strLJIIJ = FileAdapterUtils.LJIIJ(mediaModel);
        }
        File file = new File(strLJIIJ);
        return new Pair(Uri.fromFile(file), file.getParent());
    }

    public static AlbumInfoSet$ImageInfo LIZJ(Context context, MediaModel mediaModel) {
        AlbumInfoSet$ImageInfo albumInfoSet$ImageInfo = new AlbumInfoSet$ImageInfo();
        albumInfoSet$ImageInfo.setId((int) mediaModel.getId());
        Pair pairLIZIZ = LIZIZ(context, mediaModel);
        albumInfoSet$ImageInfo.setImagePath((Uri) pairLIZIZ.getFirst());
        albumInfoSet$ImageInfo.setDateModify(mediaModel.getModify());
        albumInfoSet$ImageInfo.setDateTaken(mediaModel.getDate());
        albumInfoSet$ImageInfo.setImageWidth(mediaModel.getHeight());
        albumInfoSet$ImageInfo.setImageHeight(mediaModel.getWidth());
        albumInfoSet$ImageInfo.setParentName(LIZ(mediaModel));
        albumInfoSet$ImageInfo.setParentPath((String) pairLIZIZ.getSecond());
        return albumInfoSet$ImageInfo;
    }

    public static AlbumInfoSet$VideoInfo LIZLLL(Context context, MediaModel mediaModel) {
        AlbumInfoSet$VideoInfo albumInfoSet$VideoInfo = new AlbumInfoSet$VideoInfo();
        albumInfoSet$VideoInfo.setId((int) mediaModel.getId());
        Pair pairLIZIZ = LIZIZ(context, mediaModel);
        albumInfoSet$VideoInfo.setVideoPath((Uri) pairLIZIZ.getFirst());
        albumInfoSet$VideoInfo.setDuration(mediaModel.getDuration());
        albumInfoSet$VideoInfo.setSize(mediaModel.getFileSize());
        albumInfoSet$VideoInfo.setDateModify(mediaModel.getModify());
        albumInfoSet$VideoInfo.setDateTaken(mediaModel.getDate());
        albumInfoSet$VideoInfo.setWidth(mediaModel.getWidth());
        albumInfoSet$VideoInfo.setHeight(mediaModel.getHeight());
        albumInfoSet$VideoInfo.setParentName(LIZ(mediaModel));
        albumInfoSet$VideoInfo.setParentPath((String) pairLIZIZ.getSecond());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(mediaModel.getWidth());
        sb.append('x');
        sb.append(mediaModel.getHeight());
        albumInfoSet$VideoInfo.setResolution(StringBuilderCache.release(sb));
        return albumInfoSet$VideoInfo;
    }
}
