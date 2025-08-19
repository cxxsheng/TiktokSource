package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.0siZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1641840siZ extends InterfaceC21248317yo<InterfaceC1641840siZ> {
    public static final C1641880sid LLJLILLLLZIIL = C1641880sid.LIZ;

    int getConsumeDuration();

    boolean getEnable();

    int getFailDuration();

    boolean getSendLog();

    boolean getSendTrace();
}
