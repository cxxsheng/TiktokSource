package com.bytedance.android.live.wallet.model.queryorder;

import X.C07WH;
import X.C0A4W;
import X.C0A4Y;
import X.C21248617yr;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainQueryOrderExtraExtensionImpl extends ModelExtensionBase<IQueryOrderExtra, IMainQueryOrderExtra> implements IMainQueryOrderExtra, C07WH {
    public final String successToastMsg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainQueryOrderExtraExtensionImpl(IQueryOrderExtra flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final String getCoupon() {
        return getFlexInstance().getCoupon();
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final String getCouponDescription() {
        return getFlexInstance().getCouponDescription();
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final List<C0A4W> getCouponDetail() {
        return getFlexInstance().getCouponDetail();
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final long getDeductAmount() {
        return getFlexInstance().getDeductAmount();
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final long getRebateAmount() {
        return getFlexInstance().getRebateAmount();
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final String getRebateMessage() {
        return getFlexInstance().getRebateMessage();
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final int getStatus() {
        return getFlexInstance().getStatus();
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final void setCoupon(String str) {
        getFlexInstance().setCoupon(str);
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final void setCouponDescription(String str) {
        getFlexInstance().setCouponDescription(str);
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final void setCouponDetail(List<? extends C0A4W> list) {
        getFlexInstance().setCouponDetail(list);
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final void setDeductAmount(long j) {
        getFlexInstance().setDeductAmount(j);
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final void setRebateAmount(long j) {
        getFlexInstance().setRebateAmount(j);
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final void setRebateMessage(String str) {
        getFlexInstance().setRebateMessage(str);
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public final void setStatus(int i) {
        getFlexInstance().setStatus(i);
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public IMainQueryOrderExtra asMain() {
        return (IMainQueryOrderExtra) castToOrNull(IMainQueryOrderExtra.class);
    }

    public IMainQueryOrderExtraExtensionImpl() {
        this((IQueryOrderExtra) ((FlexModel) C21248617yr.LIZLLL(IQueryOrderExtra.class)));
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IMainQueryOrderExtra
    public String getSuccessToastMsg() {
        FlexDataNode dataNode = getDataNode();
        IMainQueryOrderExtra.Companion.getClass();
        return (String) dataNode.get(C0A4Y.LIZIZ, null);
    }
}
