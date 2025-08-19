package com.bytedance.android.livedress.impl.jsb;

import X.C07WH;
import X.C21100317aw;
import X.InterfaceC21100517ay;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GetDressInfoParamModelSerialImpl extends SerializableObjectBase<InterfaceC21100517ay> implements InterfaceC21100517ay, C07WH {
    public final int autoFetch;
    public final String definition;
    public final String definitionName;
    public final String dressId;
    public final int dressType;

    @Override // X.InterfaceC21100517ay
    public int getAutoFetch() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21100517ay.LLJ.getClass();
        return ((Integer) dataNode.get(C21100317aw.LJFF, 0)).intValue();
    }

    @Override // X.InterfaceC21100517ay
    public String getDefinition() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21100517ay.LLJ.getClass();
        return (String) dataNode.get(C21100317aw.LIZLLL, "");
    }

    @Override // X.InterfaceC21100517ay
    public String getDefinitionName() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21100517ay.LLJ.getClass();
        return (String) dataNode.get(C21100317aw.LJ, "");
    }

    @Override // X.InterfaceC21100517ay
    public String getDressId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21100517ay.LLJ.getClass();
        return (String) dataNode.get(C21100317aw.LIZIZ, "");
    }

    public int getDressType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21100517ay.LLJ.getClass();
        return ((Integer) dataNode.get(C21100317aw.LIZJ, 0)).intValue();
    }
}
