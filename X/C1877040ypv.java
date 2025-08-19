package X;

import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.CustomizedEffectDeleteResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ypv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877040ypv implements IEffectPlatformBaseListener<CustomizedEffectDeleteResponse> {
    public final /* synthetic */ Function3<Long, String, Integer, Unit> LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ Function1<Long, Unit> LIZJ;

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onSuccess(CustomizedEffectDeleteResponse customizedEffectDeleteResponse) {
        CustomizedEffectDeleteResponse response = customizedEffectDeleteResponse;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getStatus_code() == 0) {
            this.LIZJ.invoke(Long.valueOf(this.LIZIZ));
            return;
        }
        Function3<Long, String, Integer, Unit> function3 = this.LIZ;
        Long lValueOf = Long.valueOf(this.LIZIZ);
        String message = response.getMessage();
        if (message == null) {
            message = "";
        }
        function3.invoke(lValueOf, message, Integer.valueOf(response.getStatus_code()));
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onFail(CustomizedEffectDeleteResponse customizedEffectDeleteResponse, ExceptionResult exception) {
        CustomizedEffectDeleteResponse customizedEffectDeleteResponse2 = customizedEffectDeleteResponse;
        Intrinsics.checkNotNullParameter(exception, "exception");
        Function3<Long, String, Integer, Unit> function3 = this.LIZ;
        Long lValueOf = Long.valueOf(this.LIZIZ);
        String message = exception.LIZIZ;
        if (message == null && (customizedEffectDeleteResponse2 == null || (message = customizedEffectDeleteResponse2.getMessage()) == null)) {
            message = "";
        }
        function3.invoke(lValueOf, message, Integer.valueOf(exception.LIZ));
    }

    public C1877040ypv(long j, Function1 function1, Function3 function3) {
        this.LIZ = function3;
        this.LIZIZ = j;
        this.LIZJ = function1;
    }
}
