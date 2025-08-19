package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17H4, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17H4 extends InterfaceC21248317yo<C17H4> {
    public static final C17TL LJLLLLLL = C17TL.LIZ;

    boolean getEnable();

    long getInterval();

    long getIntervalAudience();

    long getMonitorDelay();

    int getSampleCount();

    int getSampleCountAudience();
}
