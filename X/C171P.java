package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.171P, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C171P extends InterfaceC21248317yo<C171P> {
    public static final C17T7 LLIIJI = C17T7.LIZ;

    boolean getDebugMode();

    boolean getDynamicOffset();

    String getDynamicUrl();

    boolean getFeedHubLoadEnable();

    boolean getFeedNativeControl();

    boolean getHubLoadEnable();

    boolean getLiveNativeControl();
}
