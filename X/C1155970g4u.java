package X;

import android.content.Context;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;

/* renamed from: X.0g4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155970g4u {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final long LJ;

    public C1155970g4u() {
        Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
        C1150310fvm c1150310fvmLIZIZ = C1150310fvm.LIZIZ(appContext, "polaris_setting");
        C1150310fvm c1150310fvmLIZIZ2 = C1150310fvm.LIZIZ(appContext, "red_packet");
        C1150310fvm c1150310fvmLIZIZ3 = C1150310fvm.LIZIZ(appContext, "invitation_code_sp");
        Boolean bool = Boolean.FALSE;
        this.LIZ = c1150310fvmLIZIZ.LIZLLL("key_redpacket_guide_has_show", bool);
        this.LIZIZ = c1150310fvmLIZIZ2.LIZJ("red_packet_settings", "");
        this.LIZJ = c1150310fvmLIZIZ3.LIZLLL("invitation_code_upload_succeed_flag", bool);
        this.LIZLLL = c1150310fvmLIZIZ3.LIZJ("invitation_code", "");
        c1150310fvmLIZIZ.LJ("last_update_profit_remind_config_time");
        this.LJ = c1150310fvmLIZIZ.LIZ.getLong("last_update_profit_remind_config_time", 0L);
    }
}
