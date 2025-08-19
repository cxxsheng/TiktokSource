package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUT;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ISubTabConfigFlexImpl extends FlexModelBase<ISubTabConfig> implements ISubTabConfig, C07WH {
    public final String borderColor;
    public final String selectedBgUrl;
    public final String textColor;
    public final String unselectedBgUrl;

    public ISubTabConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ISubTabConfig.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ISubTabConfig
    public String getBorderColor() {
        FlexDataNode dataNode = getDataNode();
        ISubTabConfig.Companion.getClass();
        return (String) dataNode.get(C0AUT.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ISubTabConfig
    public String getSelectedBgUrl() {
        FlexDataNode dataNode = getDataNode();
        ISubTabConfig.Companion.getClass();
        return (String) dataNode.get(C0AUT.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ISubTabConfig
    public String getTextColor() {
        FlexDataNode dataNode = getDataNode();
        ISubTabConfig.Companion.getClass();
        return (String) dataNode.get(C0AUT.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ISubTabConfig
    public String getUnselectedBgUrl() {
        FlexDataNode dataNode = getDataNode();
        ISubTabConfig.Companion.getClass();
        return (String) dataNode.get(C0AUT.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ISubTabConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ISubTabConfig.Companion.getClass();
        dataNode.initWith(reader, C0AUT.LJFF);
    }
}
