package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17jZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21153817jZ extends InterfaceC21248317yo<InterfaceC21153817jZ> {
    public static final C21199017qr LJJLIIIJLJLI = C21199017qr.LIZ;

    void setExtraParams(Map<String, String> map);

    void setGiftId(long j);

    void setGiftName(String str);

    void setGiftPayMoney(long j);

    void setGiftPrice(long j);

    void setGiftRequestId(String str);

    void setGiftSendType(String str);
}
