package Y;

import X.C0TH7;
import X.C1339120kqJ;
import X.C1375450lmu;
import X.C1G59;
import X.C420420GTt;
import X.C430240GnD;
import X.C683110Qk6;
import X.C690120QvP;
import android.app.Activity;
import android.os.Bundle;
import bolts.Task;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.ui.VEVideoPublishPreviewActivity;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AObjectS59S1100000_16 implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public AObjectS59S1100000_16(C1375450lmu c1375450lmu, int i) {
        this.$t = i;
        this.l1 = c1375450lmu;
        this.s0 = "shoot_icon";
    }

    public static final Object invoke$1(AObjectS59S1100000_16 aObjectS59S1100000_16, Object obj) {
        C683110Qk6 c683110Qk6 = (C683110Qk6) aObjectS59S1100000_16.l1;
        String str = aObjectS59S1100000_16.s0;
        c683110Qk6.getClass();
        Task.call(new ACallableS21S1200000_16(c683110Qk6, (Integer) obj, str, 0), Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS59S1100000_16 aObjectS59S1100000_16, Object obj) {
        Activity activity = (Activity) aObjectS59S1100000_16.l1;
        String str = aObjectS59S1100000_16.s0;
        C420420GTt c420420GTt = (C420420GTt) obj;
        if (str == null) {
            str = "";
        }
        CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(activity, str, "", (Bundle) null));
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS59S1100000_16 aObjectS59S1100000_16, Object obj) {
        C690120QvP c690120QvP = (C690120QvP) aObjectS59S1100000_16.l1;
        String str = aObjectS59S1100000_16.s0;
        c690120QvP.getClass();
        Task.call(new ACallableS21S1200000_16(c690120QvP, (Integer) obj, str, 1), Task.UI_THREAD_EXECUTOR);
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS59S1100000_16 aObjectS59S1100000_16, Object obj) {
        String str = aObjectS59S1100000_16.s0;
        Function2 function2 = (Function2) aObjectS59S1100000_16.l1;
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "PhotoShoot", "start shotScreenForExtractFrame ret");
        if (FileUtils.LIZJ(str)) {
            function2.invoke(str, obj);
        } else {
            function2.invoke(null, obj);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS59S1100000_16 aObjectS59S1100000_16, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS59S1100000_16.l1;
        String str = aObjectS59S1100000_16.s0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", c0th7.F.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("search_params", str);
        eventMapBuilder.appendParam("enter_from", c0th7.F.getEditReportModel().getEnterFrom());
        eventMapBuilder.appendParam("shoot_way", c0th7.F.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("prop_list", c0th7.F.getStickers());
        eventMapBuilder.appendParam("search_id_list", VideoPublishEditModelExt.LJIIZILJ(c0th7.F));
        eventMapBuilder.appendParam("search_result_id_list", VideoPublishEditModelExt.LJIJI(c0th7.F));
        return null;
    }

    public static final Object invoke$3(AObjectS59S1100000_16 aObjectS59S1100000_16, Object obj) {
        VEVideoPublishPreviewActivity vEVideoPublishPreviewActivity = (VEVideoPublishPreviewActivity) aObjectS59S1100000_16.l1;
        String str = aObjectS59S1100000_16.s0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("shoot_way", vEVideoPublishPreviewActivity.b.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("creation_id", vEVideoPublishPreviewActivity.b.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("content_source", C0TH7.GV(vEVideoPublishPreviewActivity.b));
        eventMapBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(vEVideoPublishPreviewActivity.b));
        eventMapBuilder.appendParam("is_multi_content", vEVideoPublishPreviewActivity.b.getEditImportModel().getMobMultiContent());
        eventMapBuilder.appendParam("is_draft", vEVideoPublishPreviewActivity.b.fromDraft() ? 1 : 0);
        eventMapBuilder.appendParam("prop_list", vEVideoPublishPreviewActivity.b.getStickers());
        eventMapBuilder.appendParam("mv_id", MobUtilsKt.LJJJJZI(vEVideoPublishPreviewActivity.b));
        eventMapBuilder.appendParam("quit_method", str);
        return null;
    }

    public static final Object invoke$0(AObjectS59S1100000_16 aObjectS59S1100000_16, Object obj) {
        String str;
        C1375450lmu c1375450lmu = (C1375450lmu) aObjectS59S1100000_16.l1;
        String str2 = aObjectS59S1100000_16.s0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        c1375450lmu.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        VideoPublishEditModel videoPublishEditModel = c1375450lmu.LIZJ;
        Intrinsics.checkNotNullParameter(eventMapBuilderNewBuilder, "<this>");
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        MobUtilsKt.LJIILLIIL(eventMapBuilderNewBuilder, videoPublishEditModel, false);
        eventMapBuilderNewBuilder.appendParam("photo_source", c1375450lmu.LIZJ.getEditReportModel().getPhotoSource());
        MobUtilsKt.LJJIJLIJ(c1375450lmu.LIZJ, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("scene_id", 1002);
        eventMapBuilderNewBuilder.appendParam("creation_id", c1375450lmu.LIZJ.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", c1375450lmu.LIZJ.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("draft_id", c1375450lmu.LIZJ.getEditReportModel().getDraftId());
        if (c1375450lmu.LJII) {
            str = "edit_post_page";
        } else {
            str = "video_edit_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("content_type", c1375450lmu.LIZJ.getEditReportModel().getContentType());
        eventMapBuilderNewBuilder.appendParam("content_source", c1375450lmu.LIZJ.getEditReportModel().getContentSource());
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("is_commerce_comment", VideoPublishEditModelExt.LJJIJIL(c1375450lmu.LIZJ) ? 1 : 0);
        MobUtilsKt.LJJJI(c1375450lmu.LIZJ, eventMapBuilderNewBuilder);
        eventMapBuilder.appendParam(eventMapBuilderNewBuilder.builder());
        return null;
    }

    public AObjectS59S1100000_16(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
