package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RML, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RML {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(VideoPublishEditModel videoPublishEditModel, String str) {
        String str2;
        String str3;
        if (videoPublishEditModel == null) {
            return;
        }
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null) {
            str2 = aVMusic.path;
        } else {
            str2 = null;
        }
        C721060SAb.LIZ(C701690RXo.LJ().LIZ, str2);
        videoPublishEditModel.getVideoLength();
        AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
        if (aVMusic2 != null) {
            aVMusic2.getChorus();
        }
        Pair pairLIZ = C639020OvB.LIZ(Long.valueOf(videoPublishEditModel.mMusicStart));
        boolean zBooleanValue = ((Boolean) pairLIZ.getFirst()).booleanValue();
        Object second = pairLIZ.getSecond();
        Pair[] pairArr = new Pair[12];
        pairArr[0] = TuplesKt.to("enter_from", "video_edit_page");
        pairArr[1] = TuplesKt.to("enter_method", "click_outer_cross");
        pairArr[2] = TuplesKt.to("content_source", VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel));
        pairArr[3] = TuplesKt.to("content_type", VideoPublishEditModelExtKt.LJIL(videoPublishEditModel));
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        String str4 = "";
        if (creationId == null) {
            creationId = "";
        }
        pairArr[4] = TuplesKt.to("creation_id", creationId);
        pairArr[5] = TuplesKt.to("mix_type", "none");
        if (str == null) {
            str = "";
        }
        pairArr[6] = TuplesKt.to("music_id", str);
        String stickers = videoPublishEditModel.getStickers();
        if (stickers == null) {
            stickers = "";
        }
        pairArr[7] = TuplesKt.to("prop_id", stickers);
        String shootWay = videoPublishEditModel.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        pairArr[8] = TuplesKt.to("shoot_way", shootWay);
        pairArr[9] = TuplesKt.to("photo_source", videoPublishEditModel.getEditReportModel().getPhotoSource());
        String selectedFrom = videoPublishEditModel.getEditMusicModel().getSelectedFrom();
        if (selectedFrom != null) {
            str4 = selectedFrom;
        }
        pairArr[10] = TuplesKt.to("music_selected_from", str4);
        if (zBooleanValue) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[11] = TuplesKt.to("is_chorus", str3);
        final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (videoPublishEditModel.getEditMusicModel().getMMusicRecType() > -1) {
            mapMutableMapOf.put("music_rec_type", String.valueOf(videoPublishEditModel.getEditMusicModel().getMMusicRecType()));
        }
        if (zBooleanValue) {
            mapMutableMapOf.put("chorus_start_prob", String.valueOf(second));
        }
        CreativeMonitorExperiment.LJII("unselect_music", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.familiar.FamiliarAvMob$mobEditPageUnSelectMusic$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(mapMutableMapOf);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(ShortVideoContext shortVideoContext, String str, String str2) {
        String str3;
        String str4;
        String contentSource;
        String contentType;
        String str5;
        if (shortVideoContext == null) {
            return;
        }
        if (shortVideoContext.f7) {
            shortVideoContext.f7 = false;
            str3 = "prop_page";
        } else {
            str3 = "video_shoot_page";
        }
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null) {
            str4 = aVMusic.path;
        } else {
            str4 = null;
        }
        C721060SAb.LIZ(C701690RXo.LJ().LIZ, str4);
        AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
        if (aVMusic2 != null) {
            aVMusic2.getChorus();
        }
        Long lValueOf = Long.valueOf(shortVideoContext.b.LJ());
        AVMusic aVMusic3 = C701690RXo.LJ().LIZ;
        if (aVMusic3 != null) {
            aVMusic3.getPreviewStartTime();
        }
        Pair pairLIZ = C639020OvB.LIZ(lValueOf);
        boolean zBooleanValue = ((Boolean) pairLIZ.getFirst()).booleanValue();
        Object second = pairLIZ.getSecond();
        Pair[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("enter_from", str3);
        pairArr[1] = TuplesKt.to("enter_method", "click_outer_cross");
        pairArr[2] = TuplesKt.to("creation_id", shortVideoContext.F);
        pairArr[3] = TuplesKt.to("mix_type", "none");
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        String str6 = "";
        if (editReportModel == null || (contentSource = editReportModel.getContentSource()) == null) {
            contentSource = "";
        }
        pairArr[4] = TuplesKt.to("content_source", contentSource);
        EditReportModel editReportModel2 = shortVideoContext.getEditReportModel();
        if (editReportModel2 == null || (contentType = editReportModel2.getContentType()) == null) {
            contentType = "";
        }
        pairArr[5] = TuplesKt.to("content_type", contentType);
        if (str == null) {
            str = "";
        }
        pairArr[6] = TuplesKt.to("music_id", str);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[7] = TuplesKt.to("prop_id", str2);
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        if (shootWay != null) {
            str6 = shootWay;
        }
        pairArr[8] = TuplesKt.to("shoot_way", str6);
        pairArr[9] = TuplesKt.to("music_selected_from", shortVideoContext.g);
        if (zBooleanValue) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        pairArr[10] = TuplesKt.to("is_chorus", str5);
        final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        int i = shortVideoContext.l;
        if (i > -1) {
            mapMutableMapOf.put("music_rec_type", String.valueOf(i));
        }
        if (zBooleanValue) {
            mapMutableMapOf.put("chorus_start_prob", String.valueOf(second));
        }
        CreativeMonitorExperiment.LJII("unselect_music", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.familiar.FamiliarAvMob$mobShootPageUnSelectMusic$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(mapMutableMapOf);
                return Unit.INSTANCE;
            }
        });
    }
}
