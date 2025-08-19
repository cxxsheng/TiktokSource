package Y;

import X.AbstractC1859050yMu;
import X.C1748690vUu;
import X.C1754790vek;
import X.InterfaceC559030LpS;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class AObjectS339S0200000_34 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS339S0200000_34 aObjectS339S0200000_34) {
        ((C1754790vek) aObjectS339S0200000_34.l1).LJLLI((AbstractC1859050yMu) aObjectS339S0200000_34.l0, "slide_left");
        return null;
    }

    public static final Object invoke$2(AObjectS339S0200000_34 aObjectS339S0200000_34) {
        ((Map) aObjectS339S0200000_34.l1).putAll(PlatformAbility.LIZIZ.getHostEnv().LJIJ((Context) aObjectS339S0200000_34.l0));
        return null;
    }

    public static final Object invoke$0(AObjectS339S0200000_34 aObjectS339S0200000_34) {
        Object objCreateFailure;
        int iIntValue;
        Message message = (Message) aObjectS339S0200000_34.l0;
        InterfaceC559030LpS interfaceC559030LpS = (InterfaceC559030LpS) aObjectS339S0200000_34.l1;
        PlatformAbility.LIZIZ.getHostEnv().LJII(message);
        interfaceC559030LpS.LJIL(1, "supported_on_saas");
        interfaceC559030LpS.LJIL(message.getMsgType(), "raw_msg_type");
        try {
            String strOptString = new JSONObject(message.getContent()).optString("aweType");
            if (!C1748690vUu.LIZ(strOptString) || strOptString == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = Integer.valueOf(Integer.parseInt(strOptString));
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.co.com340", "gcon2awe5ty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        interfaceC559030LpS.LJIL(iIntValue, "raw_awe_type");
        return null;
    }

    public AObjectS339S0200000_34(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
