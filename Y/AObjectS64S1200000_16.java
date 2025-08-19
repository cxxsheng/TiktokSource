package Y;

import X.C0R8G;
import X.C1339120kqJ;
import X.C1G59;
import X.C698080RJr;
import X.C702060RYz;
import X.C727200SXr;
import android.content.Intent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.ObservableEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AObjectS64S1200000_16 implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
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
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS64S1200000_16 aObjectS64S1200000_16, Object obj) {
        return C702060RYz.LJIIIIZZ((Intent) aObjectS64S1200000_16.l1, aObjectS64S1200000_16.s0, (Creation) aObjectS64S1200000_16.l2);
    }

    public static final Object invoke$1(AObjectS64S1200000_16 aObjectS64S1200000_16, Object obj) {
        return C702060RYz.LJIIIIZZ((Intent) aObjectS64S1200000_16.l1, aObjectS64S1200000_16.s0, (Creation) aObjectS64S1200000_16.l2);
    }

    public static final Object invoke$2(AObjectS64S1200000_16 aObjectS64S1200000_16, Object obj) {
        return C702060RYz.LJIIIIZZ((Intent) aObjectS64S1200000_16.l1, aObjectS64S1200000_16.s0, (Creation) aObjectS64S1200000_16.l2);
    }

    public static final Object invoke$3(AObjectS64S1200000_16 aObjectS64S1200000_16, Object obj) {
        String str;
        C727200SXr c727200SXr = (C727200SXr) aObjectS64S1200000_16.l1;
        FilterBean filterBean = (FilterBean) aObjectS64S1200000_16.l2;
        String str2 = aObjectS64S1200000_16.s0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", c727200SXr.LIZ.LIZIZ.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", c727200SXr.LIZ.LIZIZ.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("draft_id", c727200SXr.LIZ.LIZIZ.getEditReportModel().getDraftId());
        eventMapBuilder.appendParam("enter_method", "click");
        if (c727200SXr.LIZ.LJI) {
            str = "edit_post_page";
        } else {
            str = "video_edit_page";
        }
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("filter_name", filterBean.getEnName());
        eventMapBuilder.appendParam("filter_id", filterBean.getId());
        eventMapBuilder.appendParam("tab_name", str2);
        return null;
    }

    public static final Object invoke$4(AObjectS64S1200000_16 aObjectS64S1200000_16, Object obj) {
        boolean z;
        C0R8G c0r8g = (C0R8G) aObjectS64S1200000_16.l1;
        String str = aObjectS64S1200000_16.s0;
        ObservableEmitter observableEmitter = (ObservableEmitter) aObjectS64S1200000_16.l2;
        Integer num = (Integer) obj;
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "PhotoShoot", "start shotScreenForExtractFrame ret");
        c0r8g.LJIILL = System.currentTimeMillis();
        if (FileUtils.LIZJ(str)) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            observableEmitter.onNext(str);
            observableEmitter.onComplete();
            z = true;
        } else {
            z = false;
        }
        C698080RJr.LIZIZ(LiveAudienceAvatarConfig.DEFAULT, Boolean.valueOf(z), num, null, null, false, false, false, "single_normal_origin");
        return Unit.INSTANCE;
    }

    public AObjectS64S1200000_16(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
