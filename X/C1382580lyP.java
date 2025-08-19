package X;

import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.core.TransDataExtKt$writeFile$2;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.core.TransDataExtKt$writeJsonData$2;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.core.TransDataExtKt$writeMsgData$3;
import java.io.OutputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.0lyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382580lyP {
    public static final Object LIZJ(OutputStream outputStream, C1382710lyc c1382710lyc, Continuation continuation) {
        String json = GsonProtectorUtils.toJson(C765970TuS.LIZIZ(), c1382710lyc);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new TransDataExtKt$writeMsgData$3(json, outputStream, null), continuation);
        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objWithContext = Unit.INSTANCE;
        }
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    public static final Object LIZ(String str, C1382610lyS c1382610lyS, OutputStream outputStream, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new TransDataExtKt$writeFile$2(str, c1382610lyS, 2, outputStream, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    public static final Object LIZIZ(C1383060lzB c1383060lzB, C1382680lyZ c1382680lyZ, String str, Continuation continuation) {
        String json = GsonProtectorUtils.toJson(C765970TuS.LIZIZ(), c1382680lyZ);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new TransDataExtKt$writeJsonData$2(str, json, c1383060lzB, null), continuation);
        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objWithContext = Unit.INSTANCE;
        }
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
