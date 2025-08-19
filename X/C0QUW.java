package X;

import com.bytedance.ilasdk.jni.Asset;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QUW, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0QUW extends C0QUU {
    public final Asset LIZIZ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0QUW(Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        String asset_id_ = asset.getAsset_id_();
        Intrinsics.checkNotNullExpressionValue(asset_id_, "getAsset_id_(...)");
        super(asset_id_);
        this.LIZIZ = asset;
    }
}
