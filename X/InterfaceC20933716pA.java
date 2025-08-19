package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16pA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20933716pA extends InterfaceC21248317yo<InterfaceC20933716pA> {
    public static final C21076517Tc LJJIIJ = C21076517Tc.LIZ;

    int getEventName();

    JsonObject getExtra();
}
