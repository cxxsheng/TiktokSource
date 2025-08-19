package com.bytedance.android.live.rowcontract;

import com.bytedance.ies.sdk.widgets.Widget;

/* loaded from: classes34.dex */
public interface IRowWidget {
    String getAlias();

    Boolean getCachedEnabledState();

    IRowParent getRowParent();

    Widget getWidget();

    void notifyWidgetEnableState(boolean z);

    void setAlias(String str);

    void setCachedEnabledState(Boolean bool);

    void setRowParent(IRowParent iRowParent);
}
