package com.bytedance.android.live.revenue.service.profit;

import X.C12M5;
import X.C2520509nU;
import X.InterfaceC1148620ft3;
import X.InterfaceC1576470r18;
import com.bytedance.android.live.profit.api.IProfitServiceExternal;
import com.bytedance.android.live.revenue.service.base.RevenueExposedWrapperBase;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ProfitServiceWrapper extends RevenueExposedWrapperBase<InterfaceC1148620ft3> implements IProfitServiceExternal {
    public ProfitServiceWrapper() {
        super(InterfaceC1148620ft3.class);
    }

    @Override // com.bytedance.android.live.profit.api.IProfitServiceExternal
    public InterfaceC1576470r18 getPrivilegeSlardarMonitor() {
        return getRealInstance().getPrivilegeSlardarMonitor();
    }

    @Override // com.bytedance.android.live.profit.api.IProfitServiceExternal
    public void showVipEmojiTemplatePanel(String requestPage, String authorId) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        getRealInstance().showVipEmojiTemplatePanel(requestPage, authorId);
    }

    @Override // com.bytedance.android.live.profit.api.IProfitServiceExternal
    public Single<C12M5<C2520509nU>> uploadVipCustomEmoji(int i, String authorId, MultipartTypedOutput typedOutput) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(typedOutput, "typedOutput");
        return getRealInstance().uploadVipCustomEmoji(i, authorId, typedOutput);
    }
}
