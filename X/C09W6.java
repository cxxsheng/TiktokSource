package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.09W6, reason: invalid class name */
/* loaded from: classes51.dex */
public interface C09W6 extends InterfaceC21248317yo<C09W6> {
    public static final C09W5 LJJLIIIJLLLLLLLZ = C09W5.LIZ;

    long getDelayTimeMillis();

    int getLuckyBoxType();

    boolean getServiceCenter();
}
