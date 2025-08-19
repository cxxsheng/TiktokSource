package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BUf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293140BUf {
    public long LIZIZ;
    public long LIZJ;
    public long LIZ = System.currentTimeMillis();
    public String LIZLLL = "";
    public boolean LJ = true;

    public final void LIZ() {
        this.LIZ = System.currentTimeMillis();
    }

    public final C293140BUf LIZIZ() {
        if (this.LIZIZ > 0 && this.LIZJ > 0) {
            return this;
        }
        return null;
    }

    public final void LIZLLL(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.LIZLLL = requestPage;
    }

    public final void LIZJ(String panelType) {
        String str;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(this.LIZIZ));
        if (Intrinsics.areEqual(panelType, "setting_panel_type")) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_linkmic_setting_panel_show", map, IRoom.class, C274780Aj3.class);
            return;
        }
        if (!Intrinsics.areEqual(panelType, "emoji_panel_type")) {
            return;
        }
        map.put("request_page", this.LIZLLL);
        map.put("total_duration", String.valueOf(this.LIZJ));
        if (this.LJ) {
            str = "0";
        } else {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        map.put("load_emoji_success", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_linkmic_interaction_panel_show", map, IRoom.class, C274780Aj3.class);
    }
}
