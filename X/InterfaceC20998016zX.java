package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16zX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20998016zX extends InterfaceC21248317yo<InterfaceC20998016zX> {
    public static final C17TA LJZL = C17TA.LIZ;

    Map<Integer, InterfaceC20998116zY> getConfigs();

    boolean getEnable();

    boolean getForce();

    boolean getLiveCoreCapEnable();

    float getLiveCoreCapMaxRatio();

    float getLiveCoreCapMinRatio();

    Map<Integer, InterfaceC20998116zY> getLiveCoreConfigs();
}
