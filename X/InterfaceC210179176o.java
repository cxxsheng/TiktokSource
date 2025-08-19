package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.176o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC210179176o extends InterfaceC21248317yo<InterfaceC210179176o> {
    public static final C17UK LLFZ = C17UK.LIZ;

    long getAsyncDelayTime();

    int getAsyncItemCount();

    int getCount();

    long getDelay();

    boolean getEnable();

    int getEnableListOpt();

    boolean getEnableReqOpt();

    long getInterval();

    long getListUpdateTimeOut();

    int getOpenPanelCount();

    int getOpenPanelOverCount();

    int getPanelCount();

    long getPanelInterval();

    long getValidActInterval();

    long getValidOtherInterval();

    int getValidRecCount();

    long getValidRecInterval();
}
