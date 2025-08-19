package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17hM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21140117hM extends InterfaceC21248317yo<InterfaceC21140117hM> {
    public static final C21139817hJ LLLZIIL = C21139817hJ.LIZ;

    Map<String, InterfaceC21140217hN> getConstants();

    Map<String, InterfaceC21139417hF> getRpcs();
}
