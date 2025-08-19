package com.bytedance.android.live.revenue.platform.trace.api;

import X.C07WH;
import X.C1643060skX;
import X.InterfaceC1643050skW;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class IDynamicHostTraceService_TraceMetaSerialImpl extends SerializableObjectBase<InterfaceC1643050skW> implements InterfaceC1643050skW, C07WH {
    public String anchorId;
    public String businessType;
    public String eventName;
    public Map<String, String> index;
    public String logId;
    public String productId;
    public String roomId;
    public int statusCode;
    public String statusMessage;
    public String step;
    public String traceId;
    public String userId;

    @Override // X.InterfaceC1643050skW
    public String getAnchorId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return (String) dataNode.get(C1643060skX.LJIIIIZZ, "");
    }

    @Override // X.InterfaceC1643050skW
    public String getBusinessType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return (String) dataNode.get(C1643060skX.LIZJ, "");
    }

    @Override // X.InterfaceC1643050skW
    public String getEventName() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return (String) dataNode.get(C1643060skX.LIZIZ, "");
    }

    @Override // X.InterfaceC1643050skW
    public Map<String, String> getIndex() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return (Map) dataNode.get(C1643060skX.LJIIL, linkedHashMap);
    }

    @Override // X.InterfaceC1643050skW
    public String getLogId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return (String) dataNode.get(C1643060skX.LJ, "");
    }

    @Override // X.InterfaceC1643050skW
    public String getProductId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return (String) dataNode.get(C1643060skX.LJFF, "");
    }

    @Override // X.InterfaceC1643050skW
    public String getRoomId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return (String) dataNode.get(C1643060skX.LJII, "");
    }

    @Override // X.InterfaceC1643050skW
    public int getStatusCode() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return ((Integer) dataNode.get(C1643060skX.LJIIJ, 0)).intValue();
    }

    @Override // X.InterfaceC1643050skW
    public String getStatusMessage() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return (String) dataNode.get(C1643060skX.LJIIJJI, "");
    }

    @Override // X.InterfaceC1643050skW
    public String getStep() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return (String) dataNode.get(C1643060skX.LJI, "");
    }

    @Override // X.InterfaceC1643050skW
    public String getTraceId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return (String) dataNode.get(C1643060skX.LIZLLL, "");
    }

    @Override // X.InterfaceC1643050skW
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        return (String) dataNode.get(C1643060skX.LJIIIZ, "");
    }

    @Override // X.InterfaceC1643050skW
    public void setAnchorId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LJIIIIZZ, value);
    }

    @Override // X.InterfaceC1643050skW
    public void setBusinessType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LIZJ, value);
    }

    @Override // X.InterfaceC1643050skW
    public void setEventName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LIZIZ, value);
    }

    @Override // X.InterfaceC1643050skW
    public void setIndex(Map<String, String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LJIIL, value);
    }

    @Override // X.InterfaceC1643050skW
    public void setLogId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LJ, value);
    }

    @Override // X.InterfaceC1643050skW
    public void setProductId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LJFF, value);
    }

    @Override // X.InterfaceC1643050skW
    public void setRoomId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LJII, value);
    }

    @Override // X.InterfaceC1643050skW
    public void setStatusCode(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LJIIJ, Integer.valueOf(i));
    }

    @Override // X.InterfaceC1643050skW
    public void setStatusMessage(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LJIIJJI, value);
    }

    @Override // X.InterfaceC1643050skW
    public void setStep(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LJI, value);
    }

    @Override // X.InterfaceC1643050skW
    public void setTraceId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LIZLLL, value);
    }

    @Override // X.InterfaceC1643050skW
    public void setUserId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC1643050skW.LJLJLJ.getClass();
        dataNode.set(C1643060skX.LJIIIZ, value);
    }
}
