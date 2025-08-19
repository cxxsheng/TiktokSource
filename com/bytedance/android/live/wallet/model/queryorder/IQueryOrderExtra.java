package com.bytedance.android.live.wallet.model.queryorder;

import X.C0A4W;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IQueryOrderExtra extends FlexModel<IQueryOrderExtra> {
    IMainQueryOrderExtra asMain();

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getCoupon();

    String getCouponDescription();

    List<C0A4W> getCouponDetail();

    long getDeductAmount();

    long getRebateAmount();

    String getRebateMessage();

    int getStatus();

    void setCoupon(String str);

    void setCouponDescription(String str);

    void setCouponDetail(List<? extends C0A4W> list);

    void setDeductAmount(long j);

    void setRebateAmount(long j);

    void setRebateMessage(String str);

    void setStatus(int i);
}
