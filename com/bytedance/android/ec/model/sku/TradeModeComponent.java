package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TradeModeComponent implements Serializable {

    @SerializedName("trade_mode_selections")
    public final List<TradeModeSelection> selections;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final TradeModeComponent copy(String str, List<TradeModeSelection> list) {
        return new TradeModeComponent(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TradeModeComponent)) {
            return false;
        }
        TradeModeComponent tradeModeComponent = (TradeModeComponent) obj;
        return Intrinsics.areEqual(this.title, tradeModeComponent.title) && Intrinsics.areEqual(this.selections, tradeModeComponent.selections);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<TradeModeSelection> list = this.selections;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TradeModeComponent(title=");
        sb.append(this.title);
        sb.append(", selections=");
        sb.append(this.selections);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TradeModeSelection> getSelections() {
        return this.selections;
    }

    public final String getTitle() {
        return this.title;
    }

    public TradeModeComponent() {
        this(null, null);
    }

    public TradeModeComponent(String str, List<TradeModeSelection> list) {
        this.title = str;
        this.selections = list;
    }
}
