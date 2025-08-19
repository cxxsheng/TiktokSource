package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17iX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21147417iX extends InterfaceC21248317yo<InterfaceC21147417iX> {
    public static final C21147317iW LJJL = C21147317iW.LIZ;

    List<Long> getGiftIds();

    int getType();

    void setGiftIds(List<Long> list);

    void setType(int i);
}
