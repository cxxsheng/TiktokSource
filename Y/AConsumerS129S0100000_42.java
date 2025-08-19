package Y;

import X.AbstractC1630430sQA;
import X.C0W6I;
import X.C16H8;
import X.C16MN;
import X.C20617015fB;
import X.C20617115fC;
import X.C20635015i5;
import X.C20635115i6;
import X.C20635215i7;
import X.C20680015pL;
import X.C20680615pR;
import X.C20680815pT;
import X.C20729015xF;
import X.C20789016Gn;
import X.C337620D5h;
import X.InterfaceC1913620zmv;
import X.InterfaceC20610315e6;
import X.InterfaceC20730115xQ;
import X.InterfaceC20812516Po;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.broadcast.bindcoupon.ui.ECBindCouponFragment;
import com.bytedance.android.shopping.deepfeed.viewmodel.DeepFeedProductViewModel;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.viewmodel.InFeedProductViewModel;
import com.bytedance.android.shopping.inflow.common.base.LoadStatus;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.locallife.model.album.AlbumPageInfo;
import com.bytedance.locallife.pdp.album.model.CustomAlbumViewModel;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.container.api.PreloadScene;
import com.bytedance.locallife.pdp.container.view.GoodsDetailBizContainerLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelContext;
import com.ss.android.ugc.aweme.feed.share.command.CoinTaskCommand;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.share.IScreenshotCommonModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class AConsumerS129S0100000_42 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$1(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$10(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$100(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$101(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$102(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$103(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$104(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$105(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$106(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$107(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$108(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$11(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$114(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((ECBindCouponFragment) aConsumerS129S0100000_42.l0).lambda$queryCouponInfo$1((Throwable) obj);
    }

    public static final void accept$115(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((ECBindCouponFragment) aConsumerS129S0100000_42.l0).lambda$bindCoupon$3((Throwable) obj);
    }

    public static final /* synthetic */ void accept$12(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$13(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$14(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$15(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$16(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$18(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$19(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$20(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$21(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$24(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$27(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ALambdaS926S0100000_42.lambda$semisugar$invoke$lambda$3$0$10((Function1) aConsumerS129S0100000_42.l0, obj);
    }

    public static final /* synthetic */ void accept$28(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$3(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$4(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$40(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$41(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$42(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$43(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$44(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$45(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$46(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$47(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$48(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$5(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$50(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$51(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$52(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$53(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$54(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$55(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$56(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$57(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$58(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$59(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$6(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$60(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$61(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$62(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$63(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$64(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$65(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$66(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$67(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$7(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$74(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$76(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$77(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$78(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$79(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$8(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$80(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$81(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$82(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$83(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$84(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$85(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$86(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$87(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$88(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$89(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$9(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$92(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$93(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$94(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$95(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$96(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$97(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$98(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$99(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
            case 20:
                accept$20(this, obj);
                break;
            case 21:
                accept$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                accept$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                accept$23(this, obj);
                break;
            case 24:
                accept$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                accept$25(this, obj);
                break;
            case 26:
                accept$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                accept$27(this, obj);
                break;
            case 28:
                accept$28(this, obj);
                break;
            case 29:
                accept$29(this, obj);
                break;
            case 30:
                accept$30(this, obj);
                break;
            case 31:
                accept$31(this, obj);
                break;
            case 32:
                accept$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                accept$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                accept$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                accept$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                accept$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                accept$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                accept$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                accept$39(this, obj);
                break;
            case 40:
                accept$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                accept$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                accept$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                accept$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                accept$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                accept$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                accept$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                accept$47(this, obj);
                break;
            case 48:
                accept$48(this, obj);
                break;
            case 49:
                accept$49(this, obj);
                break;
            case 50:
                accept$50(this, obj);
                break;
            case 51:
                accept$51(this, obj);
                break;
            case 52:
                accept$52(this, obj);
                break;
            case 53:
                accept$53(this, obj);
                break;
            case 54:
                accept$54(this, obj);
                break;
            case 55:
                accept$55(this, obj);
                break;
            case 56:
                accept$56(this, obj);
                break;
            case 57:
                accept$57(this, obj);
                break;
            case 58:
                accept$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                accept$59(this, obj);
                break;
            case 60:
                accept$60(this, obj);
                break;
            case 61:
                accept$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                accept$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                accept$63(this, obj);
                break;
            case 64:
                accept$64(this, obj);
                break;
            case 65:
                accept$65(this, obj);
                break;
            case 66:
                accept$66(this, obj);
                break;
            case 67:
                accept$67(this, obj);
                break;
            case 68:
                accept$68(this, obj);
                break;
            case 69:
                accept$69(this, obj);
                break;
            case 70:
                accept$70(this, obj);
                break;
            case 71:
                accept$71(this, obj);
                break;
            case 72:
                accept$72(this, obj);
                break;
            case 73:
                accept$73(this, obj);
                break;
            case 74:
                accept$74(this, obj);
                break;
            case 75:
                accept$75(this, obj);
                break;
            case 76:
                accept$76(this, obj);
                break;
            case 77:
                accept$77(this, obj);
                break;
            case 78:
                accept$78(this, obj);
                break;
            case 79:
                accept$79(this, obj);
                break;
            case 80:
                accept$80(this, obj);
                break;
            case 81:
                accept$81(this, obj);
                break;
            case 82:
                accept$82(this, obj);
                break;
            case 83:
                accept$83(this, obj);
                break;
            case 84:
                accept$84(this, obj);
                break;
            case 85:
                accept$85(this, obj);
                break;
            case 86:
                accept$86(this, obj);
                break;
            case 87:
                accept$87(this, obj);
                break;
            case 88:
                accept$88(this, obj);
                break;
            case 89:
                accept$89(this, obj);
                break;
            case 90:
                accept$90(this, obj);
                break;
            case 91:
                accept$91(this, obj);
                break;
            case 92:
                accept$92(this, obj);
                break;
            case 93:
                accept$93(this, obj);
                break;
            case 94:
                accept$94(this, obj);
                break;
            case 95:
                accept$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                accept$96(this, obj);
                break;
            case 97:
                accept$97(this, obj);
                break;
            case 98:
                accept$98(this, obj);
                break;
            case 99:
                accept$99(this, obj);
                break;
            case 100:
                accept$100(this, obj);
                break;
            case 101:
                accept$101(this, obj);
                break;
            case 102:
                accept$102(this, obj);
                break;
            case 103:
                accept$103(this, obj);
                break;
            case 104:
                accept$104(this, obj);
                break;
            case 105:
                accept$105(this, obj);
                break;
            case 106:
                accept$106(this, obj);
                break;
            case 107:
                accept$107(this, obj);
                break;
            case 108:
                accept$108(this, obj);
                break;
            case 109:
                accept$109(this, obj);
                break;
            case 110:
                accept$110(this, obj);
                break;
            case 111:
                accept$111(this, obj);
                break;
            case 112:
                accept$112(this, obj);
                break;
            case 113:
                accept$113(this, obj);
                break;
            case 114:
                accept$114(this, obj);
                break;
            case 115:
                accept$115(this, obj);
                break;
            case 116:
                accept$116(this, obj);
                break;
            case 117:
                accept$117(this, obj);
                break;
            case 118:
                accept$118(this, obj);
                break;
            case 119:
                accept$119(this, obj);
                break;
            case 120:
                accept$120(this, obj);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                accept$121(this, obj);
                break;
            case 122:
                accept$122(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$110(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$111(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$112(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$116(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$117(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$118(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$119(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$120(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$121(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$122(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$2(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((Function1) aConsumerS129S0100000_42.l0).invoke(obj);
    }

    public static final void accept$33(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((GoodsDetailBizContainerLynxView) aConsumerS129S0100000_42.l0).LJLJL();
    }

    public AConsumerS129S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$25(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        Function1 tmp0 = (Function1) aConsumerS129S0100000_42.l0;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void accept$26(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        Function1 tmp0 = (Function1) aConsumerS129S0100000_42.l0;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void accept$30(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((CustomAlbumViewModel) aConsumerS129S0100000_42.l0).f.setValue(CustomAlbumViewModel.RequestStatus.FAIL);
    }

    public static final void accept$31(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        C16MN.LIZ.remove((InterfaceC1913620zmv) aConsumerS129S0100000_42.l0);
    }

    public static final void accept$68(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((InterfaceC20610315e6) aConsumerS129S0100000_42.l0).onLoadSuccess((List) obj);
    }

    public static final void accept$69(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((InterfaceC20610315e6) aConsumerS129S0100000_42.l0).onLoadError((Throwable) obj);
    }

    public static final void accept$70(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((InterfaceC20610315e6) aConsumerS129S0100000_42.l0).onLoadSuccess((List) obj);
    }

    public static final void accept$71(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((InterfaceC20610315e6) aConsumerS129S0100000_42.l0).onLoadError((Throwable) obj);
    }

    public static final void accept$72(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((InterfaceC20610315e6) aConsumerS129S0100000_42.l0).onLoadSuccess((List) obj);
    }

    public static final void accept$73(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((InterfaceC20610315e6) aConsumerS129S0100000_42.l0).onLoadError((Throwable) obj);
    }

    public static final void accept$113(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        DmtToast.makeNegativeToast(((C20680015pL) aConsumerS129S0100000_42.l0).LIZ, R.string.__res_0x7f11803a).show();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$23(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        String str = (String) obj;
        if (C337620D5h.LIZJ(str)) {
            MutableLiveData mutableLiveData = ((InFeedProductViewModel) aConsumerS129S0100000_42.l0).h;
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            mutableLiveData.setValue(str);
        }
    }

    public static final void accept$109(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ((C20729015xF) ((InterfaceC20730115xQ) aConsumerS129S0100000_42.l0)).LIZ(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error");
        sb.append(((Throwable) obj).getMessage());
        CrashlyticsWrapper.log("download_test", StringBuilderCache.release(sb));
    }

    public static final void accept$32(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) throws JSONException {
        ((GoodsDetailBizContainerFragment) aConsumerS129S0100000_42.l0).LLLZZIL().LIZIZ("project_detail_show_5s", null);
        InterfaceC20812516Po interfaceC20812516PoLLLZZIL = ((GoodsDetailBizContainerFragment) aConsumerS129S0100000_42.l0).LLLZZIL();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", "oto_stay_time");
        interfaceC20812516PoLLLZZIL.LIZJ("groupon_duration_5s", "groupon_duration", jSONObject);
        ((GoodsDetailBizContainerFragment) aConsumerS129S0100000_42.l0).NW(PreloadScene.SHOW_ALL_CONTENT);
    }

    public static final void accept$34(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        C20680815pT c20680815pT = (C20680815pT) aConsumerS129S0100000_42.l0;
        Command command = (Command) obj;
        if (c20680815pT.LIZ.isViewValid()) {
            if (!TextUtils.isEmpty(command.getCommand())) {
                c20680815pT.LIZLLL = command.getCommand();
                if (c20680815pT.LJFF) {
                    AbstractC1630430sQA<Long> abstractC1630430sQA = c20680815pT.LIZJ;
                    if (abstractC1630430sQA != null && !abstractC1630430sQA.isDisposed()) {
                        c20680815pT.LIZJ.dispose();
                    }
                    c20680815pT.LIZIZ();
                    return;
                }
                return;
            }
            c20680815pT.LIZ.setGenerateFailState(null);
        }
    }

    public static final void accept$35(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        C20680815pT c20680815pT = (C20680815pT) aConsumerS129S0100000_42.l0;
        Throwable th = (Throwable) obj;
        AbstractC1630430sQA<Long> abstractC1630430sQA = c20680815pT.LIZJ;
        if (abstractC1630430sQA != null && !abstractC1630430sQA.isDisposed()) {
            c20680815pT.LIZJ.dispose();
        }
        if (c20680815pT.LIZ.isViewValid()) {
            c20680815pT.LIZ.showTextToken("* * * * * * * * * * *");
            c20680815pT.LIZ.setGenerateFailState(th);
        }
    }

    public static final void accept$37(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        C20680615pR c20680615pR = (C20680615pR) aConsumerS129S0100000_42.l0;
        Throwable th = (Throwable) obj;
        AbstractC1630430sQA<Long> abstractC1630430sQA = c20680615pR.LIZJ;
        if (abstractC1630430sQA != null && !abstractC1630430sQA.isDisposed()) {
            c20680615pR.LIZJ.dispose();
        }
        if (c20680615pR.LIZ.isViewValid()) {
            c20680615pR.LIZ.showTextToken("* * * * * * * * * * *");
            c20680615pR.LIZ.setGenerateFailState(th);
        }
    }

    public static final void accept$39(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        C20680615pR c20680615pR = (C20680615pR) aConsumerS129S0100000_42.l0;
        Throwable th = (Throwable) obj;
        AbstractC1630430sQA<Long> abstractC1630430sQA = c20680615pR.LIZJ;
        if (abstractC1630430sQA != null && !abstractC1630430sQA.isDisposed()) {
            c20680615pR.LIZJ.dispose();
        }
        if (c20680615pR.LIZ.isViewValid()) {
            c20680615pR.LIZ.showTextToken("* * * * * * * * * * *");
            c20680615pR.LIZ.setGenerateFailState(th);
        }
    }

    public static final void accept$49(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        SharePackage sharePackage;
        Bundle extras;
        Pair pair = (Pair) obj;
        Bitmap bitmap = (Bitmap) pair.getFirst();
        Bitmap bitmap2 = (Bitmap) pair.getSecond();
        IScreenshotCommonModel outsideQrCodeModel = ((ScreenshotPanelContext) aConsumerS129S0100000_42.l0).getOutsideQrCodeModel();
        if (outsideQrCodeModel != null && (sharePackage = outsideQrCodeModel.getSharePackage()) != null && (extras = sharePackage.getExtras()) != null) {
            extras.putParcelable("origin_pic", bitmap);
            extras.putParcelable("dest_pic", bitmap2);
            extras.putBoolean("screenshot_share_outside", true);
        }
    }

    public static final void accept$75(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        Command command = (Command) obj;
        Bundle bundle = new Bundle();
        bundle.putString(MiPushCommandMessage.KEY_COMMAND, command.getCommand());
        bundle.putString("commandV2", command.getCommmandV2());
        bundle.putString("template", command.getTokenTemplate());
        ((IpcBaseCallback) aConsumerS129S0100000_42.l0).onResponse(100, null, bundle);
    }

    public static final void accept$90(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        ACListenerS39S0300000_42 aCListenerS39S0300000_42 = (ACListenerS39S0300000_42) aConsumerS129S0100000_42.l0;
        CommonItemView commonItemView = (CommonItemView) obj;
        aCListenerS39S0300000_42.getClass();
        C0W6I c0w6i = new C0W6I();
        c0w6i.LJJ((C20635115i6) aCListenerS39S0300000_42.l2);
        c0w6i.sendRequest(commonItemView.getTag(), Integer.valueOf(commonItemView.LJIIIZ() ? 1 : 0));
    }

    public static final void accept$91(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) throws JSONException {
        C20635215i7 c20635215i7 = (C20635215i7) aConsumerS129S0100000_42.l0;
        c20635215i7.getClass();
        C0W6I c0w6i = new C0W6I();
        c0w6i.LJJ(c20635215i7);
        C20635015i5 c20635015i5 = (C20635015i5) ((View) obj).getTag();
        c0w6i.sendRequest(c20635015i5.LIZ, Integer.valueOf(c20635015i5.LIZIZ ? 1 : 0));
        c20635215i7.M.put(c20635015i5.LIZ, c20635015i5.LIZIZ ? 1 : 0);
    }

    public static final void accept$17(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        C20617015fB c20617015fB = (C20617015fB) obj;
        if (Intrinsics.areEqual(c20617015fB.LIZ, Boolean.FALSE)) {
            MutableLiveData mutableLiveData = ((DeepFeedProductViewModel) aConsumerS129S0100000_42.l0).f;
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            mutableLiveData.setValue(LoadStatus.FINISH_ERROR);
        } else if (c20617015fB.LIZLLL) {
            MutableLiveData mutableLiveData2 = ((DeepFeedProductViewModel) aConsumerS129S0100000_42.l0).f;
            Intrinsics.checkNotNullParameter(mutableLiveData2, "<this>");
            mutableLiveData2.setValue(LoadStatus.LOADING);
        } else if (c20617015fB.LIZJ) {
            MutableLiveData mutableLiveData3 = ((DeepFeedProductViewModel) aConsumerS129S0100000_42.l0).f;
            Intrinsics.checkNotNullParameter(mutableLiveData3, "<this>");
            mutableLiveData3.setValue(LoadStatus.FINISH_HAS_MORE);
        } else {
            MutableLiveData mutableLiveData4 = ((DeepFeedProductViewModel) aConsumerS129S0100000_42.l0).f;
            Intrinsics.checkNotNullParameter(mutableLiveData4, "<this>");
            mutableLiveData4.setValue(LoadStatus.FINISH_NO_MORE);
        }
        List<InFeedProductV2> list = c20617015fB.LIZIZ;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(c20617015fB.LIZIZ);
            MutableLiveData mutableLiveData5 = ((DeepFeedProductViewModel) aConsumerS129S0100000_42.l0).g;
            Intrinsics.checkNotNullParameter(mutableLiveData5, "<this>");
            mutableLiveData5.setValue(arrayList);
        }
    }

    public static final void accept$22(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        C20617115fC c20617115fC = (C20617115fC) obj;
        if (c20617115fC.LIZLLL) {
            MutableLiveData mutableLiveData = ((InFeedProductViewModel) aConsumerS129S0100000_42.l0).f;
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            mutableLiveData.setValue(LoadStatus.LOADING);
        } else if (c20617115fC.LIZJ) {
            MutableLiveData mutableLiveData2 = ((InFeedProductViewModel) aConsumerS129S0100000_42.l0).f;
            Intrinsics.checkNotNullParameter(mutableLiveData2, "<this>");
            mutableLiveData2.setValue(LoadStatus.FINISH_HAS_MORE);
        } else {
            MutableLiveData mutableLiveData3 = ((InFeedProductViewModel) aConsumerS129S0100000_42.l0).f;
            Intrinsics.checkNotNullParameter(mutableLiveData3, "<this>");
            mutableLiveData3.setValue(LoadStatus.FINISH_NO_MORE);
        }
        List<InFeedProductV2> list = c20617115fC.LIZIZ;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(c20617115fC.LIZIZ);
            MutableLiveData mutableLiveData4 = ((InFeedProductViewModel) aConsumerS129S0100000_42.l0).g;
            Intrinsics.checkNotNullParameter(mutableLiveData4, "<this>");
            mutableLiveData4.setValue(arrayList);
        }
    }

    public static final void accept$36(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        C20680615pR c20680615pR = (C20680615pR) aConsumerS129S0100000_42.l0;
        CoinTaskCommand coinTaskCommand = (CoinTaskCommand) obj;
        if (c20680615pR.LIZ.isViewValid()) {
            if (coinTaskCommand.getData().getCommandInfo() != null && !TextUtils.isEmpty(coinTaskCommand.getData().getCommandInfo().getToken()) && !TextUtils.isEmpty(coinTaskCommand.getData().getCommandInfo().getTokenTemplate())) {
                c20680615pR.LIZLLL = coinTaskCommand.getData().getCommandInfo().getToken();
                c20680615pR.LJIIIZ = coinTaskCommand.getData().getCommandInfo().getTokenTemplate();
                if (!c20680615pR.LJI || c20680615pR.LJFF) {
                    AbstractC1630430sQA<Long> abstractC1630430sQA = c20680615pR.LIZJ;
                    if (abstractC1630430sQA != null && !abstractC1630430sQA.isDisposed()) {
                        c20680615pR.LIZJ.dispose();
                    }
                    c20680615pR.LIZIZ();
                    return;
                }
                return;
            }
            c20680615pR.LIZ.setGenerateFailState(null);
        }
    }

    public static final void accept$38(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        C20680615pR c20680615pR = (C20680615pR) aConsumerS129S0100000_42.l0;
        Command command = (Command) obj;
        if (c20680615pR.LIZ.isViewValid()) {
            if (!TextUtils.isEmpty(command.getTokenTemplate())) {
                c20680615pR.LJIIJ = command.getTokenTemplate();
            }
            if (!TextUtils.isEmpty(command.getCommand())) {
                c20680615pR.LIZLLL = command.getCommand();
                if (!c20680615pR.LJI || c20680615pR.LJFF) {
                    AbstractC1630430sQA<Long> abstractC1630430sQA = c20680615pR.LIZJ;
                    if (abstractC1630430sQA != null && !abstractC1630430sQA.isDisposed()) {
                        c20680615pR.LIZJ.dispose();
                    }
                    c20680615pR.LIZIZ();
                    return;
                }
                return;
            }
            c20680615pR.LIZ.setGenerateFailState(null);
        }
    }

    public AConsumerS129S0100000_42(Function1 function, int i) {
        this.$t = i;
        switch (i) {
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 24:
            case 28:
            case 40:
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
            case 48:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
            case 60:
            case 61:
            case BaseNotice.CREATOR /* 62 */:
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
            case 64:
            case 65:
            case 66:
            case 67:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 92:
            case 93:
            case 94:
            case 95:
            case BalanceExecutionNormalHighType0.ID /* 96 */:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
                Intrinsics.checkNotNullParameter(function, "function");
                this.l0 = function;
                break;
            case 2:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case MotionEventCompat.AXIS_GAS /* 22 */:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case MotionEventCompat.AXIS_TILT /* 25 */:
            case 26:
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
            case 29:
            case 30:
            case 31:
            case 32:
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
            case 49:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 75:
            case 90:
            case 91:
            default:
                this.l0 = function;
                break;
        }
    }

    public static final void accept$29(AConsumerS129S0100000_42 aConsumerS129S0100000_42, Object obj) {
        C16H8 c16h8 = (C16H8) obj;
        if (c16h8.LJFF() == null && c16h8.LIZ() == null) {
            ((CustomAlbumViewModel) aConsumerS129S0100000_42.l0).f.setValue(CustomAlbumViewModel.RequestStatus.FAIL);
            return;
        }
        AlbumPageInfo albumPageInfoLIZ = c16h8.LIZ();
        if (albumPageInfoLIZ != null) {
            CustomAlbumViewModel customAlbumViewModel = (CustomAlbumViewModel) aConsumerS129S0100000_42.l0;
            String tabId = albumPageInfoLIZ.getTabId();
            if (tabId != null) {
                customAlbumViewModel.h.put(tabId, albumPageInfoLIZ);
                customAlbumViewModel.k.put(tabId, CustomAlbumViewModel.RequestStatus.SUCCESS);
                customAlbumViewModel.j.setValue(tabId);
                AlbumPageInfo albumPageInfo = customAlbumViewModel.h.get(tabId);
                if (albumPageInfo != null) {
                    albumPageInfo.setHasMore(albumPageInfoLIZ.getHasMore());
                }
                AlbumPageInfo albumPageInfo2 = customAlbumViewModel.h.get(tabId);
                if (albumPageInfo2 != null) {
                    albumPageInfo2.setNextOffset(albumPageInfoLIZ.getNextOffset());
                }
            }
        }
        ((CustomAlbumViewModel) aConsumerS129S0100000_42.l0).f.postValue(CustomAlbumViewModel.RequestStatus.SUCCESS);
        ((CustomAlbumViewModel) aConsumerS129S0100000_42.l0).g.postValue(c16h8.LJFF());
        ((CustomAlbumViewModel) aConsumerS129S0100000_42.l0).n.postValue(new C20789016Gn(c16h8.LJII(), c16h8.LJI()));
        ((CustomAlbumViewModel) aConsumerS129S0100000_42.l0).o.postValue(new C20789016Gn(c16h8.LIZJ(), c16h8.LIZIZ()));
        CustomAlbumViewModel customAlbumViewModel2 = (CustomAlbumViewModel) aConsumerS129S0100000_42.l0;
        String strLJ = c16h8.LJ();
        String str = "";
        if (strLJ == null) {
            strLJ = "";
        }
        customAlbumViewModel2.getClass();
        customAlbumViewModel2.p = strLJ;
        CustomAlbumViewModel customAlbumViewModel3 = (CustomAlbumViewModel) aConsumerS129S0100000_42.l0;
        String strLIZLLL = c16h8.LIZLLL();
        if (strLIZLLL != null) {
            str = strLIZLLL;
        }
        customAlbumViewModel3.getClass();
        customAlbumViewModel3.q = str;
    }
}
