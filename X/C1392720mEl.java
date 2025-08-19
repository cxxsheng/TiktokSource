package X;

import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.CustomizedEffectUpdateResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392720mEl implements IEffectPlatformBaseListener<CustomizedEffectUpdateResponse> {
    public final /* synthetic */ Function1<Integer, Unit> LIZ;
    public final /* synthetic */ Function1<Integer, Unit> LIZIZ;

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onSuccess(CustomizedEffectUpdateResponse customizedEffectUpdateResponse) {
        CustomizedEffectUpdateResponse response = customizedEffectUpdateResponse;
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZIZ.invoke(Integer.valueOf(response.getStatus_code()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1392720mEl(Function1<? super Integer, Unit> function1, Function1<? super Integer, Unit> function12) {
        this.LIZ = function1;
        this.LIZIZ = function12;
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onFail(CustomizedEffectUpdateResponse customizedEffectUpdateResponse, ExceptionResult exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.LIZ.invoke(Integer.valueOf(exception.LIZ));
    }
}
