package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.170t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC210028170t extends InterfaceC21248317yo<InterfaceC210028170t> {
    public static final C17TF LJJI = C17TF.LIZ;

    List<String> getData();

    int getType();
}
