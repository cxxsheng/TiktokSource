package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20930216ob extends InterfaceC21248317yo<InterfaceC20930216ob> {
    public static final C21076617Td LJJIII = C21076617Td.LIZ;

    JsonObject getEventParams();

    int getEventType();
}
