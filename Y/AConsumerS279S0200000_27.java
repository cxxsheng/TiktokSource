package Y;

import X.C02AQ;
import X.C1262590iqs;
import X.C1262700ir3;
import X.C411050FxM;
import X.C444910HPy;
import X.RunnableC1241790iJK;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.drill.IPublishDrillService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishTestSupportTask;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class AConsumerS279S0200000_27 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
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
        }
    }

    public static final void accept$1(AConsumerS279S0200000_27 aConsumerS279S0200000_27, Object obj) {
        ((IFeedViewHolder) obj).updateStatisticInfo((Map) aConsumerS279S0200000_27.l0, ((C411050FxM) aConsumerS279S0200000_27.l1).LIZIZ);
    }

    public static final void accept$0(AConsumerS279S0200000_27 aConsumerS279S0200000_27, Object obj) {
        C1262590iqs this$0 = (C1262590iqs) aConsumerS279S0200000_27.l0;
        C1262700ir3 _uploaderInfo = (C1262700ir3) aConsumerS279S0200000_27.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(_uploaderInfo, "$_uploaderInfo");
        this$0.LIZIZ.decrementAndGet();
        C444910HPy.LIZJ(_uploaderInfo.LIZLLL);
    }

    public static final void accept$2(AConsumerS279S0200000_27 aConsumerS279S0200000_27, Object obj) {
        RunnableC1241790iJK runnableC1241790iJK = (RunnableC1241790iJK) aConsumerS279S0200000_27.l0;
        File file = (File) aConsumerS279S0200000_27.l1;
        runnableC1241790iJK.getClass();
        if (((Boolean) obj).booleanValue() && file.exists()) {
            FileUtils.LJIIZILJ(file);
        }
    }

    public static final void accept$3(AConsumerS279S0200000_27 aConsumerS279S0200000_27, Object obj) {
        IPublishDrillService iPublishDrillService;
        PublishTestSupportTask publishTestSupportTask = (PublishTestSupportTask) aConsumerS279S0200000_27.l0;
        Context context = (Context) aConsumerS279S0200000_27.l1;
        publishTestSupportTask.getClass();
        try {
            String string = C02AQ.LIZ("strategy_platform_test_data").getValue().toString();
            if (!TextUtils.isEmpty(string) && (iPublishDrillService = publishTestSupportTask.a) != null) {
                iPublishDrillService.LIZ(context, string);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.pub1.pub3", "lam139pla1tes4", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public AConsumerS279S0200000_27(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
