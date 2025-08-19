package X;

import com.bytedance.dux.banner.BannerData;
import com.ss.android.ugc.aweme.aigc.model.AICreationInfiniAvatar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GQK implements BannerData {
    public final AICreationInfiniAvatar a;
    public final String b;

    @Override // com.bytedance.dux.banner.BannerData
    public final String getHolderKey() {
        return this.b;
    }

    public C0GQK(AICreationInfiniAvatar infiniAvatar) {
        C0GXN c0gxn = C419890GRs.i;
        Intrinsics.checkNotNullParameter(infiniAvatar, "infiniAvatar");
        this.a = infiniAvatar;
        this.b = "infini_avatar";
    }
}
