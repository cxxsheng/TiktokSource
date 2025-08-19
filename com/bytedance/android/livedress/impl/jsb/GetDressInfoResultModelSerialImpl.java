package com.bytedance.android.livedress.impl.jsb;

import X.C07WH;
import X.C21099917as;
import X.InterfaceC21100617az;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GetDressInfoResultModelSerialImpl extends SerializableObjectBase<GetDressInfoResultModel> implements GetDressInfoResultModel, C07WH {
    public int code;
    public InterfaceC21100617az data;
    public CachedModelProperty<InterfaceC21100617az> dataDelegate;
    public String msg;

    public InterfaceC21100617az getData() {
        return this.dataDelegate.getValue();
    }

    @Override // com.bytedance.android.livedress.impl.jsb.GetDressInfoResultModel
    public void setData(InterfaceC21100617az value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.dataDelegate.setValue(value);
    }

    public GetDressInfoResultModelSerialImpl() {
        GetDressInfoResultModel.LLJI.getClass();
        this.dataDelegate = new CachedModelProperty<>(getDataNode(), C21099917as.LIZJ, null);
    }

    public int getCode() {
        FlexDataNode dataNode = getDataNode();
        GetDressInfoResultModel.LLJI.getClass();
        return ((Integer) dataNode.get(C21099917as.LIZIZ, 0)).intValue();
    }

    public String getMsg() {
        FlexDataNode dataNode = getDataNode();
        GetDressInfoResultModel.LLJI.getClass();
        return (String) dataNode.get(C21099917as.LIZLLL, "");
    }

    @Override // com.bytedance.android.livedress.impl.jsb.GetDressInfoResultModel
    public void setCode(int i) {
        FlexDataNode dataNode = getDataNode();
        GetDressInfoResultModel.LLJI.getClass();
        dataNode.set(C21099917as.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livedress.impl.jsb.GetDressInfoResultModel
    public void setMsg(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        GetDressInfoResultModel.LLJI.getClass();
        dataNode.set(C21099917as.LIZLLL, value);
    }
}
