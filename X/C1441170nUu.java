package X;

import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0nUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441170nUu implements InterfaceC1441280nV5 {
    public String LIZ;

    @Override // X.InterfaceC1441280nV5
    public final void LIZ(int i, int i2, int i3, String monitorName) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        if (!C635680Opn.LIZ().booleanValue()) {
            return;
        }
        if (i2 == 0) {
            str = "init_fetch";
        } else {
            str = "load_more";
        }
        if (i == 0) {
            String strValueOf = String.valueOf(i3);
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.TTLIVE_ANCHOR_PREFIX_FETCH_RELATIONSHIP_LIST, null, null, null);
            c944660aa5LIZJ.LJIILIIL(0);
            c944660aa5LIZJ.LIZJ(monitorName);
            c944660aa5LIZJ.LIZLLL(this.LIZ);
            c944660aa5LIZJ.LJ("category_3", str);
            c944660aa5LIZJ.LJIIIIZZ(strValueOf, "list_count");
            c944660aa5LIZJ.LIZ().LIZ();
            return;
        }
        C944660aa5 c944660aa5LIZJ2 = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.TTLIVE_ANCHOR_PREFIX_FETCH_RELATIONSHIP_LIST, null, null, null);
        c944660aa5LIZJ2.LJIILIIL(i);
        c944660aa5LIZJ2.LIZJ(monitorName);
        c944660aa5LIZJ2.LIZLLL(this.LIZ);
        c944660aa5LIZJ2.LJ("category_3", str);
        c944660aa5LIZJ2.LIZ().LIZ();
    }
}
