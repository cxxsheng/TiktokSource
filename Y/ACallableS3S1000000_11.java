package Y;

import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import java.util.concurrent.Callable;

/* loaded from: classes4.dex */
public class ACallableS3S1000000_11 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS3S1000000_11 aCallableS3S1000000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("name", aCallableS3S1000000_11.s0);
        return extraBuilder.build();
    }

    public static final Object call$1(ACallableS3S1000000_11 aCallableS3S1000000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("name", aCallableS3S1000000_11.s0);
        return extraBuilder.build();
    }

    public static final Object call$2(ACallableS3S1000000_11 aCallableS3S1000000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("file_path", aCallableS3S1000000_11.s0);
        return extraBuilder.build();
    }

    public static final Object call$3(ACallableS3S1000000_11 aCallableS3S1000000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("file_path", aCallableS3S1000000_11.s0);
        return extraBuilder.build();
    }

    public static final Object call$4(ACallableS3S1000000_11 aCallableS3S1000000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("name", aCallableS3S1000000_11.s0);
        return extraBuilder.build();
    }

    public static final Object call$5(ACallableS3S1000000_11 aCallableS3S1000000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("name", aCallableS3S1000000_11.s0);
        return extraBuilder.build();
    }

    public static final Object call$6(ACallableS3S1000000_11 aCallableS3S1000000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("launch_type", aCallableS3S1000000_11.s0);
        return extraBuilder.build();
    }

    public static final Object call$7(ACallableS3S1000000_11 aCallableS3S1000000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("file_path", aCallableS3S1000000_11.s0);
        return extraBuilder.build();
    }

    public static final Object call$8(ACallableS3S1000000_11 aCallableS3S1000000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("file_path", aCallableS3S1000000_11.s0);
        return extraBuilder.build();
    }

    public ACallableS3S1000000_11(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
