package X;

import android.webkit.WebResourceResponse;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0peb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524060peb extends AbstractC1523690pe0 {
    public WebResourceResponse LIZIZ;
    public final Lazy LIZJ;

    public C1524060peb() {
        this(0);
    }

    public final Boolean LJI() {
        Object obj = ((LinkedHashMap) this.LIZ).get("use_origin_network");
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (JSONObject) this.LIZJ.getValue();
    }

    public C1524060peb(int i) {
        this.LIZIZ = null;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 157));
    }
}
