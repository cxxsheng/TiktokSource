package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0TKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749220TKj {
    public static final /* synthetic */ int LIZ = 0;

    public static CommentVideoModel LIZ(PublishModel publishModel) {
        ICommentService iCommentService = (ICommentService) ServiceManager.get().getService(ICommentService.class);
        if (iCommentService != null) {
            return iCommentService.getCommentVideoModel(publishModel);
        }
        return null;
    }

    public static boolean LIZJ(PublishModel publishModel) {
        ICommentService iCommentService = (ICommentService) ServiceManager.get().getService(ICommentService.class);
        if (iCommentService != null) {
            return iCommentService.isPublishInCommentPanel(publishModel);
        }
        return false;
    }

    public static String LIZIZ(PublishModel publishModel) {
        BaseShortVideoContext editModel;
        Object next;
        String curCoverPath;
        InfiniPackStickerData stickerData;
        GrootStickerModel grootStickerModel;
        String videoCoverPath = null;
        if (publishModel != null) {
            editModel = publishModel.getEditModel();
        } else {
            editModel = null;
        }
        if (editModel instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) editModel;
            GrootStickerModel grootStickerModel2 = videoPublishEditModel.grootStickerModel;
            if (grootStickerModel2 != null) {
                videoCoverPath = grootStickerModel2.getCurCoverPath();
            }
            String videoCoverPath2 = videoPublishEditModel.getVideoCoverPath();
            if (!TextUtils.isEmpty(videoCoverPath)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(videoCoverPath);
                return StringBuilderCache.release(sb);
            }
            if (!TextUtils.isEmpty(videoCoverPath2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("file://");
                sb2.append(videoCoverPath2);
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("file://");
            sb3.append(publishModel.getVideoCoverPath());
            return StringBuilderCache.release(sb3);
        }
        if (editModel instanceof CreationData) {
            CreationData creationData = (CreationData) editModel;
            Iterator<T> it = creationData.getEditorData().getPackData().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InfiniPackData) next).getStickerData().getGrootStickerModel() != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InfiniPackData infiniPackData = (InfiniPackData) next;
            if (infiniPackData != null && (stickerData = infiniPackData.getStickerData()) != null && (grootStickerModel = stickerData.getGrootStickerModel()) != null) {
                curCoverPath = grootStickerModel.getCurCoverPath();
            } else {
                curCoverPath = null;
            }
            String coverImagePath = creationData.getPublishModel().getCoverImagePath();
            if (coverImagePath != null && coverImagePath.length() > 0) {
                videoCoverPath = coverImagePath;
            } else {
                InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                if (infiniPackData2 != null) {
                    videoCoverPath = infiniPackData2.getCoverUrl();
                }
            }
            if (!TextUtils.isEmpty(curCoverPath)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("file://");
                sb4.append(curCoverPath);
                return StringBuilderCache.release(sb4);
            }
            if (!TextUtils.isEmpty(videoCoverPath)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("file://");
                sb5.append(videoCoverPath);
                return StringBuilderCache.release(sb5);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("file://");
            sb6.append(publishModel.getVideoCoverPath());
            return StringBuilderCache.release(sb6);
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("file://");
        if (publishModel != null) {
            videoCoverPath = publishModel.getVideoCoverPath();
        }
        sb7.append(videoCoverPath);
        return StringBuilderCache.release(sb7);
    }
}
