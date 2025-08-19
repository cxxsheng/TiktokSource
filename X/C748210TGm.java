package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.PublishImageModel;
import com.ss.android.ugc.aweme.shortvideo.model.SlidesClipInfo;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.MaterialUploadEmptyCheck;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748210TGm {
    public static final void LIZ(VideoCreation videoCreation, CreationData creationData, C748150TGg c748150TGg) {
        InfiniPackData infiniPackDataLIZLLL;
        Intrinsics.checkNotNullParameter(videoCreation, "videoCreation");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceFirstImage:uploadResult=");
        sb.append(c748150TGg);
        ToolsLogUtil.e(c0ghi, StringBuilderCache.release(sb));
        if (c748150TGg == null || (infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationData)) == null) {
            return;
        }
        Iterator<InfiniPackData> it = creationData.getEditorData().getPackData().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (TextUtils.equals(it.next().getUuid(), infiniPackDataLIZLLL.getUuid())) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) creationData.getEditorData().getPackData());
        if (i >= 0 && objFirstOrNull != null) {
            if (i < videoCreation.imageGroupModel.size()) {
                PublishImageModel publishImageModel = videoCreation.imageGroupModel.get(i);
                String uuid = publishImageModel.getUuid();
                String strLJ = CoverExtKt.LJ(creationData);
                if (strLJ == null) {
                    strLJ = "";
                }
                int i2 = c748150TGg.LIZIZ;
                int i3 = c748150TGg.LIZJ;
                String strLJ2 = CoverExtKt.LJ(creationData);
                if (strLJ2 == null) {
                    strLJ2 = "";
                }
                PublishImageModel publishImageModel2 = new PublishImageModel(uuid, strLJ, i3, i2, strLJ2);
                publishImageModel2.setUri(c748150TGg.LIZ);
                publishImageModel2.setVideoId(null);
                publishImageModel2.setImageStickerId(publishImageModel.getImageStickerId());
                publishImageModel2.setReadText(publishImageModel.getReadText());
                publishImageModel2.setImageTemplateId(publishImageModel.getImageTemplateId());
                publishImageModel2.setTemplateType(publishImageModel.getTemplateType());
                publishImageModel2.setImageCoverItem(Boolean.TRUE);
                publishImageModel2.setClipType(publishImageModel.getClipType());
                publishImageModel2.setLivePhotoType(publishImageModel.getLivePhotoType());
                MaterialUploadEmptyCheck.LIZ("ReplaceFirstImage", publishImageModel2.getUri());
                videoCreation.imageGroupModel.set(i, publishImageModel2);
                return;
            }
            if (videoCreation.slidesModel.getClips() == null) {
                return;
            }
            List<SlidesClipInfo> clips = videoCreation.slidesModel.getClips();
            Intrinsics.checkNotNull(clips);
            if (i >= clips.size()) {
                return;
            }
            List<SlidesClipInfo> clips2 = videoCreation.slidesModel.getClips();
            Intrinsics.checkNotNull(clips2);
            SlidesClipInfo slidesClipInfo = clips2.get(i);
            SlidesClipInfo slidesClipInfo2 = new SlidesClipInfo(slidesClipInfo.getUuid(), null, null, c748150TGg.LIZ, Integer.valueOf(c748150TGg.LIZJ), Integer.valueOf(c748150TGg.LIZIZ), Boolean.TRUE, Float.valueOf(0.0f), 2, null, null, null, null, null, null);
            slidesClipInfo2.setVideoId(null);
            slidesClipInfo2.setReadText(slidesClipInfo.getReadText());
            slidesClipInfo2.setImageStickerId(slidesClipInfo.getImageStickerId());
            slidesClipInfo2.setImageTemplateId(slidesClipInfo.getImageTemplateId());
            slidesClipInfo2.setTemplateType(slidesClipInfo.getTemplateType());
            slidesClipInfo2.setLivePhotoType(slidesClipInfo.getLivePhotoType());
            MaterialUploadEmptyCheck.LIZ("ReplaceFirstSlides", slidesClipInfo2.getImageUri());
            List<SlidesClipInfo> clips3 = videoCreation.slidesModel.getClips();
            Intrinsics.checkNotNull(clips3);
            List<SlidesClipInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) clips3);
            mutableList.set(i, slidesClipInfo2);
            videoCreation.slidesModel.setClips(mutableList);
        }
    }
}
