package com.bytedance.android.live.rowcontract;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class RowRecyclableWidget extends LiveRecyclableWidget implements IRowWidget {
    public String alias = "";
    public Boolean cachedEnabledState;
    public IRowParent rowParent;
    public final Widget widget;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.rowcontract.IRowWidget
    public String getAlias() {
        return this.alias;
    }

    @Override // com.bytedance.android.live.rowcontract.IRowWidget
    public Boolean getCachedEnabledState() {
        return this.cachedEnabledState;
    }

    @Override // com.bytedance.android.live.rowcontract.IRowWidget
    public IRowParent getRowParent() {
        return this.rowParent;
    }

    @Override // com.bytedance.android.live.rowcontract.IRowWidget
    public Widget getWidget() {
        return this.widget;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        setCachedEnabledState(null);
        setRowParent(null);
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.rowcontract.IRowWidget
    public void setCachedEnabledState(Boolean bool) {
        this.cachedEnabledState = bool;
    }

    @Override // com.bytedance.android.live.rowcontract.IRowWidget
    public void setRowParent(IRowParent iRowParent) {
        this.rowParent = iRowParent;
    }

    @Override // com.bytedance.android.live.rowcontract.IRowWidget
    public void setAlias(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.alias = str;
    }

    @Override // com.bytedance.android.live.rowcontract.IRowWidget
    public void notifyWidgetEnableState(boolean z) {
        int i;
        IRowParent rowParent = getRowParent();
        if (rowParent != null) {
            rowParent.isValid();
        }
        IRowParent rowParent2 = getRowParent();
        if (rowParent2 != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            rowParent2.onChildBizVisibilityChange(this, i);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        setCachedEnabledState(Boolean.valueOf(z));
    }
}
