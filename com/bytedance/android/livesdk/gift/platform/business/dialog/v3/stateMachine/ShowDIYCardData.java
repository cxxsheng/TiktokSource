package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShowDIYCardData {
    public final boolean canShow;
    public final Map<String, Object> renderParams;

    public final ShowDIYCardData copy(boolean z, Map<String, ? extends Object> map) {
        return new ShowDIYCardData(z, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowDIYCardData)) {
            return false;
        }
        ShowDIYCardData showDIYCardData = (ShowDIYCardData) obj;
        return this.canShow == showDIYCardData.canShow && Intrinsics.areEqual(this.renderParams, showDIYCardData.renderParams);
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        Map<String, Object> map = this.renderParams;
        return i + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowDIYCardData(canShow=");
        sb.append(this.canShow);
        sb.append(", renderParams=");
        sb.append(this.renderParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final Map<String, Object> getRenderParams() {
        return this.renderParams;
    }

    public ShowDIYCardData() {
        this(false, null);
    }

    public ShowDIYCardData(boolean z, Map<String, ? extends Object> map) {
        this.canShow = z;
        this.renderParams = map;
    }
}
