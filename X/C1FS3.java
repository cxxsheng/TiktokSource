package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FS3, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FS3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final VideoPublishEditModel model, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(model, "model");
        LIZ(builder, new C1FS5() { // from class: X.0QbZ
            @Override // X.C1FS5
            public final int LIZ() {
                return MobUtilsKt.LJJJJLL(model);
            }

            @Override // X.C1FS5
            public final String getContentSource() {
                EditReportModel editReportModel = model.getEditReportModel();
                if (editReportModel != null) {
                    return editReportModel.getContentSource();
                }
                return null;
            }

            @Override // X.C1FS5
            public final String getContentType() {
                EditReportModel editReportModel = model.getEditReportModel();
                if (editReportModel != null) {
                    return editReportModel.getContentType();
                }
                return null;
            }

            @Override // X.C1FS5
            public final String getCreationId() {
                return model.getEditContextModel().getCreationId();
            }

            @Override // X.C1FS5
            public final String getEnterFrom() {
                return model.getEditReportModel().getEnterFrom();
            }

            @Override // X.C1FS5
            public final String getShootWay() {
                EditReportModel editReportModel = model.getEditReportModel();
                if (editReportModel != null) {
                    return editReportModel.getShootWay();
                }
                return null;
            }
        });
    }

    public static void LIZJ(final CreationData data, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(data, "data");
        LIZ(builder, new C1FS5() { // from class: X.0QbY
            @Override // X.C1FS5
            public final int LIZ() {
                return MobUtilsKt.LJJJJZ(data);
            }

            @Override // X.C1FS5
            public final String getContentSource() {
                return data.getEditReportModel().getContentSource();
            }

            @Override // X.C1FS5
            public final String getContentType() {
                return data.getEditReportModel().getContentType();
            }

            @Override // X.C1FS5
            public final String getCreationId() {
                return data.getEditContextModel().getCreationId();
            }

            @Override // X.C1FS5
            public final String getEnterFrom() {
                return data.getEditReportModel().getEnterFrom();
            }

            @Override // X.C1FS5
            public final String getShootWay() {
                return data.getEditReportModel().getShootWay();
            }
        });
    }

    public static EventMapBuilder LJ(final VideoPublishEditModel model, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(model, "model");
        LIZLLL(builder, new C1FS4() { // from class: X.0T65
            @Override // X.C1FS4
            public final String Lh() {
                return model.propZipSize;
            }

            @Override // X.C1FS4
            public final String Nh() {
                return model.getAutoEnhanceTypeMob();
            }

            @Override // X.C1FS4
            public final String Oh() {
                return BeautyInfoBuriedPoint.LJFF();
            }

            @Override // X.C1FS4
            public final String getEffectList() {
                return model.getEditEffectList();
            }

            @Override // X.C1FS4
            public final String getInfoStickerList() {
                return model.getInfoStickerList();
            }

            @Override // X.C1FS4
            public final String mf() {
                return model.propProvider;
            }

            @Override // X.C1FS4
            public final String Kh() {
                return model.getEditReportModel().getPropListId();
            }

            @Override // X.C1FS4
            public final String Mh() {
                return VideoPublishEditModel.translateNullFilter(model.mCurFilterIds);
            }

            @Override // X.C1FS4
            public final int Ph() {
                return model.getBeautyModel().getUseBeauty();
            }

            @Override // X.C1FS4
            public final String getMusicId() {
                AVMusic aVMusic = C701690RXo.LJ().LIZ;
                if (aVMusic != null) {
                    return aVMusic.getMusicId();
                }
                return null;
            }
        });
        return builder;
    }

    public static EventMapBuilder LJFF(final CreationData data, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(data, "data");
        LIZLLL(builder, new C1FS4() { // from class: X.0T66
            @Override // X.C1FS4
            public final String Kh() {
                return "";
            }

            @Override // X.C1FS4
            public final String Lh() {
                return "";
            }

            @Override // X.C1FS4
            public final String Mh() {
                return "";
            }

            @Override // X.C1FS4
            public final String Nh() {
                return "";
            }

            @Override // X.C1FS4
            public final String Oh() {
                return "";
            }

            @Override // X.C1FS4
            public final int Ph() {
                return 0;
            }

            @Override // X.C1FS4
            public final String getEffectList() {
                return "";
            }

            @Override // X.C1FS4
            public final String getInfoStickerList() {
                return "";
            }

            @Override // X.C1FS4
            public final String mf() {
                return "";
            }

            @Override // X.C1FS4
            public final String getMusicId() {
                return data.getEditorData().getAudioData().getMusicId();
            }
        });
        return builder;
    }

    public static EventMapBuilder LIZ(EventMapBuilder eventMapBuilder, C1FS5 c1fs5) {
        eventMapBuilder.appendParam("creation_id", c1fs5.getCreationId());
        eventMapBuilder.appendParam("enter_from", c1fs5.getEnterFrom());
        eventMapBuilder.appendParam("is_multi_content", c1fs5.LIZ());
        eventMapBuilder.appendParam("content_source", c1fs5.getContentSource());
        eventMapBuilder.appendParam("content_type", c1fs5.getContentType());
        eventMapBuilder.appendParam("shoot_way", c1fs5.getShootWay());
        return eventMapBuilder;
    }

    public static EventMapBuilder LIZLLL(EventMapBuilder eventMapBuilder, C1FS4 c1fs4) {
        eventMapBuilder.appendParam("prop_list", c1fs4.Kh());
        eventMapBuilder.appendParam("filter_id_list", c1fs4.Mh());
        eventMapBuilder.appendParam("music_id", c1fs4.getMusicId());
        eventMapBuilder.appendParam("is_quality_improve", c1fs4.Nh());
        eventMapBuilder.appendParam("beautify_used", c1fs4.Ph());
        eventMapBuilder.appendParam("beautify_info", c1fs4.Oh());
        eventMapBuilder.appendParam("info_sticker_list", c1fs4.getInfoStickerList());
        eventMapBuilder.appendParam("effect_list", c1fs4.getEffectList());
        eventMapBuilder.appendParam("effect_provider", c1fs4.mf());
        eventMapBuilder.appendParam("zip_size", c1fs4.Lh());
        return eventMapBuilder;
    }
}
