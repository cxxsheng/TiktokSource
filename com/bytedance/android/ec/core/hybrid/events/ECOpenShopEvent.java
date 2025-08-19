package com.bytedance.android.ec.core.hybrid.events;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECOpenShopEvent {
    public final String productTabParams;
    public final String productTabPassThroughApi;
    public final String scene;
    public final boolean smoothScroll;
    public final int tab;
    public final String toastMsg;

    public final ECOpenShopEvent copy(int i, String str, String str2, boolean z, String str3, String str4) {
        return new ECOpenShopEvent(i, str, str2, z, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECOpenShopEvent)) {
            return false;
        }
        ECOpenShopEvent eCOpenShopEvent = (ECOpenShopEvent) obj;
        return this.tab == eCOpenShopEvent.tab && Intrinsics.areEqual(this.productTabParams, eCOpenShopEvent.productTabParams) && Intrinsics.areEqual(this.productTabPassThroughApi, eCOpenShopEvent.productTabPassThroughApi) && this.smoothScroll == eCOpenShopEvent.smoothScroll && Intrinsics.areEqual(this.toastMsg, eCOpenShopEvent.toastMsg) && Intrinsics.areEqual(this.scene, eCOpenShopEvent.scene);
    }

    public int hashCode() {
        int i = this.tab * 31;
        String str = this.productTabParams;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productTabPassThroughApi;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.smoothScroll ? 1231 : 1237)) * 31;
        String str3 = this.toastMsg;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scene;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECOpenShopEvent(tab=");
        sb.append(this.tab);
        sb.append(", productTabParams=");
        sb.append(this.productTabParams);
        sb.append(", productTabPassThroughApi=");
        sb.append(this.productTabPassThroughApi);
        sb.append(", smoothScroll=");
        sb.append(this.smoothScroll);
        sb.append(", toastMsg=");
        sb.append(this.toastMsg);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getProductTabParams() {
        return this.productTabParams;
    }

    public final String getProductTabPassThroughApi() {
        return this.productTabPassThroughApi;
    }

    public final String getScene() {
        return this.scene;
    }

    public final boolean getSmoothScroll() {
        return this.smoothScroll;
    }

    public final int getTab() {
        return this.tab;
    }

    public final String getToastMsg() {
        return this.toastMsg;
    }

    public ECOpenShopEvent(int i, String str, String str2, boolean z, String str3, String str4) {
        this.tab = i;
        this.productTabParams = str;
        this.productTabPassThroughApi = str2;
        this.smoothScroll = z;
        this.toastMsg = str3;
        this.scene = str4;
    }
}
