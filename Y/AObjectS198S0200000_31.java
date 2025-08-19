package Y;

import X.C0CU1;
import X.C1556020qU9;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.vmsdk.VmSdkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public class AObjectS198S0200000_31 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS198S0200000_31 aObjectS198S0200000_31, Object obj) {
        Aweme aweme = (Aweme) aObjectS198S0200000_31.l0;
        ComponentCallbacks2 componentCallbacks2 = (Activity) aObjectS198S0200000_31.l1;
        C1556020qU9 c1556020qU9 = (C1556020qU9) obj;
        c1556020qU9.LIZ(AwemeRawAdExtensions.LIZIZ(aweme).getLightWebUrl());
        c1556020qU9.LIZIZ = (LifecycleOwner) componentCallbacks2;
        c1556020qU9.LIZJ = aweme;
        return null;
    }

    public static final Object invoke$0(AObjectS198S0200000_31 aObjectS198S0200000_31, Object obj) {
        String string;
        boolean z;
        VmSdkService vmSdkService = (VmSdkService) aObjectS198S0200000_31.l0;
        C0CU1 c0cu1 = (C0CU1) aObjectS198S0200000_31.l1;
        Response response = (Response) obj;
        vmSdkService.getClass();
        if (response != null) {
            byte[] bArrProvideBytes = response.provideBytes();
            if (bArrProvideBytes != null) {
                String strLIZIZ = response.LIZIZ();
                if (bArrProvideBytes.length > 0) {
                    try {
                        if (strLIZIZ == null || strLIZIZ.isEmpty()) {
                            strLIZIZ = "utf-8";
                        }
                        String str = new String(bArrProvideBytes, strLIZIZ);
                        if (!str.isEmpty()) {
                            String sourceType = response.getSourceType(response.getFrom());
                            if (response.getFrom() == ResourceFrom.GECKO) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c0cu1.LIZ(response.getVersion(), str, sourceType, null, response.getSourceType(response.getFrom()), z);
                            return null;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.co.vms.vms1", "reascr2", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            string = response.getErrorInfo().toString();
        } else {
            string = null;
        }
        c0cu1.LIZ(0L, null, null, string, "", false);
        return null;
    }

    public AObjectS198S0200000_31(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
