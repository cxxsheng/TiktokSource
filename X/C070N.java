package X;

import com.bytedance.android.livesdk.log.model.ClickSourceLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.070N, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C070N {
    public final DataCenter LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Map<String, String> LIZLLL;
    public String LJ;

    public C070N(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = new LinkedHashMap();
        this.LJ = "others";
    }

    public final void LIZ(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = (HashMap) params;
        map.put("vs_profile_card_position", this.LIZIZ);
        map.putAll(MapsKt__MapsKt.toMap(this.LIZLLL));
        C1721806hx.LIZ(this.LIZ).LIZLLL("enter_user_profile_page_click", params, C274780Aj3.class, ClickSourceLog.class, IRoom.class);
    }
}
