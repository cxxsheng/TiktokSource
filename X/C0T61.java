package X;

import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$1;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$2;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$3;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$4;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$5;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$6;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T61, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T61 {
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$1] */
    public static final TrackExtKt$asTrackingContext$1 LIZIZ(final ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        return new TrackingContext() { // from class: com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$1
            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public boolean isNewStory() {
                return TrackingContext.DefaultImpls.isNewStory(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public boolean isSocialCamera() {
                return TrackingContext.DefaultImpls.isSocialCamera(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public String shootWay() {
                return TrackingContext.DefaultImpls.shootWay(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public BizData getBizData() {
                Creation creation = shortVideoContext.U6;
                if (creation != null) {
                    return creation.getBizData();
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public FeatureConfig getFeatureConfig() {
                Creation creation = shortVideoContext.U6;
                if (creation != null) {
                    return creation.getFeatureConfig();
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public Map<String, Map<String, String>> getPresetTrackParams() {
                EditReportModel editReportModel = shortVideoContext.getEditReportModel();
                if (editReportModel != null) {
                    return editReportModel.getPresetTrackParamsForEvents();
                }
                return null;
            }
        };
    }

    public static final TrackExtKt$asTrackingContext$2 LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return new TrackExtKt$asTrackingContext$2(creationData);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$3] */
    public static final TrackExtKt$asTrackingContext$3 LIZLLL(final InterfaceC1826950xX8 interfaceC1826950xX8) {
        Intrinsics.checkNotNullParameter(interfaceC1826950xX8, "<this>");
        return new TrackingContext() { // from class: com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$3
            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public BizData getBizData() {
                return TrackingContext.DefaultImpls.getBizData(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public Map<String, Map<String, String>> getPresetTrackParams() {
                return interfaceC1826950xX8.LJLJLJ();
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public boolean isNewStory() {
                return TrackingContext.DefaultImpls.isNewStory(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public boolean isSocialCamera() {
                return TrackingContext.DefaultImpls.isSocialCamera(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public String shootWay() {
                return TrackingContext.DefaultImpls.shootWay(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public FeatureConfig getFeatureConfig() {
                Creation creation;
                ShortVideoContext shortVideoContextLIZ = interfaceC1826950xX8.LIZ();
                if (shortVideoContextLIZ != null && (creation = shortVideoContextLIZ.U6) != null) {
                    return creation.getFeatureConfig();
                }
                return null;
            }
        };
    }

    public static final TrackExtKt$asTrackingContext$4 LJ(IEditDataDelegate iEditDataDelegate) {
        Intrinsics.checkNotNullParameter(iEditDataDelegate, "<this>");
        return new TrackExtKt$asTrackingContext$4(iEditDataDelegate);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$5] */
    public static final TrackExtKt$asTrackingContext$5 LJFF(final InterfaceC744940T3x interfaceC744940T3x) {
        Intrinsics.checkNotNullParameter(interfaceC744940T3x, "<this>");
        return new TrackingContext() { // from class: com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$5
            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public BizData getBizData() {
                return TrackingContext.DefaultImpls.getBizData(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public FeatureConfig getFeatureConfig() {
                return interfaceC744940T3x.getFeatureConfig();
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public boolean isSocialCamera() {
                return TrackingContext.DefaultImpls.isSocialCamera(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public String shootWay() {
                return TrackingContext.DefaultImpls.shootWay(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public Map<String, Map<String, String>> getPresetTrackParams() {
                return interfaceC744940T3x.getEditReportModel().getPresetTrackParamsForEvents();
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public boolean isNewStory() {
                return Intrinsics.areEqual(interfaceC744940T3x.getQuickStoryModel().is24Story(), Boolean.TRUE);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$6] */
    public static final TrackExtKt$asTrackingContext$6 LJI(final VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return new TrackingContext() { // from class: com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$6
            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public BizData getBizData() {
                return TrackingContext.DefaultImpls.getBizData(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public boolean isSocialCamera() {
                return TrackingContext.DefaultImpls.isSocialCamera(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public String shootWay() {
                return TrackingContext.DefaultImpls.shootWay(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public FeatureConfig getFeatureConfig() {
                Creation composerCreationData = videoPublishEditModel.getComposerCreationData();
                if (composerCreationData != null) {
                    return composerCreationData.getFeatureConfig();
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public Map<String, Map<String, String>> getPresetTrackParams() {
                return videoPublishEditModel.getEditReportModel().getPresetTrackParamsForEvents();
            }

            @Override // com.ss.android.ugc.aweme.services.composer.track.TrackingContext
            public boolean isNewStory() {
                QuickStoryModel quickStoryModel = videoPublishEditModel.getQuickStoryModel();
                if (quickStoryModel != null) {
                    return Intrinsics.areEqual(quickStoryModel.is24Story(), Boolean.TRUE);
                }
                return false;
            }
        };
    }

    public static final TrackingContext LIZ(BaseShortVideoContext baseShortVideoContext) {
        VideoPublishEditModel videoPublishEditModel;
        CreationData creationData;
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        if ((baseShortVideoContext instanceof CreationData) && (creationData = (CreationData) baseShortVideoContext) != null) {
            return LIZJ(creationData);
        }
        if (!(baseShortVideoContext instanceof VideoPublishEditModel) || (videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext) == null) {
            return null;
        }
        return LJI(videoPublishEditModel);
    }
}
