package X;

import android.text.TextUtils;
import com.ss.android.message.util.ToolUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450220HeL {
    public final String LIZ;
    public final String[] LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final long LJI;
    public final long LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;

    public C450220HeL(Map<String, String> map) {
        map = map == null ? new HashMap<>() : map;
        this.LIZ = map.get("callback_intent");
        String str = map.get("screen_action");
        if (!TextUtils.isEmpty(str)) {
            this.LIZIZ = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        this.LIZJ = ToolUtils.LJJIJL(map.get("delay_report_in_mill"), 0L);
        this.LIZLLL = ToolUtils.LJJIJL(map.get("kill_self_delay_in_mill"), 6000L);
        this.LJ = ToolUtils.LJJIJIIJIL(map.get("kill_self_after_signal_report"), true);
        this.LJI = ToolUtils.LJJIJL(map.get("min_install_time_in_mill"), 259200000L);
        this.LJII = ToolUtils.LJJIJL(map.get("min_signal_interval_in_mill"), 3600000L);
        this.LJFF = ToolUtils.LJJIJIIJIL(map.get("filter_debug_device"), true);
        this.LJIIIIZZ = ToolUtils.LJJIJIIJIL(map.get("filter_sim_card"), true);
        this.LJIIIZ = ToolUtils.LJJIJIIJIL(map.get("unregister_for_risk_signal"), true);
        this.LJIIJ = ToolUtils.LJJIJIIJIL(map.get("unregister_for_un_risk_signal"), false);
        this.LJIIJJI = ToolUtils.LJJIJIL(map.get("kill_process_mode"));
    }
}
