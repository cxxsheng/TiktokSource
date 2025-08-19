package X;

import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.ChapterSynchronousExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterConfigSettings;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.VideoSmartChapterType;

/* renamed from: X.0zNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898070zNq {
    public static final /* synthetic */ int LIZ = 0;

    public static VideoSmartChapterType LIZ(IChapterEditData iChapterEditData) {
        long videoDurationMS;
        boolean z;
        if (iChapterEditData != null) {
            videoDurationMS = iChapterEditData.getVideoDurationMS();
        } else {
            videoDurationMS = 0;
        }
        if (60000 <= videoDurationMS && videoDurationMS <= 180000) {
            z = true;
        } else {
            z = false;
        }
        boolean zBooleanValue = ((Boolean) ChapterSynchronousExperiment.LIZJ.getValue()).booleanValue();
        if (z) {
            if (zBooleanValue) {
                if (SmartChapterConfigSettings.LIZ()) {
                    if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig().enablePreUploadByUser()) {
                        return VideoSmartChapterType.Sync;
                    }
                    return VideoSmartChapterType.Async;
                }
                return VideoSmartChapterType.Sync;
            }
            if (SmartChapterConfigSettings.LIZ()) {
                return VideoSmartChapterType.Invalid;
            }
            return VideoSmartChapterType.Manual;
        }
        if (SmartChapterConfigSettings.LIZ()) {
            if (!LIZIZ(iChapterEditData, SmartChapterConfigSettings.LIZIZ().LJ(), Long.MAX_VALUE) && !LIZIZ(iChapterEditData, Long.MIN_VALUE, SmartChapterConfigSettings.LIZIZ().LJI())) {
                if (SmartChapterExperiment.LIZ() && LIZIZ(iChapterEditData, SmartChapterConfigSettings.LIZIZ().LJI(), SmartChapterConfigSettings.LIZIZ().LJFF()) && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig().enablePreUploadByUser()) {
                    return VideoSmartChapterType.Sync;
                }
                return VideoSmartChapterType.Async;
            }
            return VideoSmartChapterType.Invalid;
        }
        if (SmartChapterExperiment.LIZ() && LIZIZ(iChapterEditData, SmartChapterConfigSettings.LIZIZ().LJI(), SmartChapterConfigSettings.LIZIZ().LJFF())) {
            return VideoSmartChapterType.Sync;
        }
        return VideoSmartChapterType.Manual;
    }

    public static boolean LIZIZ(IChapterEditData iChapterEditData, long j, long j2) {
        long videoDurationMS;
        if (iChapterEditData != null) {
            videoDurationMS = iChapterEditData.getVideoDurationMS();
        } else {
            videoDurationMS = 0;
        }
        if (videoDurationMS <= 0 || videoDurationMS < j || videoDurationMS > j2) {
            return false;
        }
        return true;
    }
}
