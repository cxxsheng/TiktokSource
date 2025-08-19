package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16ha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20886716ha extends InterfaceC21248317yo<InterfaceC20886716ha> {
    public static final C17U5 LLIIJLIL = C17U5.LIZ;

    boolean getIllegalReportControl();

    int getMaxStack();

    boolean getPkIllegalReportControl();

    boolean getPkReportControl();

    long getPkWaitThreshold();

    boolean getReportControl();

    long getWaitThreshold();
}
