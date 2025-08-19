package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitorRecordingFps;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677990Qbq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(final Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.isEmpty()) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LIZLLL("album_panel_show", "record_click", new Function1<EventMapBuilder, EventMapBuilder>() { // from class: com.ss.android.ugc.aweme.shortvideo.performance.biz.AVRecordPerfMob$mobAlbumPanelShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ EventMapBuilder invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder builder = eventMapBuilder;
                Intrinsics.checkNotNullParameter(builder, "builder");
                Iterator<T> it = params.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    builder.appendParam((String) entry.getKey(), (String) entry.getValue());
                }
                return builder;
            }
        });
        AVPerformanceMonitor.LIZJ("album_panel_show", "record_click", new Function1<EventMapBuilder, EventMapBuilder>() { // from class: com.ss.android.ugc.aweme.shortvideo.performance.biz.AVRecordPerfMob$mobAlbumPanelShow$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ EventMapBuilder invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder builder = eventMapBuilder;
                Intrinsics.checkNotNullParameter(builder, "builder");
                Iterator<T> it = params.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    builder.appendParam((String) entry.getKey(), (String) entry.getValue());
                }
                return builder;
            }
        });
    }

    public static void LJFF(ShortVideoContext shortVideoContext) {
        if (shortVideoContext == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIJJ("tool_record_shoot", "stop_record", "monitor-perf", new ALambdaS900S0100000_16(shortVideoContext, 507));
        if (((Boolean) AVPerformanceMonitorRecordingFps.LIZ.getValue()).booleanValue()) {
            AVPerformanceMonitor.LJIILIIL("tool_record_shoot", "stop_record", null, new ALambdaS900S0100000_16(shortVideoContext, 508), 4);
        }
    }

    public static void LJI(ShortVideoContext shortVideoContext, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (shortVideoContext == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIILLIIL(scene, new ALambdaS900S0100000_16(shortVideoContext, 509));
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, ShortVideoContext shortVideoContext) {
        String contentSource;
        String contentType;
        eventMapBuilder.appendParam("creation_id", shortVideoContext.F);
        eventMapBuilder.appendParam("enter_from", "video_shoot_page");
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        String shootWay = null;
        if (editReportModel != null) {
            contentSource = editReportModel.getContentSource();
        } else {
            contentSource = null;
        }
        eventMapBuilder.appendParam("content_source", contentSource);
        EditReportModel editReportModel2 = shortVideoContext.getEditReportModel();
        if (editReportModel2 != null) {
            contentType = editReportModel2.getContentType();
        } else {
            contentType = null;
        }
        eventMapBuilder.appendParam("content_type", contentType);
        EditReportModel editReportModel3 = shortVideoContext.getEditReportModel();
        if (editReportModel3 != null) {
            shootWay = editReportModel3.getShootWay();
        }
        eventMapBuilder.appendParam("shoot_way", shootWay);
    }

    public static EventMapBuilder LIZIZ(EventMapBuilder eventMapBuilder, ShortVideoContext shortVideoContext) {
        String musicId;
        String str;
        Map<String, String> beautyParams;
        String currentEffect;
        eventMapBuilder.appendParam("prop_list", RecordScene.LJIIL(shortVideoContext.b.g));
        eventMapBuilder.appendParam("filter_id_list", shortVideoContext.b.N.b.toString());
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        String str2 = "";
        if (aVMusic == null || (musicId = aVMusic.getMusicId()) == null) {
            musicId = "";
        }
        eventMapBuilder.appendParam("music_id", musicId);
        if (shortVideoContext.A6) {
            str = "off";
        } else {
            str = "on";
        }
        eventMapBuilder.appendParam("is_quality_improve", str);
        BeautifySegmentInfo beautifySegmentInfo = shortVideoContext.T2;
        if (beautifySegmentInfo != null) {
            beautyParams = beautifySegmentInfo.getBeautyParams();
        } else {
            beautyParams = null;
        }
        eventMapBuilder.appendParam(beautyParams);
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        if (editReportModel != null && (currentEffect = editReportModel.getCurrentEffect()) != null) {
            str2 = currentEffect;
        }
        eventMapBuilder.appendParam("current_prop_id", str2);
        eventMapBuilder.appendParam("effect_provider", RecordScene.LJIIIZ(shortVideoContext.b.g));
        eventMapBuilder.appendParam("zip_size", RecordScene.LJIIJ(shortVideoContext.b.g));
        eventMapBuilder.appendParam("effect_ugc_data_path", RecordScene.LJII(shortVideoContext.b.g));
        return eventMapBuilder;
    }

    public static void LIZLLL(String scene, ShortVideoContext shortVideoContext, Pair... extras) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (shortVideoContext == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LIZLLL(scene, "record_click", new ALambdaS489S0200000_16(shortVideoContext, (ShortVideoContext) extras, (Pair<String, String>[]) 197));
        AVPerformanceMonitor.LIZJ(scene, "record_click", new ALambdaS489S0200000_16(shortVideoContext, (ShortVideoContext) extras, (Pair<String, String>[]) 198));
    }

    public static void LJ(ShortVideoContext shortVideoContext, String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (shortVideoContext == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIL(scene, str, new ALambdaS900S0100000_16(shortVideoContext, 505));
        if (FixCameraPerformanceStatistic.LIZ()) {
            AVPerformanceMonitor.LIZJ(scene, str, new ALambdaS900S0100000_16(shortVideoContext, 506));
        }
    }
}
