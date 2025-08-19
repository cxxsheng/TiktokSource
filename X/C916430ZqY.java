package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.EpisodePreviewImage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916430ZqY {
    public static C916460Zqb LIZ(Room liveRoom) {
        EpisodePreviewImage episodePreviewImage;
        IImageModel iImageModel;
        EpisodePreviewImage episodePreviewImage2;
        IImageModel iImageModel2;
        IImageModel previewBackground;
        ImageModel imageModel;
        Intrinsics.checkNotNullParameter(liveRoom, "liveRoom");
        C916460Zqb c916460Zqb = new C916460Zqb();
        AbstractC916380ZqT abstractC916380ZqTLIZ = C916400ZqV.LIZ(liveRoom);
        if (abstractC916380ZqTLIZ != null) {
            ActivityUtil.INSTANCE.getClass();
            c916460Zqb.LIZ = LayoutInflater.from(ActivityStack.getMainActivity()).inflate(abstractC916380ZqTLIZ.LJ(), (ViewGroup) null);
        }
        EpisodeExtraInfo episodeExtraInfo = liveRoom.episodeExtra;
        if (episodeExtraInfo != null && (previewBackground = episodeExtraInfo.getPreviewBackground()) != null && (imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, previewBackground)) != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(imageModel.mUrls);
            urlModel.setUri(imageModel.getUri());
            FrescoHelper.LJIJ(urlModel, new InterfaceC916550Zqk() { // from class: X.0ZqZ
                @Override // X.InterfaceC916550Zqk
                public final void onFailure(Exception exc) {
                }

                @Override // X.InterfaceC916550Zqk
                public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                }
            });
        }
        EpisodeExtraInfo episodeExtraInfo2 = liveRoom.episodeExtra;
        if (episodeExtraInfo2 != null && (episodePreviewImage2 = episodeExtraInfo2.previewImage) != null && (iImageModel2 = episodePreviewImage2.previewImageUp) != null) {
            UrlModel urlModel2 = new UrlModel();
            urlModel2.setUrlList(iImageModel2.getUrls());
            urlModel2.setUri(iImageModel2.getUri());
            FrescoHelper.LJIJ(urlModel2, new InterfaceC916550Zqk() { // from class: X.0ZqZ
                @Override // X.InterfaceC916550Zqk
                public final void onFailure(Exception exc) {
                }

                @Override // X.InterfaceC916550Zqk
                public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                }
            });
        }
        EpisodeExtraInfo episodeExtraInfo3 = liveRoom.episodeExtra;
        if (episodeExtraInfo3 != null && (episodePreviewImage = episodeExtraInfo3.previewImage) != null && (iImageModel = episodePreviewImage.previewImageDown) != null) {
            UrlModel urlModel3 = new UrlModel();
            urlModel3.setUrlList(iImageModel.getUrls());
            urlModel3.setUri(iImageModel.getUri());
            FrescoHelper.LJIJ(urlModel3, new InterfaceC916550Zqk() { // from class: X.0ZqZ
                @Override // X.InterfaceC916550Zqk
                public final void onFailure(Exception exc) {
                }

                @Override // X.InterfaceC916550Zqk
                public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                }
            });
        }
        return c916460Zqb;
    }
}
