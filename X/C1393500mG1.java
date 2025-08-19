package X;

import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import java.util.List;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mG1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393500mG1 {
    public final C0GDR LIZ;
    public final C1393390mFq LIZIZ;

    public final InterfaceC1393240mFb LIZ() {
        return this.LIZIZ.LIZ;
    }

    public C1393500mG1(C0GU1 effectPlatform, int i, BeautyFilterConfig beautyFilterConfig, C1393310mFi beautyPersistenceManager) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(beautyPersistenceManager, "beautyPersistenceManager");
        this.LIZ = effectPlatform;
        beautyFilterConfig = beautyFilterConfig == null ? new BeautyFilterConfig(i, "", true) : beautyFilterConfig;
        beautyFilterConfig.setAutoApplyBeauty(true);
        C1393390mFq c1393390mFqLIZ = C1393370mFo.LIZ("EditBeautyHelper", beautyFilterConfig, beautyPersistenceManager, new ALambdaS860S0100000_29(this, 1178));
        this.LIZIZ = c1393390mFqLIZ;
        c1393390mFqLIZ.LIZ("composer1", new InterfaceC1392940mF7() { // from class: X.0mGk
            @Override // X.InterfaceC1392940mF7
            public final void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.InterfaceC1392940mF7
            public final void onSuccess(List<BeautyCategory> response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }
        });
    }
}
