package Y;

import X.InterfaceC699930RQu;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class AObjectS103S0000000_6 implements Function1 {
    public final int $t;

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
            default:
                return null;
        }
    }

    public AObjectS103S0000000_6(int i) {
        this.$t = i;
    }

    public static final Object invoke$4(AObjectS103S0000000_6 aObjectS103S0000000_6, Object obj) {
        Throwable obj2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS103S0000000_6 aObjectS103S0000000_6, Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() != 0) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPreviewAsync ret = ");
            sb.append(num);
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS103S0000000_6 aObjectS103S0000000_6, Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() != 0) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopPreviewAsync ret = ");
            sb.append(num);
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS103S0000000_6 aObjectS103S0000000_6, Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() != 0) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopPreviewAsync ret = ");
            sb.append(num);
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS103S0000000_6 aObjectS103S0000000_6, Object obj) {
        boolean z;
        JSONObject jsonObject = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (!Intrinsics.areEqual(jsonObject.optString("source"), "TTLiveSDK_Android") && !Intrinsics.areEqual(jsonObject.optString("source"), "TTLiveSDK_IOS") && !Intrinsics.areEqual(jsonObject.optString("source"), "TTLiveSDK_Windows")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
