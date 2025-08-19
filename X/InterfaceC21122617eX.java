package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17eX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21122617eX extends InterfaceC21248317yo<InterfaceC21122617eX> {
    public static final C21122717eY LJJLL = C21122717eY.LIZ;

    List<InterfaceC21123317ee> getServices();

    void setServices(List<? extends InterfaceC21123317ee> list);
}
