package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C21110817cd;
import X.InterfaceC21110517ca;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LiveGiftPanelStutterOptConfigSerialImpl extends SerializableObjectBase<InterfaceC21110517ca> implements InterfaceC21110517ca, C07WH {
    public final int cachedViewSize;
    public final int gcInhibitionTime;
    public final boolean logReportOpt;
    public final boolean settingReadOpt;
    public final boolean xmlPreloadOpt;

    @Override // X.InterfaceC21110517ca
    public int getCachedViewSize() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21110517ca.LLJL.getClass();
        return ((Integer) dataNode.get(C21110817cd.LJ, 0)).intValue();
    }

    @Override // X.InterfaceC21110517ca
    public int getGcInhibitionTime() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21110517ca.LLJL.getClass();
        return ((Integer) dataNode.get(C21110817cd.LJFF, 0)).intValue();
    }

    public boolean getLogReportOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21110517ca.LLJL.getClass();
        return ((Boolean) dataNode.get(C21110817cd.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC21110517ca
    public boolean getSettingReadOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21110517ca.LLJL.getClass();
        return ((Boolean) dataNode.get(C21110817cd.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21110517ca
    public boolean getXmlPreloadOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21110517ca.LLJL.getClass();
        return ((Boolean) dataNode.get(C21110817cd.LIZJ, bool)).booleanValue();
    }
}
