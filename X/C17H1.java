package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.17H1, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17H1 extends InterfaceC21248317yo<C17H1> {
    public static final C17T9 LJLZ = C17T9.LIZ;

    boolean getBasedDegradeEnable();

    float getCpuThreshold();

    boolean getDegradeEnable();

    boolean getEffectDegradeEnable();

    boolean getEnable();

    C17H6 getForeConConfig();

    long getForeMonitorDelay();

    float getFpsThreshold();

    boolean getImDegradeEnable();

    long getMemThreshold();

    boolean getMixDegradeEnable();

    long getMonitorDelay();

    long getReportSampleCountAnchor();

    long getReportSampleCountAudience();

    C17H5 getResidentConfig();

    C17H4 getSceneConfig();

    float getUiFpsThreshold();

    boolean isForceDegrade();
}
