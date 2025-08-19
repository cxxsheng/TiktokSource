package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20986216xd extends InterfaceC21248317yo<InterfaceC20986216xd> {
    public static final C21076317Ta LJIJJ = C21076317Ta.LIZ;

    int getEventName();

    JsonObject getExtra();
}
