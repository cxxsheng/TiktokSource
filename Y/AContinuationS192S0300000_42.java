package Y;

import X.C1155710g4U;
import X.C16LP;
import X.C20648415kF;
import X.C20706315ta;
import X.C20706415tb;
import X.C20714915uy;
import X.C20716515vE;
import X.C553401yz;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandObserver;
import com.ss.android.ugc.aweme.backflow.command.CommandObserver$checkClipboardPermission$1;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.bridge.ShareAwemeIMMethod;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.aweme.qrcode.data.BusinessInfoConfig;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.qrcode.presenter.QRCodeScanPresenterV2;
import com.ss.android.ugc.aweme.qrcode.presenter.ScanSuccessObj;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class AContinuationS192S0300000_42 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS192S0300000_42 aContinuationS192S0300000_42, Task task) {
        CommandObserver commandObserver = CommandObserver.j;
        ((CommandObserver) aContinuationS192S0300000_42.l0).f = C20716515vE.LIZJ((Context) aContinuationS192S0300000_42.l1);
        CommandObserver commandObserver2 = (CommandObserver) aContinuationS192S0300000_42.l0;
        ClipboardManager clipboardManager = commandObserver2.f;
        Context context = (Context) aContinuationS192S0300000_42.l1;
        Bundle bundle = (Bundle) aContinuationS192S0300000_42.l2;
        if (!CommandObserver.LIZ(bundle)) {
            C20648415kF.LIZIZ(15, new JSONObject());
        } else {
            if (clipboardManager == null) {
                CommandObserver.k = false;
                HashMap map = new HashMap(1);
                map.put("msg", "clipboardManager == null");
                C1155710g4U.LIZ("check can reflow", map);
                CrashlyticsWrapper.log(4, "CommandObserver", "clipboardManager == null, return");
                return null;
            }
            C20706415tb c20706415tbLIZ = C20706315ta.LIZ(new CommandObserver$checkClipboardPermission$1(commandObserver2, null, bundle, context));
            commandObserver2.b = c20706415tbLIZ;
            if (c20706415tbLIZ != null) {
                Intrinsics.checkNotNull(c20706415tbLIZ);
                c20706415tbLIZ.LIZ();
                return null;
            }
        }
        return null;
    }

    public static final Object then$1(AContinuationS192S0300000_42 aContinuationS192S0300000_42, Task task) {
        Aweme aweme = (Aweme) task.getResult();
        if (!task.isFaulted() && aweme != null) {
            AwemePreloadMemoryCacheModel.LJ(aweme);
            ((ShareAwemeIMMethod) aContinuationS192S0300000_42.l0).LIZLLL((C16LP) aContinuationS192S0300000_42.l1, aweme, (CompletionBlock) aContinuationS192S0300000_42.l2);
        } else {
            CompletionBlock.DefaultImpls.onFailure$default((CompletionBlock) aContinuationS192S0300000_42.l2, 0, null, null, 6, null);
            C553401yz.LIZ(1, ((ShareAwemeIMMethod) aContinuationS192S0300000_42.l0).a, System.currentTimeMillis() - ((ShareAwemeIMMethod) aContinuationS192S0300000_42.l0).d, null, null, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS192S0300000_42 aContinuationS192S0300000_42, Task task) {
        BusinessInfoConfig.LIZ();
        ScanSuccessObj scanSuccessObj = (ScanSuccessObj) aContinuationS192S0300000_42.l0;
        C20714915uy c20714915uy = new C20714915uy(scanSuccessObj.LIZJ, scanSuccessObj.LIZIZ, (ScanFrom) aContinuationS192S0300000_42.l1, scanSuccessObj.LIZLLL);
        String str = ((ScanSuccessObj) aContinuationS192S0300000_42.l0).LIZJ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c20714915uy.LJI = str;
        ((QRCodeScanPresenterV2) aContinuationS192S0300000_42.l2).LJ.LIZ(c20714915uy);
        ((QRCodeScanPresenterV2) aContinuationS192S0300000_42.l2).getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("scan_text", c20714915uy.LJI);
        eventMapBuilderNewBuilder.appendParam("route_text", c20714915uy.LIZ);
        eventMapBuilderNewBuilder.appendParam("qr_type", c20714915uy.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("intercept", Boolean.valueOf(c20714915uy.LJFF));
        eventMapBuilderNewBuilder.appendParam("intercept_type", c20714915uy.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("verify_seclink", Boolean.valueOf(c20714915uy.LJII));
        eventMapBuilderNewBuilder.appendParam("duration_seclink", c20714915uy.LJIIIIZZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_scan_verify", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.presenter.QRCodeScanPresenterV2", "com.ss.android.ugc.aweme.qrcode.presenter.QRCodeScanPresenterV2", "mobScannedMonitor", "(Lcom/ss/android/ugc/aweme/qrcode/model/ProcessResult;)V", "0");
        return c20714915uy;
    }

    public AContinuationS192S0300000_42(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
