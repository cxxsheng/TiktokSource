package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jcs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500270Jcs {
    @JvmStatic
    public static final void LIZ(C0KK3 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(data.LIZJ);
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        Creation creation = CreationDslKt.creation(new ALambdaS137S1100000_12(data, strRelease, 44));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(data.LIZIZ);
        asyncServiceAsyncSpi.execute(new ALambdaS94S1200000_12(data, strRelease, creation, 21));
    }
}
