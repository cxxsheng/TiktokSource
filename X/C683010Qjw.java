package X;

import Y.ACallableS396S0100000_9;
import Y.ACallableS5S1100000_9;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEMediaParser;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qjw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683010Qjw {
    public static final void LIZ(String str) {
        if (!new File(str).exists()) {
            new File(str).mkdirs();
        }
    }

    public static final boolean LIZLLL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C2268221DjV.LIZ().LJJJJLL().LIZ();
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(path);
        if (videoFileInfo != null && videoFileInfo.duration >= 1000) {
            return false;
        }
        return true;
    }

    public static final Bitmap LIZJ(String path, boolean z) {
        int i;
        int height;
        Intrinsics.checkNotNullParameter(path, "path");
        if (SettingsManager.getInstance().getBooleanValue("enable_1080p_photo_mv", false)) {
            i = 1080;
            height = 1920;
        } else {
            i = OpenOptimizeTakePhotoMaxW.OPTION_W;
            height = OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        if (z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!TextUtils.isEmpty(path)) {
                Bitmap bitmapLJIIJJI = FileMetaInfoQueryManager.LJIIJJI(path);
                if (bitmapLJIIJJI == null) {
                    return null;
                }
                height = (int) (bitmapLJIIJJI.getHeight() * (i / bitmapLJIIJJI.getWidth()));
                if (!bitmapLJIIJJI.isRecycled()) {
                    bitmapLJIIJJI.recycle();
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sy888 getBitmapFromVideo ensureRatio = ");
                sb.append(z);
                sb.append(" get video WH time = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
            }
        }
        VEMediaParser vEMediaParser = new VEMediaParser();
        vEMediaParser.init(path);
        Bitmap videoFrame = vEMediaParser.getVideoFrame(0, i, height, true);
        vEMediaParser.release();
        return videoFrame;
    }

    public static final MediaModel LJI(String str, String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmapLIZJ = LIZJ(filePath, true);
        if (bitmapLIZJ != null) {
            C0SDR c0sdr = C0SDR.LIZ;
            String strLIZJ = C0SDR.LIZJ(str);
            if (C542850LAq.LJIIJ(100, Bitmap.CompressFormat.JPEG, bitmapLIZJ, new File(strLIZJ))) {
                MediaModel mediaModel = new MediaModel(-1L);
                mediaModel.setFileLocalUriPath(strLIZJ);
                mediaModel.setWidth(bitmapLIZJ.getWidth());
                mediaModel.setHeight(bitmapLIZJ.getHeight());
                mediaModel.setThumbnail(strLIZJ);
                mediaModel.setMimeType(null);
                mediaModel.setType(1);
                if (!bitmapLIZJ.isRecycled()) {
                    bitmapLIZJ.recycle();
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sy888 video2Image time = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
                return mediaModel;
            }
        }
        return null;
    }

    public static final void LJFF(final List mediaList, final Function0 failedAction, final Function1 successAction) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        Intrinsics.checkNotNullParameter(failedAction, "failedAction");
        Task.callInBackground(new ACallableS396S0100000_9(mediaList, (List<? extends MediaModel>) 28)).continueWith(new Continuation() { // from class: X.02eA
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (((ArrayList) task.getResult()).size() == mediaList.size()) {
                    Function1<ArrayList<MediaModel>, Unit> function1 = successAction;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    function1.invoke(result);
                } else {
                    failedAction.invoke();
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static final void LJ(final List mediaList, final Function0 failedAction, final Function1 successAction) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        Intrinsics.checkNotNullParameter(failedAction, "failedAction");
        StringBuilder sb = StringBuilderCache.get();
        String strLJFF = C2268221DjV.LIZ().LJLJL().LIZJ().LJFF();
        LIZ(strLJFF);
        sb.append(strLJFF);
        sb.append(File.separator);
        Task.callInBackground(new ACallableS5S1100000_9(mediaList, StringBuilderCache.release(sb), 3)).continueWith(new Continuation() { // from class: X.02e9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (((ArrayList) task.getResult()).size() == mediaList.size()) {
                    Function1<ArrayList<MediaModel>, Unit> function1 = successAction;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    function1.invoke(result);
                } else {
                    failedAction.invoke();
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static final MediaModel LIZIZ(MediaModel mediaModel, String imagePath, File file, Bitmap bitmap) {
        String outMimeType;
        MediaModel mediaModel2 = new MediaModel(mediaModel.getId());
        mediaModel2.setDuration(PageSessionHandleDelay.DEFAULT);
        mediaModel2.setFileLocalUriPath(imagePath);
        mediaModel2.setFileSize(file.length());
        mediaModel2.setType(1);
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        if (!FileUtils.LIZJ(imagePath)) {
            outMimeType = "";
        } else {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imagePath, options);
            outMimeType = options.outMimeType;
            Intrinsics.checkNotNullExpressionValue(outMimeType, "outMimeType");
        }
        mediaModel2.setMimeType(outMimeType);
        mediaModel2.setWidth(bitmap.getWidth());
        mediaModel2.setHeight(bitmap.getHeight());
        mediaModel2.setThumbnail(imagePath);
        mediaModel2.setDate(mediaModel.getDate());
        mediaModel2.setRelativePath(mediaModel.getRelativePath());
        mediaModel2.setLatitude(mediaModel.getLatitude());
        mediaModel2.setLongitude(mediaModel.getLongitude());
        mediaModel2.setModify(mediaModel.getModify());
        mediaModel2.setStartTime(mediaModel.getStartTime());
        mediaModel2.setEndTime(mediaModel.getEndTime());
        mediaModel2.setExtra(mediaModel.getExtra());
        mediaModel2.setSpeed(mediaModel.getSpeed());
        return mediaModel2;
    }
}
