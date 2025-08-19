package Y;

import android.os.Bundle;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class AObjectS118S0000000_24 implements Function1 {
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
            default:
                return null;
        }
    }

    public AObjectS118S0000000_24(int i) {
        this.$t = i;
    }

    public static final Object invoke$2(AObjectS118S0000000_24 aObjectS118S0000000_24, Object obj) {
        return Boolean.TRUE;
    }

    public static final Object invoke$3(AObjectS118S0000000_24 aObjectS118S0000000_24, Object obj) {
        return Boolean.TRUE;
    }

    public static final Object invoke$0(AObjectS118S0000000_24 aObjectS118S0000000_24, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        FragmentBundleDataDelegateKt.put(bundle, "video_live_photo_tag", UGCMonitor.TYPE_VIDEO);
        return UGCMonitor.TYPE_VIDEO;
    }

    public static final Object invoke$1(AObjectS118S0000000_24 aObjectS118S0000000_24, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        FragmentBundleDataDelegateKt.put(bundle, "video_live_photo_tag", "live_photo");
        return "live_photo";
    }
}
