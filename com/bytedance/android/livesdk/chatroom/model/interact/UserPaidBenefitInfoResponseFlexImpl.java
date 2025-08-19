package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A5A;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class UserPaidBenefitInfoResponseFlexImpl extends FlexModelBase<UserPaidBenefitInfoResponse> implements UserPaidBenefitInfoResponse, C07WH {
    public int discountMode;

    public UserPaidBenefitInfoResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(UserPaidBenefitInfoResponse.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.UserPaidBenefitInfoResponse
    public int getDiscountMode() {
        FlexDataNode dataNode = getDataNode();
        UserPaidBenefitInfoResponse.Companion.getClass();
        return ((Integer) dataNode.get(C0A5A.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserPaidBenefitInfoResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        UserPaidBenefitInfoResponse.Companion.getClass();
        dataNode.initWith(reader, C0A5A.LIZJ);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.UserPaidBenefitInfoResponse
    public void setDiscountMode(int i) {
        FlexDataNode dataNode = getDataNode();
        UserPaidBenefitInfoResponse.Companion.getClass();
        dataNode.set(C0A5A.LIZIZ, Integer.valueOf(i));
    }
}
