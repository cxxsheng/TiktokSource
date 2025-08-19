package com.bytedance.android.live.profit.privilege.model.touch;

import X.C1651290sxo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftPanelTouchData {
    public final C1651290sxo rechargeButton;

    public final GiftPanelTouchData copy(C1651290sxo c1651290sxo) {
        return new GiftPanelTouchData(c1651290sxo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GiftPanelTouchData) && Intrinsics.areEqual(this.rechargeButton, ((GiftPanelTouchData) obj).rechargeButton);
    }

    public int hashCode() {
        C1651290sxo c1651290sxo = this.rechargeButton;
        if (c1651290sxo == null) {
            return 0;
        }
        return c1651290sxo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftPanelTouchData(rechargeButton=");
        sb.append(this.rechargeButton);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1651290sxo getRechargeButton() {
        return this.rechargeButton;
    }

    public GiftPanelTouchData() {
        this(null);
    }

    public GiftPanelTouchData(C1651290sxo c1651290sxo) {
        this.rechargeButton = c1651290sxo;
    }
}
