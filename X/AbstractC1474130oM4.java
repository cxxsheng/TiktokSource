package X;

import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oM4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1474130oM4 {
    public final /* synthetic */ C639570Ow4 LIZ;
    public final OpenPlatformContext LIZIZ;
    public final Queue<Long> LIZJ;
    public final String LIZLLL;
    public final List<String> LJ;

    public final void LIZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.LIZ.LIZ(disposable);
    }

    public abstract void LIZIZ(JSONObject jSONObject, C1474160oM7 c1474160oM7);

    public abstract String LIZJ();

    static {
        OpenApiErrorInfo.INCORRECT_PARAMS.getErrorCode();
    }

    public AbstractC1474130oM4(OpenPlatformContext openPlatformContext, Queue<Long> callHistory, String appId) {
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        Intrinsics.checkNotNullParameter(callHistory, "callHistory");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = new C639570Ow4();
        this.LIZIZ = openPlatformContext;
        this.LIZJ = callHistory;
        this.LIZLLL = appId;
        this.LJ = new ArrayList();
    }
}
