package X;

import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.host.api.hybrid.IECLynxHostService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OEX {

    @SerializedName("btm")
    public final String LIZ;

    @SerializedName("bcm")
    public final Map<String, Object> LIZIZ;

    @SerializedName("container_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OEX)) {
            return false;
        }
        C0OEX c0oex = (C0OEX) obj;
        return Intrinsics.areEqual(this.LIZ, c0oex.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0oex.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0oex.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HybridBtmModel(btm=");
        sb.append(this.LIZ);
        sb.append(", bcm=");
        sb.append(this.LIZIZ);
        sb.append(", containerId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C0OEX() {
        this(null, null, null);
    }

    public final PageFinder LIZIZ(PageFinder defaultPageFinder) {
        IECLynxHostService eCLynxHostService;
        View viewForContainerID;
        PageFinder pageFinderVia;
        Intrinsics.checkNotNullParameter(defaultPageFinder, "defaultPageFinder");
        String str = this.LIZJ;
        if (str != null && (eCLynxHostService = ECBaseHostService.INSTANCE.getECLynxHostService()) != null && (viewForContainerID = eCLynxHostService.getViewForContainerID(str)) != null && (pageFinderVia = PageFinder.via(viewForContainerID)) != null) {
            return pageFinderVia;
        }
        return defaultPageFinder;
    }

    public final BtmModel LIZJ(PageFinder defaultPageFinder) {
        Intrinsics.checkNotNullParameter(defaultPageFinder, "defaultPageFinder");
        return BtmUtilsKt.LJ(LIZIZ(defaultPageFinder), this.LIZ, BcmParams.Companion.fromMap(this.LIZIZ));
    }

    public C0OEX(String str, Map<String, ? extends Object> map, String str2) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = str2;
    }
}
