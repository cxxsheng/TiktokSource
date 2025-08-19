package X;

import Y.ACallableS5S1100000_9;
import android.app.Application;
import android.graphics.BitmapFactory;
import android.net.Uri;
import bolts.Continuation;
import bolts.Task;
import bytedance.util.BdFileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429360Gln {
    public static final boolean LIZLLL(MediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(mediaModel, "<this>");
        if (mediaModel.isVideoType() && mediaModel.getDuration() >= 1000) {
            return true;
        }
        return false;
    }

    public static final void LIZ(MediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        new BitmapFactory.Options();
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        if (applicationLIZIZ == null) {
            ToolsLogUtil.e(C418110GKw.LIZIZ, "cutImage() CameraClient.getApplication() is null");
            return;
        }
        if (BdFileUtils.convertUriToPath(applicationLIZIZ, Uri.parse(mediaModel.getFileLocalUriPath())) == null) {
            C418110GKw c418110GKw = C418110GKw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cutImage() absPath is null ");
            sb.append(mediaModel.getFileLocalUriPath());
            ToolsLogUtil.e(c418110GKw, StringBuilderCache.release(sb));
        }
    }

    public static final void LIZJ(String str) {
        if (FileAdapterUtils.LJIJ(str, false)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            new BitmapFactory.Options();
            String strConvertUriToPath = BdFileUtils.convertUriToPath(C2268221DjV.LIZIZ(), Uri.parse(str));
            if (strConvertUriToPath != null && strConvertUriToPath.length() != 0) {
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sy888 cutImageIfNeed per image time = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
                return;
            }
            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sy888 cutImageIfNeed path = ");
            sb2.append(str);
            sb2.append('}');
            ToolsLogUtil.d(c1776250wDM2, StringBuilderCache.release(sb2));
        }
    }

    public static final MediaModel LJ(MediaModel mediaModel, String str) {
        if (!FileAdapterUtils.LJIJ(mediaModel.getFileLocalUriPath(), false)) {
            String fileLocalUriPath = mediaModel.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
            if (C683010Qjw.LIZLLL(fileLocalUriPath)) {
                String fileLocalUriPath2 = mediaModel.getFileLocalUriPath();
                Intrinsics.checkNotNullExpressionValue(fileLocalUriPath2, "getFileLocalUriPath(...)");
                MediaModel mediaModelLJI = C683010Qjw.LJI(str, fileLocalUriPath2);
                if (mediaModelLJI != null) {
                    return mediaModelLJI;
                }
            }
        }
        return mediaModel;
    }

    public static final void LIZIZ(String str, final List list, final Function0 failAction, final Function1 successAction) {
        Intrinsics.checkNotNullParameter(successAction, "successAction");
        Intrinsics.checkNotNullParameter(failAction, "failAction");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task.callInBackground(new ACallableS5S1100000_9(list, str, 2)).continueWith(new Continuation() { // from class: X.02e6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                Integer numValueOf;
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sy888 cutImageIfNeed all images total times = ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
                ArrayList arrayList = (ArrayList) task.getResult();
                Integer numValueOf2 = null;
                if (arrayList != null) {
                    numValueOf = Integer.valueOf(arrayList.size());
                } else {
                    numValueOf = null;
                }
                List<MediaModel> list2 = list;
                if (list2 != null) {
                    numValueOf2 = Integer.valueOf(list2.size());
                }
                if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                    Function1<ArrayList<MediaModel>, Unit> function1 = successAction;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    function1.invoke(result);
                } else {
                    failAction.invoke();
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
