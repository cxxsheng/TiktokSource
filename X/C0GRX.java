package X;

import com.bytedance.dux.banner.BannerData;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GRX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GRX implements BannerData {
    public final String a;
    public final ImageUrlStruct b;

    @Override // com.bytedance.dux.banner.BannerData
    public final String getHolderKey() {
        return this.a;
    }

    public C0GRX(ImageUrlStruct imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.a = "_multi_lora_item";
        this.b = imageUrl;
    }
}
