package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.07fQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1960907fQ implements C07GS {
    public final /* synthetic */ ViewOnClickListenerC1960807fP LIZ;

    public final void LIZIZ() {
        String str;
        String str2;
        InterfaceC1962007fb interfaceC1962007fb = this.LIZ.k;
        if (interfaceC1962007fb != null && interfaceC1962007fb.isDialogShowing()) {
            this.LIZ.k.dismissAllowingStateLoss();
            this.LIZ.k = null;
        }
        HashMap map = new HashMap();
        map.put("anchor_id", this.LIZ.f1278t.author().getIdString());
        map.put("room_id", String.valueOf(this.LIZ.f1278t.getId()));
        if (this.LIZ.u) {
            str = "clear";
        } else {
            str = "not_clear";
        }
        map.put("clear_status", str);
        AdminRecordManager.LJIIIZ(map);
        if (this.LIZ.isScreenPortrait()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("room_orientation", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_record_finish_save", map, new C274780Aj3());
    }

    public C1960907fQ(ViewOnClickListenerC1960807fP viewOnClickListenerC1960807fP) {
        this.LIZ = viewOnClickListenerC1960807fP;
    }

    public final void LIZ(Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveFailure:");
        sb.append(obj);
        ALogger.e("LiveRecordWidget", StringBuilderCache.release(sb));
    }
}
