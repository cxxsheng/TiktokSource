package Y;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public class AObjectS278S0000000_39 implements Function2 {
    public final int $t;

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

    public AObjectS278S0000000_39(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS278S0000000_39 aObjectS278S0000000_39, Object obj, Object obj2) {
        boolean z;
        if (((IXPlayApiForLive.IResolutionInfo) obj).getBitRate() < ((IXPlayApiForLive.IResolutionInfo) obj2).getBitRate()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$1(AObjectS278S0000000_39 aObjectS278S0000000_39, Object obj, Object obj2) {
        boolean z;
        if (((IXPlayApiForLive.IResolutionInfo) obj).getBitRate() > ((IXPlayApiForLive.IResolutionInfo) obj2).getBitRate()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
