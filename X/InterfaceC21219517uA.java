package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17uA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21219517uA extends InterfaceC21248317yo<InterfaceC21219517uA> {
    public static final C21219417u9 LLLLLLL = C21219417u9.LIZ;

    List<InterfaceC21220717uM> getPageList();

    void setLogExtra(Map<String, String> map);

    void setPageList(List<? extends InterfaceC21220717uM> list);
}
