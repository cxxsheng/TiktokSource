package Y;

import X.C0I8O;
import X.C1260320inD;
import X.C2265801Dfb;
import android.content.Context;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.device.DeviceInfoReporter;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class AConsumerS98S0100000_10 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$0(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$1(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$12(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$13(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$14(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$3(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$4(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$5(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$6(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$7(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$8(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$9(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        ((Function1) aConsumerS98S0100000_10.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Object obj) throws Settings.SettingNotFoundException {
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
        }
    }

    public AConsumerS98S0100000_10(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void accept$10(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        C0I8O c0i8o = (C0I8O) aConsumerS98S0100000_10.l0;
        C1260320inD.LIZJ(c0i8o.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(c0i8o.LIZIZ);
    }

    public static final void accept$11(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) {
        C0I8O c0i8o = (C0I8O) aConsumerS98S0100000_10.l0;
        C1260320inD.LIZJ(c0i8o.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(c0i8o.LIZIZ);
    }

    public AConsumerS98S0100000_10(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$15(AConsumerS98S0100000_10 aConsumerS98S0100000_10, Object obj) throws Settings.SettingNotFoundException {
        int i = Settings.System.getInt(((Context) aConsumerS98S0100000_10.l0).getContentResolver(), "screen_brightness");
        int i2 = 1;
        if (Settings.System.getInt(((Context) aConsumerS98S0100000_10.l0).getContentResolver(), "screen_brightness_mode", 0) != 1) {
            i2 = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "light");
        eventMapBuilderNewBuilder.appendParam("light_percent", Float.valueOf((i * 1.0f) / DeviceInfoReporter.LIZIZ()));
        eventMapBuilderNewBuilder.appendParam("auto_adapt", i2);
        eventMapBuilderNewBuilder.appendParam("enter_from", C2265801Dfb.LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("perf_scene_change_report", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.device.DeviceInfoReporter", "com.ss.android.ugc.aweme.device.DeviceInfoReporter$3", "accept", "(Ljava/lang/Integer;)V", "0");
        DeviceInfoReporter.LJ = false;
    }
}
