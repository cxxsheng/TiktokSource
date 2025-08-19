package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16lR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20910616lR extends InterfaceC21248317yo<InterfaceC20910616lR> {
    public static final C21076717Te LJJIJL = C21076717Te.LIZ;

    String getEventKey();

    JsonObject getExtra();
}
