package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuShowAndDismissState implements Serializable {
    public final boolean isShow;
    public final SkuPageState pageState;
    public final SkuRestoreState restoreState;

    public final SkuShowAndDismissState copy(boolean z, SkuRestoreState skuRestoreState, SkuPageState pageState) {
        Intrinsics.checkNotNullParameter(pageState, "pageState");
        return new SkuShowAndDismissState(z, skuRestoreState, pageState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuShowAndDismissState)) {
            return false;
        }
        SkuShowAndDismissState skuShowAndDismissState = (SkuShowAndDismissState) obj;
        return this.isShow == skuShowAndDismissState.isShow && Intrinsics.areEqual(this.restoreState, skuShowAndDismissState.restoreState) && Intrinsics.areEqual(this.pageState, skuShowAndDismissState.pageState);
    }

    public int hashCode() {
        int i = (this.isShow ? 1231 : 1237) * 31;
        SkuRestoreState skuRestoreState = this.restoreState;
        return ((i + (skuRestoreState == null ? 0 : skuRestoreState.hashCode())) * 31) + this.pageState.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuShowAndDismissState(isShow=");
        sb.append(this.isShow);
        sb.append(", restoreState=");
        sb.append(this.restoreState);
        sb.append(", pageState=");
        sb.append(this.pageState);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SkuPageState getPageState() {
        return this.pageState;
    }

    public final SkuRestoreState getRestoreState() {
        return this.restoreState;
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public SkuShowAndDismissState(boolean z, SkuRestoreState skuRestoreState, SkuPageState pageState) {
        Intrinsics.checkNotNullParameter(pageState, "pageState");
        this.isShow = z;
        this.restoreState = skuRestoreState;
        this.pageState = pageState;
    }
}
