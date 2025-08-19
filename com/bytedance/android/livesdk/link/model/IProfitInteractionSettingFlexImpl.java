package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267640AUd;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IProfitInteractionSettingFlexImpl extends FlexModelBase<IProfitInteractionSetting> implements IProfitInteractionSetting, C07WH {
    public final boolean hideInteractionScore;

    public IProfitInteractionSettingFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IProfitInteractionSetting.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitInteractionSetting
    public boolean getHideInteractionScore() {
        FlexDataNode dataNode = getDataNode();
        IProfitInteractionSetting.Companion.getClass();
        return ((Boolean) dataNode.get(C267640AUd.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IProfitInteractionSettingFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IProfitInteractionSetting.Companion.getClass();
        dataNode.initWith(reader, C267640AUd.LIZJ);
    }
}
