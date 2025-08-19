package Y;

import X.C1180390giI;
import X.C1EMY;
import android.content.Context;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape.CommonSubscribeLandscapePanel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.scan.ScanNewActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.jvm.functions.Function0;

/* loaded from: classes46.dex */
public class AObjectS526S0100000_49 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$1(AObjectS526S0100000_49 aObjectS526S0100000_49) {
        return ScreenUtils.lambda$getFixedScreenWidth$0((Context) aObjectS526S0100000_49.l0);
    }

    public static final Object invoke$2(AObjectS526S0100000_49 aObjectS526S0100000_49) {
        return ScreenUtils.lambda$getFixedScreenWidth$1((Context) aObjectS526S0100000_49.l0);
    }

    public static final Object invoke$3(AObjectS526S0100000_49 aObjectS526S0100000_49) {
        super/*X.0RZH*/.finish();
        return null;
    }

    public static final Object invoke$7(AObjectS526S0100000_49 aObjectS526S0100000_49) {
        return Boolean.valueOf(CommonSubscribeLandscapePanel.onCreate$lambda$3$lambda$2((Function0) aObjectS526S0100000_49.l0));
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS526S0100000_49 aObjectS526S0100000_49) {
        ((C1EMY) aObjectS526S0100000_49.l0).f4785J.LIZ();
        return null;
    }

    public static final Object invoke$5(AObjectS526S0100000_49 aObjectS526S0100000_49) {
        ScanNewActivity scanNewActivity = (ScanNewActivity) aObjectS526S0100000_49.l0;
        scanNewActivity.getClass();
        CreativeStyleToastFactory.LIZJ(scanNewActivity, "record app privacy check failed");
        return null;
    }

    public static final Object invoke$4(AObjectS526S0100000_49 aObjectS526S0100000_49) {
        VideoRecordNewActivity videoRecordNewActivity = (VideoRecordNewActivity) aObjectS526S0100000_49.l0;
        int i = VideoRecordNewActivity.n;
        videoRecordNewActivity.getClass();
        videoRecordNewActivity.f12581m = C1180390giI.LIZIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, videoRecordNewActivity, videoRecordNewActivity.getLifecycle());
        return null;
    }

    public static final Object invoke$6(AObjectS526S0100000_49 aObjectS526S0100000_49) {
        ScanNewActivity scanNewActivity = (ScanNewActivity) aObjectS526S0100000_49.l0;
        scanNewActivity.getClass();
        scanNewActivity.f12624m = C1180390giI.LIZIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, scanNewActivity, scanNewActivity.getLifecycle());
        return null;
    }

    public AObjectS526S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
