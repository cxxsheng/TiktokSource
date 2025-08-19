package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ShowBannerData {
    public final boolean canShow;
    public final Map<String, Object> renderParams;
    public final Uri schemaUrl;

    public final ShowBannerData copy(boolean z, Map<String, ? extends Object> map, Uri uri) {
        return new ShowBannerData(z, map, uri);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowBannerData)) {
            return false;
        }
        ShowBannerData showBannerData = (ShowBannerData) obj;
        return this.canShow == showBannerData.canShow && Intrinsics.areEqual(this.renderParams, showBannerData.renderParams) && Intrinsics.areEqual(this.schemaUrl, showBannerData.schemaUrl);
    }

    public int hashCode() {
        int i = (this.canShow ? 1231 : 1237) * 31;
        Map<String, Object> map = this.renderParams;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        Uri uri = this.schemaUrl;
        return iHashCode + (uri != null ? uri.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowBannerData(canShow=");
        sb.append(this.canShow);
        sb.append(", renderParams=");
        sb.append(this.renderParams);
        sb.append(", schemaUrl=");
        sb.append(this.schemaUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final Map<String, Object> getRenderParams() {
        return this.renderParams;
    }

    public final Uri getSchemaUrl() {
        return this.schemaUrl;
    }

    public ShowBannerData() {
        this(false, null, null);
    }

    public ShowBannerData(boolean z, Map<String, ? extends Object> map, Uri uri) {
        this.canShow = z;
        this.renderParams = map;
        this.schemaUrl = uri;
    }
}
