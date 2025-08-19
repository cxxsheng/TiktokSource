package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS16S1110000_18;
import kotlin.jvm.internal.ALambdaS2S1210100_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U8U, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U8U {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(ImageEffect imageEffect) {
        if (imageEffect != null && imageEffect.getClickStartTime() != 0 && imageEffect.getDownLoadStartTime() != 0) {
            CreativeMonitorExperiment.LJII("slip_img_tmpl_click_to_before_download", new ALambdaS143S1100000_18(imageEffect, "video_edit_page", 53));
        }
    }

    public static void LIZLLL(ImageEffect imageEffect) {
        if (imageEffect != null && imageEffect.getDownLoadEndTime() != 0 && imageEffect.getApplyStartTime() != 0) {
            CreativeMonitorExperiment.LJII("slip_img_tmpl_finish_download_to_apply", new ALambdaS143S1100000_18(imageEffect, "video_edit_page", 54));
        }
    }

    public static void LIZ(ImageEffect imageEffect, boolean z) {
        if (imageEffect != null && imageEffect.getApplyStartTime() != 0 && imageEffect.getApplyEndTime() != 0) {
            CreativeMonitorExperiment.LJII("slip_img_tmpl_apply", new ALambdaS16S1110000_18(imageEffect, "video_edit_page", z, 7));
        }
    }

    public static void LIZIZ(ImageEffect imageEffect, boolean z) {
        Long templateID;
        if (imageEffect != null && imageEffect.getClickStartTime() != 0 && imageEffect.getApplyEndTime() != 0) {
            long applyEndTime = imageEffect.getApplyEndTime() - imageEffect.getClickStartTime();
            TemplateItem templateItem = imageEffect.getTemplateItem();
            if (templateItem != null) {
                templateID = templateItem.getTemplateID();
            } else {
                templateID = null;
            }
            CreativeMonitorExperiment.LJII("slip_img_tmpl_click_to_apply", new ALambdaS2S1210100_18(applyEndTime, templateID, "video_edit_page", imageEffect.getResourceInfo(), z, 1));
        }
    }

    public static void LJFF(ImageEffect imageEffect, boolean z) {
        if (imageEffect != null && imageEffect.getDownLoadStartTime() != 0 && imageEffect.getDownLoadEndTime() != 0) {
            CreativeMonitorExperiment.LJII("slip_img_tmpl_before_to_finish_download", new ALambdaS16S1110000_18(imageEffect, "video_edit_page", z, 8));
        }
    }

    public static void LJ(final long j, final String imgTemplateId, final boolean z, final boolean z2, final Integer num) {
        final String str = "video_edit_page";
        final boolean z3 = false;
        Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
        C0S5E c0s5e = C0S5E.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("template download media resource cost = ");
        sb.append(j);
        sb.append("ms, enter from = ");
        sb.append("video_edit_page");
        c0s5e.LJIIJ(StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("slip_img_tmpl_download_media_resource", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.mob.ImageTemplateMobHelper$mobTemplateDownloadMediaResourceTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("retouch_id", imgTemplateId);
                creativeMobEvent.appendParam("download_status", z ? 1 : 0);
                creativeMobEvent.appendParam("is_buildin", z3 ? 1 : 0);
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("resource_cache", z2 ? 1 : 0);
                creativeMobEvent.appendParam("resource_file_size", num);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJI(final long j, final String imgTemplateId, final boolean z, final boolean z2, final Integer num) {
        final String str = "video_edit_page";
        Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
        C0S5E c0s5e = C0S5E.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("template download zip file cost = ");
        sb.append(j);
        sb.append("ms, enter from = ");
        sb.append("video_edit_page");
        c0s5e.LJIIJ(StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("slip_img_tmpl_download_zip_file", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.effectsticker.mob.ImageTemplateMobHelper$mobTemplateDownloadZipFileTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("retouch_id", imgTemplateId);
                creativeMobEvent.appendParam("download_status", z ? 1 : 0);
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("zip_cache", z2 ? 1 : 0);
                creativeMobEvent.appendParam("zip_file_size", num);
                return Unit.INSTANCE;
            }
        });
    }
}
