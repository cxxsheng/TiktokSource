package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AU8;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorUpdateLinkmicConfigContentFlexImpl extends FlexModelBase<IAnchorUpdateLinkmicConfigContent> implements IAnchorUpdateLinkmicConfigContent, C07WH {
    public final boolean forbidApplyFromOther;
    public final boolean forbidInviteByGeneral;

    public IAnchorUpdateLinkmicConfigContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorUpdateLinkmicConfigContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorUpdateLinkmicConfigContent
    public boolean getForbidApplyFromOther() {
        FlexDataNode dataNode = getDataNode();
        IAnchorUpdateLinkmicConfigContent.Companion.getClass();
        return ((Boolean) dataNode.get(C0AU8.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorUpdateLinkmicConfigContent
    public boolean getForbidInviteByGeneral() {
        FlexDataNode dataNode = getDataNode();
        IAnchorUpdateLinkmicConfigContent.Companion.getClass();
        return ((Boolean) dataNode.get(C0AU8.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorUpdateLinkmicConfigContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAnchorUpdateLinkmicConfigContent.Companion.getClass();
        dataNode.initWith(reader, C0AU8.LIZLLL);
    }
}
