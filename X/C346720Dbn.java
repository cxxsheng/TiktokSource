package X;

import android.graphics.Bitmap;
import com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dbn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346720Dbn implements IECAnchorV3HostService {
    public static final C346720Dbn LIZIZ = new C346720Dbn();
    public final /* synthetic */ IECAnchorV3HostService LIZ = C2399551Ipq.LIZIZ.getIECAnchorV3HostService();

    @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
    public final Boolean getAnchorV3FirstLiveGuide(boolean z) {
        return this.LIZ.getAnchorV3FirstLiveGuide(z);
    }

    @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
    public final Boolean getExifPermissionEnabled() {
        return this.LIZ.getExifPermissionEnabled();
    }

    @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
    public final String getJump2ThirdPermissionDateMap(String defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return this.LIZ.getJump2ThirdPermissionDateMap(defaultValue);
    }

    @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
    public final Boolean getLiveWindowGuideVisited(boolean z) {
        return this.LIZ.getLiveWindowGuideVisited(z);
    }

    @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
    public final Integer getMainColorByPalette(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.LIZ.getMainColorByPalette(bitmap);
    }

    @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
    public final String getShoppingDescString() {
        return this.LIZ.getShoppingDescString();
    }

    @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
    public final String getShouldShowLawHintMap(String defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return this.LIZ.getShouldShowLawHintMap(defaultValue);
    }

    @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
    @Deprecated(message = "delete")
    public final boolean isHuaWeiFoldale() {
        return this.LIZ.isHuaWeiFoldale();
    }

    @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
    public final void notifyCollectionChanged() {
        this.LIZ.notifyCollectionChanged();
    }

    @Override // com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService
    public final void reportBack(String shareContent, String shareObject, boolean z, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        Intrinsics.checkNotNullParameter(shareObject, "shareObject");
        this.LIZ.reportBack(shareContent, shareObject, z, jSONObject);
    }
}
