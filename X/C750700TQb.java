package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750700TQb {
    public static final void LIZIZ(VideoPublishEditModel videoPublishEditModel, InterfaceC750720TQd listener) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String str = videoPublishEditModel.multiEditVideoRecordData.coverImagePath;
        if (FileUtils.LIZJ(str)) {
            listener.LIZIZ(C428630Gkc.LIZ(str));
            return;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMultiVideoEditWithPhotoCover failed, reason: coverPath not exists ");
        sb.append(videoPublishEditModel.multiEditVideoRecordData);
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
        listener.onGetVideoCoverFailed(-1);
    }

    public static final void LIZLLL(VideoPublishEditModel videoPublishEditModel, InterfaceC750720TQd listener) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String coverPath = videoPublishEditModel.getVideoImageMixFastImportData().getCoverPath();
        if (FileUtils.LIZJ(coverPath)) {
            listener.LIZIZ(C428630Gkc.LIZ(coverPath));
            return;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadVideoImageMixImportCover failed, reason: coverPath not exists ");
        sb.append(videoPublishEditModel.getVideoImageMixFastImportData());
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
        listener.onGetVideoCoverFailed(-1);
    }

    public static final void LIZJ(VideoPublishEditModel videoPublishEditModel, InterfaceC750720TQd listener) {
        ArrayList<String> arrayList;
        ArrayList<MvSourceItemInfo> arrayList2;
        MvSourceItemInfo mvSourceItemInfo;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String photoPath = videoPublishEditModel.mvCreateVideoData.videoCoverImgPath;
        if (!FileUtils.LIZJ(photoPath)) {
            MvCreateVideoData mvCreateVideoData = videoPublishEditModel.mvCreateVideoData;
            if (mvCreateVideoData != null && (arrayList2 = mvCreateVideoData.sourceItemList) != null && (mvSourceItemInfo = (MvSourceItemInfo) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2)) != null) {
                photoPath = mvSourceItemInfo.getPhotoPath();
            } else {
                photoPath = null;
            }
            if (!FileUtils.LIZJ(photoPath)) {
                MvCreateVideoData mvCreateVideoData2 = videoPublishEditModel.mvCreateVideoData;
                if (mvCreateVideoData2 != null && (arrayList = mvCreateVideoData2.selectMediaList) != null) {
                    photoPath = (String) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                } else {
                    photoPath = null;
                }
            }
        }
        if (FileUtils.LIZJ(photoPath)) {
            listener.LIZIZ(C428630Gkc.LIZ(photoPath));
            return;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMvThemeCover failed, reason: coverPath not exists ");
        sb.append(videoPublishEditModel.mvCreateVideoData);
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
        listener.onGetVideoCoverFailed(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x02a5  */
    /* JADX WARN: Type inference failed for: r0v86, types: [X.0TQc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(final com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r10, final X.InterfaceC750720TQd r11, boolean r12, androidx.fragment.app.FragmentActivity r13) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C750700TQb.LIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, X.0TQd, boolean, androidx.fragment.app.FragmentActivity):void");
    }
}
