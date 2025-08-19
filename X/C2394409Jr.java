package X;

import com.bytedance.dux.banner.BannerData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2394409Jr implements InterfaceC2394209Jp, BannerData, QModel {
    public final BlockItem a;
    public final int b;
    public final String c;

    @Override // com.bytedance.dux.banner.BannerData
    public final String getHolderKey() {
        return "_image";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.InterfaceC2394209Jp
    public final int getBannerItemSize() {
        return this.b;
    }

    @Override // X.InterfaceC2394209Jp
    public final BlockItem getBlockItem() {
        return this.a;
    }

    @Override // X.InterfaceC2394209Jp
    public final String getLogPbString() {
        return this.c;
    }

    public C2394409Jr(BlockItem blockItem, int i, String str) {
        Intrinsics.checkNotNullParameter(blockItem, "blockItem");
        this.a = blockItem;
        this.b = i;
        this.c = str;
    }
}
