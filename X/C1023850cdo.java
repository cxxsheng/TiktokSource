package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.preload.api.IFamiliarVideoPreloadApiV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023850cdo {
    public static final IFamiliarVideoPreloadApiV2 LIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IFamiliarVideoPreloadApiV2.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (IFamiliarVideoPreloadApiV2) objCreate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058 A[PHI: r13
      0x0058: PHI (r13v6 java.lang.String) = (r13v0 java.lang.String), (r13v12 java.lang.String) binds: [B:18:0x0053, B:16:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList LIZ(X.C1023860cdp r15, boolean r16) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1023850cdo.LIZ(X.0cdp, boolean):com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList");
    }
}
