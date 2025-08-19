package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16hT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20886016hT extends InterfaceC21248317yo<InterfaceC20886016hT> {
    public static final C17TI LLJJ = C17TI.LIZ;

    boolean getFeatureEnable();

    List<Long> getPkTimeToEnd();

    boolean getResetGiftAfterPk();
}
