package Y;

import X.C20520415Bf;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceScannerHelper;
import com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes38.dex */
public class AObjectS751S0100000_42 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS751S0100000_42(CoroutineScope coroutineScope, int i) {
        this.$t = i;
        this.l0 = coroutineScope;
    }

    public static final Object invoke$1(AObjectS751S0100000_42 aObjectS751S0100000_42, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnFoundPadDeviceListener result=");
        sb.append(zBooleanValue);
        ALog.i("PadContinuePlayToast", StringBuilderCache.release(sb));
        DeviceScannerHelper.LJI.postValue(new C20520415Bf(zBooleanValue, (String) obj2));
        if (zBooleanValue) {
            DeviceScannerHelper.LIZ = true;
            Job job = DeviceScannerHelper.LIZJ;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS751S0100000_42 aObjectS751S0100000_42, Object obj, Object obj2) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str2 = (String) obj2;
        if (zBooleanValue) {
            DeviceScannerHelper.LJI.postValue(new C20520415Bf(zBooleanValue, str2));
            DeviceScannerHelper.LIZ = true;
            if (str2 == null) {
                str = "unknown";
            } else {
                str = "iPad";
                if (!StringsKt__StringsKt.contains((CharSequence) str2, (CharSequence) "iPad", true)) {
                    str = "Android Pad";
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("device_name", str);
            eventMapBuilderNewBuilder.appendParam("device_model", "");
            eventMapBuilderNewBuilder.appendParam("distance", "0");
            eventMapBuilderNewBuilder.appendParam("is_bound", 0);
            eventMapBuilderNewBuilder.appendParam("type", 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_pad_device_discovery", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceScannerHelper", "com.ss.android.ugc.aweme.pad_impl.device_connect.DeviceScannerHelper$beginScan$1$1", "invoke", "(ZLjava/lang/String;)V", "0");
            Job job = DeviceScannerHelper.LIZJ;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        } else {
            new BleScannerManager().LIZLLL(new AObjectS751S0100000_42((CoroutineScope) aObjectS751S0100000_42.l0, 1));
        }
        return Unit.INSTANCE;
    }
}
