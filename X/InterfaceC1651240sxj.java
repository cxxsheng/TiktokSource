package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.0sxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1651240sxj extends InterfaceC21248317yo<InterfaceC1651240sxj> {
    public static final C1651320sxr LLJJIII = C1651320sxr.LIZ;

    boolean getEnableClean();

    boolean getEnableDeleteFromNet();

    int getPeakPeriodEndTime();

    int getPeakPeriodStartTime();
}
