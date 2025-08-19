package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.0sl6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1643410sl6 extends InterfaceC21248317yo<InterfaceC1643410sl6> {
    public static final C1643420sl7 LLJLIL = C1643420sl7.LIZ;

    boolean getEnable();

    List<Integer> getNotSupportAssetType();

    List<Long> getNotSupportGiftId();

    List<Integer> getNotSupportGiftType();
}
