package X;

import com.bytedance.im.core.proto.ActionPlatform;
import com.bytedance.im.core.proto.ImActionInfo;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.im.core.proto.LocationType;
import com.bytedance.im.core.proto.StyleType;
import com.bytedance.im.core.proto.UiInfo;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0v1O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730390v1O {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("platform")
    public final Integer LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("dynamic_patch")
    public final ImDynamicPatch LIZLLL;

    @SerializedName("action_info_type")
    public final Integer LJ;

    @SerializedName("action_content")
    public final Integer LJFF;

    @SerializedName("ui_info")
    public final C1730400v1P LJI;

    public final ImActionInfo LIZ() {
        UiInfo uiInfo;
        LocationType locationType = LocationType.FloatBottom;
        ActionPlatform actionPlatform = ActionPlatform.H5;
        String str = this.LIZJ;
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Boolean bool = Boolean.TRUE;
        ImDynamicPatch imDynamicPatch = this.LIZLLL;
        if (this.LJI != null) {
            uiInfo = new UiInfo(locationType, StyleType.Normal, null, null, null, Float.valueOf(0.0f));
        } else {
            uiInfo = null;
        }
        return new ImActionInfo(locationType, actionPlatform, str, mapEmptyMap, bool, imDynamicPatch, uiInfo, null, null);
    }
}
