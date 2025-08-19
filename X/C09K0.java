package X;

import com.bytedance.dux.banner.BannerData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09K0, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09K0 implements C09J1, BannerData, QModel {
    public final EntItemStruct a;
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

    @Override // X.C09J1
    public final int getBannerItemSize() {
        return this.b;
    }

    @Override // X.C09J1
    public final EntItemStruct getBlockItem() {
        return this.a;
    }

    @Override // X.C09J1
    public final String getLogPbString() {
        return this.c;
    }

    public C09K0(EntItemStruct blockItem, int i, String str) {
        Intrinsics.checkNotNullParameter(blockItem, "blockItem");
        this.a = blockItem;
        this.b = i;
        this.c = str;
    }
}
