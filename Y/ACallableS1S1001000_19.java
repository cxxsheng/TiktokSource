package Y;

import X.C1381380lwT;
import X.C821170W3c;
import X.C821200W3f;
import android.content.Context;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.contact.api.UploadContactsApi;
import com.ss.android.ugc.aweme.requestcombine.ColdLaunchRequestCombiner;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class ACallableS1S1001000_19 implements Callable {
    public final int $t;
    public int i1;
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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS1S1001000_19 aCallableS1S1001000_19) {
        if (C1381380lwT.LIZ()) {
            AObjectS6S1001000_19 aObjectS6S1001000_19 = new AObjectS6S1001000_19(aCallableS1S1001000_19.i1, aCallableS1S1001000_19.s0, 0);
            C821170W3c c821170W3c = new C821170W3c();
            aObjectS6S1001000_19.invoke(c821170W3c);
            UploadContactsApi.LIZ(new C821200W3f(c821170W3c));
            return null;
        }
        throw new RuntimeException("Privacy check no passed");
    }

    public static final Object call$1(ACallableS1S1001000_19 aCallableS1S1001000_19) {
        Context context = ColdLaunchRequestCombiner.LIZLLL;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        if (NetworkUtils.isNetworkAvailable(context)) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("errorDesc", aCallableS1S1001000_19.s0);
            eventJsonBuilderNewBuilder.addValuePair("requestCount", Integer.valueOf(aCallableS1S1001000_19.i1));
            TerminalMonitor.monitorStatusRate("combine_settings_monitor_service", 1, eventJsonBuilderNewBuilder.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS1S1001000_19 r10) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS1S1001000_19.call$2(Y.ACallableS1S1001000_19):java.lang.Object");
    }

    public ACallableS1S1001000_19(String str, int i) {
        this.$t = i;
        this.i1 = 3;
        this.s0 = str;
    }

    public ACallableS1S1001000_19(String str, int i, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}
