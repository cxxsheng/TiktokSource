package Y;

import X.C0LWJ;
import X.C0X1W;
import X.C1343360kx9;
import X.C1344990kzm;
import X.C1345050kzs;
import X.C1348890l64;
import X.C1697090u9g;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LikeLayout;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class AObjectS319S0100000_28 implements Function1 {
    public final int $t;
    public Object l0;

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
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            default:
                return null;
        }
    }

    public AObjectS319S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        DetailAwemeListFragment detailAwemeListFragment = (DetailAwemeListFragment) aObjectS319S0100000_28.l0;
        detailAwemeListFragment.getClass();
        ((C0LWJ) obj).LIZ = detailAwemeListFragment;
        return null;
    }

    public static final Object invoke$6(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        ((Function1) aObjectS319S0100000_28.l0).invoke(obj);
        return Unit.INSTANCE;
    }

    public AObjectS319S0100000_28(DetailActivity detailActivity, int i) {
        this.$t = i;
        if (2 - i != 0) {
            this.l0 = detailActivity;
        } else {
            this.l0 = detailActivity;
        }
    }

    public static final Object invoke$0(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        LikeLayout likeLayout = (LikeLayout) aObjectS319S0100000_28.l0;
        CallScope callScope = (CallScope) obj;
        likeLayout.getClass();
        callScope.on(3, new AObjectS507S0100000_28(likeLayout, 0));
        return callScope.onDefault(new AObjectS507S0100000_28(likeLayout, 1));
    }

    public static final Object invoke$10(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aObjectS319S0100000_28.l0;
        CallScope callScope = (CallScope) obj;
        publishVideoJumpActivity.getClass();
        callScope.on(2, new AObjectS507S0100000_28(publishVideoJumpActivity, 15));
        return callScope.onDefault(new ARunnableS156S0000000_28(3));
    }

    public static final Object invoke$12(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        ((TextView) aObjectS319S0100000_28.l0).setBackground(new BitmapDrawable((Bitmap) obj));
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        ((TextView) aObjectS319S0100000_28.l0).setBackground(new BitmapDrawable((Bitmap) obj));
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        DetailActivity detailActivity = (DetailActivity) aObjectS319S0100000_28.l0;
        CallScope callScope = (CallScope) obj;
        detailActivity.getClass();
        callScope.on(2, new AObjectS504S0100000_25(detailActivity, 2));
        return callScope.onDefault(new AObjectS36S0000000_28(7));
    }

    public static final Object invoke$4(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new AObjectS495S0100000_13((Bundle) aObjectS319S0100000_28.l0, 0));
        return callScope.onDefault(new AObjectS36S0000000_28(8));
    }

    public static final Object invoke$5(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        ((EffectPlatformBuilder) obj).setRegion(((IExternalService) aObjectS319S0100000_28.l0).infoService().getRegion(16));
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("click_next", Long.valueOf(((C1343360kx9) aObjectS319S0100000_28.l0).LJJIIZI));
        return null;
    }

    public static final Object invoke$9(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        IPerfStepMonitor.IBuilder iBuilder = (IPerfStepMonitor.IBuilder) obj;
        iBuilder.step("click_next", Long.valueOf(((C1343360kx9) aObjectS319S0100000_28.l0).LJJIIZI));
        iBuilder.param("click_next", ((C1343360kx9) aObjectS319S0100000_28.l0).LJJIIZI);
        return null;
    }

    public static final Object invoke$2(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        if (MobExp.LIZ()) {
            DetailActivity detailActivity = (DetailActivity) aObjectS319S0100000_28.l0;
            eventMapBuilder.appendParam(C1697090u9g.LJII(detailActivity.e, "bar_stay_time", null, detailActivity.LJJLIIIJJI(), null, Boolean.FALSE));
            return null;
        }
        return null;
    }

    public static final Object invoke$11(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        int i;
        C1348890l64 c1348890l64 = (C1348890l64) aObjectS319S0100000_28.l0;
        Integer num = (Integer) obj;
        c1348890l64.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jumping edit page finish:");
        sb.append(num);
        CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb));
        TimonTransmit.android_app_Activity_runOnUiThread(c1348890l64.LJ, new ARunnableS364S0100000_28(c1348890l64, 32));
        if (c1348890l64.LJ.j4()) {
            PublishVideoJumpActivity publishVideoJumpActivity = c1348890l64.LJ;
            int iIntValue = num.intValue();
            publishVideoJumpActivity.getClass();
            if (iIntValue == 0) {
                i = 1;
            } else {
                i = 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ExternalShareConstant code:");
            sb2.append(iIntValue);
            String strRelease = StringBuilderCache.release(sb2);
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("activity_video_type", Integer.valueOf(publishVideoJumpActivity.z));
            int i2 = 1 ^ i;
            eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i2));
            eventJsonBuilderNewBuilder.addValuePair("duration", Long.valueOf(System.currentTimeMillis() - publishVideoJumpActivity.M));
            eventJsonBuilderNewBuilder.addValuePair("error_desc", strRelease);
            TerminalMonitor.monitorStatusRate("aweme_remote_resource_enter_editor_duration", i2, eventJsonBuilderNewBuilder.build());
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS319S0100000_28 aObjectS319S0100000_28, Object obj) {
        C1344990kzm c1344990kzm = (C1344990kzm) aObjectS319S0100000_28.l0;
        Integer num = (Integer) obj;
        c1344990kzm.getClass();
        if (num.intValue() != 2004 && num.intValue() != 2002) {
            if (num.intValue() == 2003) {
                Context context = c1344990kzm.LJ.LIZIZ;
                DmtToast.makeNegativeToast(context, context.getResources().getString(R.string.__res_0x7f116113)).show();
            } else if (num.intValue() == 2006) {
                Context context2 = c1344990kzm.LJ.LIZIZ;
                DmtToast.makeNegativeToast(context2, context2.getResources().getString(R.string.__res_0x7f112c92)).show();
            } else {
                Context context3 = c1344990kzm.LJ.LIZIZ;
                DmtToast.makeNegativeToast(context3, context3.getResources().getString(R.string.__res_0x7f116112)).show();
            }
        } else {
            Context context4 = c1344990kzm.LJ.LIZIZ;
            DmtToast.makeNegativeToast(context4, context4.getResources().getString(R.string.__res_0x7f116114)).show();
        }
        LoadingDialog loadingDialog = c1344990kzm.LJ.LIZ;
        if (loadingDialog != null) {
            C0X1W.LIZ(loadingDialog);
        }
        C1345050kzs c1345050kzs = c1344990kzm.LJ.LJI;
        if (c1345050kzs != null) {
            c1345050kzs.onFinish(num.intValue());
            return null;
        }
        return null;
    }
}
