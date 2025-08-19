package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.0skW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1643050skW extends InterfaceC21248317yo<InterfaceC1643050skW> {
    public static final C1643060skX LJLJLJ = C1643060skX.LIZ;

    String getAnchorId();

    String getBusinessType();

    String getEventName();

    Map<String, String> getIndex();

    String getLogId();

    String getProductId();

    String getRoomId();

    int getStatusCode();

    String getStatusMessage();

    String getStep();

    String getTraceId();

    String getUserId();

    void setAnchorId(String str);

    void setBusinessType(String str);

    void setEventName(String str);

    void setIndex(Map<String, String> map);

    void setLogId(String str);

    void setProductId(String str);

    void setRoomId(String str);

    void setStatusCode(int i);

    void setStatusMessage(String str);

    void setStep(String str);

    void setTraceId(String str);

    void setUserId(String str);
}
