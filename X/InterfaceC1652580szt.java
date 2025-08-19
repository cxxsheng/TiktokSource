package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.0szt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1652580szt extends InterfaceC21248317yo<InterfaceC1652580szt> {
    public static final C21206017rz LLJJLIIIJLLLLLLLZ = C21206017rz.LIZ;

    int getAutoRequestIntervalSecond();

    Map<String, Integer> getCountPerPageMap();

    boolean getEnableAutoRequest();
}
