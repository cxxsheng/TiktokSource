package Y;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import java.util.concurrent.Callable;

/* loaded from: classes4.dex */
public class ACallableS9S0102000_11 implements Callable {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS9S0102000_11 aCallableS9S0102000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("pre_generate_ttcode", 0);
        extraBuilder.kv("url", ((MiniAppMetaInfo) aCallableS9S0102000_11.l0).getRequestUrl());
        extraBuilder.kv("from_process", Integer.valueOf(aCallableS9S0102000_11.i1));
        extraBuilder.kv("request_type", Integer.valueOf(aCallableS9S0102000_11.i2));
        return extraBuilder.build();
    }

    public static final Object call$1(ACallableS9S0102000_11 aCallableS9S0102000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("pre_generate_ttcode", 0);
        extraBuilder.kv("url", ((MiniAppMetaInfo) aCallableS9S0102000_11.l0).getRequestUrl());
        extraBuilder.kv("from_process", Integer.valueOf(aCallableS9S0102000_11.i1));
        extraBuilder.kv("request_type", Integer.valueOf(aCallableS9S0102000_11.i2));
        return extraBuilder.build();
    }

    public ACallableS9S0102000_11(MiniAppMetaInfo miniAppMetaInfo, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = miniAppMetaInfo;
        this.i1 = i;
        this.i2 = i2;
    }
}
