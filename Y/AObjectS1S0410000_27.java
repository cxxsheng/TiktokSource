package Y;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.ss.android.ugc.aweme.app.DeepLinkImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public class AObjectS1S0410000_27 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    public static final Object invoke$0(AObjectS1S0410000_27 aObjectS1S0410000_27, Object obj) {
        return ((DeepLinkImpl) aObjectS1S0410000_27.l0).lambda$deeplink$1((Intent) aObjectS1S0410000_27.l1, (Context) aObjectS1S0410000_27.l2, (DeepLinkEnv$FromScene) aObjectS1S0410000_27.l3, aObjectS1S0410000_27.z4, (Uri) obj);
    }

    public static final Object invoke$1(AObjectS1S0410000_27 aObjectS1S0410000_27, Object obj) {
        return ((DeepLinkImpl) aObjectS1S0410000_27.l0).lambda$deeplink$2((Intent) aObjectS1S0410000_27.l1, (Context) aObjectS1S0410000_27.l2, (DeepLinkEnv$FromScene) aObjectS1S0410000_27.l3, aObjectS1S0410000_27.z4, (Uri) obj);
    }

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

    public AObjectS1S0410000_27(DeepLinkImpl deepLinkImpl, Intent intent, Context context, DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z, int i) {
        this.$t = i;
        this.l0 = deepLinkImpl;
        this.l1 = intent;
        this.l2 = context;
        this.l3 = deepLinkEnv$FromScene;
        this.z4 = z;
    }
}
