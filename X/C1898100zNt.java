package X;

import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.ugc.aweme.creative.ChapterDetail;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898100zNt {
    public static final float LIZ(ChapterDetail chapterDetail, IChapterEditData chapterEditData) {
        Intrinsics.checkNotNullParameter(chapterDetail, "<this>");
        Intrinsics.checkNotNullParameter(chapterEditData, "chapterEditData");
        long videoDurationMS = chapterEditData.getVideoDurationMS();
        if (videoDurationMS == 0) {
            return 0.0f;
        }
        return chapterDetail.getTimestamp() / videoDurationMS;
    }
}
