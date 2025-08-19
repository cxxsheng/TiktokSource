package com.bytedance.android.live.recharge.platform.business.model.diamond;

import X.C07WH;
import X.C21148717ik;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class CouponBarInfoFlexImpl extends FlexModelBase<CouponBarInfo> implements CouponBarInfo, C07WH {
    public final Boolean canClick;
    public final String desc;
    public final Integer descStyle;
    public final String title;

    public CouponBarInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(CouponBarInfo.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo
    public Boolean getCanClick() {
        FlexDataNode dataNode = getDataNode();
        CouponBarInfo.Companion.getClass();
        return (Boolean) dataNode.get(C21148717ik.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo
    public String getDesc() {
        FlexDataNode dataNode = getDataNode();
        CouponBarInfo.Companion.getClass();
        return (String) dataNode.get(C21148717ik.LIZJ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo
    public Integer getDescStyle() {
        FlexDataNode dataNode = getDataNode();
        CouponBarInfo.Companion.getClass();
        return (Integer) dataNode.get(C21148717ik.LJ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        CouponBarInfo.Companion.getClass();
        return (String) dataNode.get(C21148717ik.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CouponBarInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        CouponBarInfo.Companion.getClass();
        dataNode.initWith(reader, C21148717ik.LJFF);
    }
}
