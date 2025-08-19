package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17u8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21219317u8 extends InterfaceC21248317yo<InterfaceC21219317u8> {
    public static final C21219217u7 LLLLLLLZIL = C21219217u7.LIZ;

    Map<String, String> getItemPotentialValueHint();

    long getPluginId();
}
