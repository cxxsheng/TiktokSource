package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17uT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21221417uT extends InterfaceC21248317yo<InterfaceC21221417uT> {
    public static final C21221317uS LLLLLLJ = C21221317uS.LIZ;

    String getCardName();

    long getConfigId();

    String getConfigIdStr();

    List<InterfaceC21219317u8> getPlugins();

    void setConfigId(long j);

    void setConfigIdStr(String str);
}
