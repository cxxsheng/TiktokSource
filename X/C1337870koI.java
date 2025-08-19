package X;

import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0koI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337870koI {
    public static final /* synthetic */ int LIZ = 0;

    public static IExternalService LIZIZ() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
    }

    public static void LIZ(final Function1 deal) {
        Intrinsics.checkNotNullParameter(deal, "deal");
        IExternalService.Companion.asyncSpi(null).execute(new Function1<IExternalService, Object>() { // from class: com.ss.android.ugc.aweme.music.helper.ExternalServiceHelper$async$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                return deal.invoke(execute);
            }
        }).onSuccess(new ALambdaS903S0100000_19((Function1) null, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 525));
    }
}
