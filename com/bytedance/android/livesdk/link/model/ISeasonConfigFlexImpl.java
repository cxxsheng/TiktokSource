package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268010AVo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ISeasonConfigFlexImpl extends FlexModelBase<ISeasonConfig> implements ISeasonConfig, C07WH {
    public final Boolean seasonPointShowSwitch;
    public final Boolean userGradeShowSwitch;

    public ISeasonConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ISeasonConfig.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ISeasonConfig
    public Boolean getSeasonPointShowSwitch() {
        FlexDataNode dataNode = getDataNode();
        ISeasonConfig.Companion.getClass();
        return (Boolean) dataNode.get(C268010AVo.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISeasonConfig
    public Boolean getUserGradeShowSwitch() {
        FlexDataNode dataNode = getDataNode();
        ISeasonConfig.Companion.getClass();
        return (Boolean) dataNode.get(C268010AVo.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ISeasonConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ISeasonConfig.Companion.getClass();
        dataNode.initWith(reader, C268010AVo.LIZLLL);
    }
}
