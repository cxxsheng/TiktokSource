package com.bytedance.android.live.room.navi.userinfo_p.flipper.business.load.monit;

import X.AbstractC1613000ry3;
import X.C1612160rwh;
import X.C1627510sLS;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.load.monit.AnchorTabReloadMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class AnchorTabReloadMonitor extends AbstractC1613000ry3 {
    public final Lazy h;
    public final C1612160rwh i;

    @Override // X.AbstractC1613000ry3, X.InterfaceC1613160ryJ
    public final void LIZ() {
        super.LIZ();
        this.b.observe("data_top_left_label", this.i);
    }

    @Override // X.AbstractC1613000ry3, X.InterfaceC1613160ryJ
    public final void reset() {
        super.reset();
        this.b.removeObserver(this.i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0rwh] */
    public AnchorTabReloadMonitor(C1627510sLS c1627510sLS, final DataCenter dataCenter, final IRoom iRoom) {
        super(c1627510sLS, dataCenter, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(dataCenter, 46));
        this.i = new Observer() { // from class: X.0rwh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String str;
                AnchorTabLabel anchorTabLabel;
                KVData kVData = (KVData) obj;
                if (kVData != null && (str = (String) kVData.getData()) != null) {
                    ALogger.i("AnchorTabReloadMonitor", "label change content: ".concat(str));
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("after_poi_name");
                        long jOptLong = jSONObject.optLong("after_poi_id");
                        if (jOptLong > 0) {
                            IRoom iRoom2 = iRoom;
                            if (iRoom2 != null && (anchorTabLabel = iRoom2.getAnchorTabLabel()) != null) {
                                anchorTabLabel.content = strOptString;
                                anchorTabLabel.key = String.valueOf(jOptLong);
                            }
                        } else {
                            int iLIZJ = C1612100rwb.LIZJ(jSONObject, iRoom);
                            IRoom iRoom3 = iRoom;
                            if (iRoom3 != null) {
                                iRoom3.setAnchorTabType(C1612100rwb.LIZ(iLIZJ, dataCenter));
                            }
                            IRoom iRoom4 = iRoom;
                            if (iRoom4 != null) {
                                iRoom4.setAnchorTabLabel((AnchorTabLabel) JsonUtil.parse(jSONObject.optString("anchor_tab_label"), AnchorTabLabel.class));
                            }
                        }
                        IRoom iRoom5 = iRoom;
                        if (iRoom5 != null) {
                            ((C1613040ry7) this.h.getValue()).LJ = Integer.valueOf(iRoom5.getAnchorTabType());
                        }
                        AnchorTabReloadMonitor anchorTabReloadMonitor = this;
                        anchorTabReloadMonitor.LJ((C1613040ry7) anchorTabReloadMonitor.h.getValue());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.fli.bu.loa6.monit.AnchorTabReloadMonitor$reloadObserver$1", "ocha1", "org/json/JSONException", ProfileManager.VERSION);
                        ALogger.e("AnchorTabReloadMonitor", e);
                    }
                }
            }
        };
    }
}
