package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17uR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21221217uR extends InterfaceC21248317yo<InterfaceC21221217uR> {
    public static final C21221117uQ LLLLLZIL = C21221117uQ.LIZ;

    long getStatusCode();

    String getText();

    void setErrorMessage(String str);

    void setReqId(String str);

    void setStatusCode(long j);

    void setStep(String str);

    void setText(String str);
}
